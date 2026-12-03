package com.greenscripter.minecraftbot.utils.data;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import java.util.UUID;
import java.util.zip.InflaterInputStream;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import com.greenscripter.minecraftbot.nbt.NBTComponent;
import com.greenscripter.minecraftbot.packet.Packet;
import com.greenscripter.minecraftbot.packet.UnknownPacket;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.play.inventory.Components;
import com.greenscripter.minecraftbot.play.inventory.Slot;
import com.greenscripter.minecraftbot.utils.play.OptionallyDirectRegistry;
import com.greenscripter.minecraftbot.utils.play.OptionallyDirectRegistryEntry;
import com.greenscripter.minecraftbot.utils.play.Position;

@SuppressWarnings("resource")
public class MCInputStream extends DataInputStream {

	public boolean compression = false;

	public MCInputStream(InputStream in) {
		super(in);
	}

	public int readVarInt() throws IOException {
		int value = 0;
		int bitOffset = 0;
		byte currentByte;
		do {
			if (bitOffset == 35) throw new RuntimeException("VarInt is too big");

			int read = this.read();

			if (read == -1) {
				throw new IOException("No bytes to read VarInt");
			}

			currentByte = (byte) read;

			value |= (currentByte & 0b01111111) << bitOffset;

			bitOffset += 7;
		} while ((currentByte & 0b10000000) != 0);

		return value;
	}

	public String readString() throws IOException {
		int i = readVarInt();
		byte[] b = new byte[i];
		this.readFully(b);
		return new String(b, StandardCharsets.UTF_8);
	}

	public long packetCounter = 0;

	public byte[] readPacketBytes(boolean decompress) throws IOException {
		int length = readVarInt();
		int uncompressedLength = 0;
		if (compression) {
			uncompressedLength = readVarInt();
			length -= MCOutputStream.varIntSize(uncompressedLength);
		}
		//		System.out.println(compression + " compression " + length + " uncompressed length " + uncompressedLength);
		byte[] packet = new byte[length];
		this.readFully(packet);
		if (decompress && uncompressedLength != 0) {
			packet = ZLib.decompress(packet);
		}
		packetCounter++;
		return packet;
	}

	public UUID readUUID() throws IOException {
		return new UUID(this.readLong(), this.readLong());
	}

	public UnknownPacket readGeneralPacket() throws IOException {
		int length = readVarInt();
		int uncompressedLength = 0;
		if (compression) {
			uncompressedLength = readVarInt();
			length -= MCOutputStream.varIntSize(uncompressedLength);
		}

		boolean compressed = false;
		byte[] packet;

		if (uncompressedLength != 0) {
			packet = new byte[uncompressedLength];
			LimitedInputStream lis = new LimitedInputStream(this, length);
			InflaterInputStream iis = new InflaterInputStream(lis);

			int read = -1;
			int offset = 0;
			while ((read = iis.read(packet, offset, packet.length - offset)) != -1 && packet.length - offset > 0) {
				offset += read;
			}
			lis.skipRemaining();
			compressed = true;
		} else {
			packet = new byte[length];
			this.readFully(packet);
		}

		packetCounter++;
		//		System.out.println("Packet length " + packet.length);
		var bin = new ByteIn(packet);
		var in = new MCInputStream(bin);
		int id = in.readVarInt();
		UnknownPacket p = new UnknownPacket(id, packet, bin.getPos(), bin.available(), compressed);
		return p;
	}

	public static UnknownPacket readGeneralPacketOf(byte[] data) throws IOException {
		var bin = new ByteIn(data);
		var in = new MCInputStream(bin);
		int id = in.readVarInt();
		UnknownPacket p = new UnknownPacket(id, data, bin.getPos(), bin.available(), false);
		return p;
	}

	public static int readPacketID(byte[] data) {
		int index = 0;
		int value = 0;
		int bitOffset = 0;
		byte currentByte;
		do {
			if (bitOffset == 35) throw new RuntimeException("VarInt is too big");

			currentByte = (byte) data[index++];
			value |= (currentByte & 0b01111111) << bitOffset;

			bitOffset += 7;
		} while ((currentByte & 0b10000000) != 0);

		return value;
	}

	public <T extends Packet> T readPacket(T t) throws IOException {
		byte[] data = readPacketBytes(true);
		var in = new MCInputStream(new ByteArrayInputStream(data));
		int id = in.readVarInt();
		if (id != t.id()) {
			throw new IOException("Packet id mismatch " + t + " " + id + "!=" + t.id());
		}
		t.fromBytes(in);
		return t;
	}

	public NBTComponent readNBT() throws IOException {
		NBTComponent tag = NBTComponent.readNetworkNBT(this);
		return tag;
	}

	public Position readPosition() throws IOException {
		long val = readLong();
		int x = (int) (val >> 38);
		int y = (int) (val << 52 >> 52);
		int z = (int) (val << 26 >> 38);
		return new Position(x, y, z);
	}

	public long readVarLong() throws IOException {
		long value = 0;
		int position = 0;
		byte currentByte;

		while (true) {
			currentByte = readByte();
			value |= (long) (currentByte & 0x7F) << position;

			if ((currentByte & 0x80) == 0) break;

			position += 7;

			if (position >= 64) throw new RuntimeException("VarLong is too big");
		}

		return value;
	}

	public Slot readSlot() throws IOException {
		return readSlot(true);
	}

	public Slot readSlot(boolean trusted) throws IOException {
		Slot slot = new Slot();
		slot.itemCount = readVarInt();
		slot.present = slot.itemCount != 0;
		if (slot.present) {
			slot.itemId = readVarInt();
			// Vanilla sometimes length prefixes.
			// Of course it's only on creative set slot, so it's utterly useless.
			if (!trusted) readVarInt();
			slot.setComponents(readComponents());
		}
		return slot;
	}

	public Components readComponents() throws IOException {
		Components components = new Components();
		int componentsToAdd = readVarInt();
		int componentsToRemove = readVarInt();

		//			System.out.println("Reading components of " + ItemId.get(slot.itemId) + " +" + componentsToAdd + " -" + componentsToRemove);
		for (int i = 0; i < componentsToAdd; i++) {
			Component c = readComponent();
			//				System.out.println("Read component " + i + " of " + ItemId.get(slot.itemId) + " " + c);
			components.setComponent(c);
		}

		for (int i = 0; i < componentsToRemove; i++) {
			components.removeComponent(i);
		}
		return components;
	}

	public Component readComponent() throws IOException {
		return Components.readComponent(this);
	}

	public BitSet readBitSet() throws IOException {
		int length = readVarInt();
		if (length > 12000000) throw new IOException("BitSet too large");

		long[] longs = new long[length];
		for (int i = 0; i < length; i++) {
			longs[i] = readLong();
		}
		return BitSet.valueOf(longs);
	}

	public <T> List<T> readPrefixedArray(IOFunction<MCInputStream, T> value) throws IOException {
		List<T> items = new ArrayList<>();
		int length = readVarInt();
		for (int i = 0; i < length; i++) {
			items.add(value.apply(this));
		}
		return items;
	}

	public <T> List<T> readPrefixedArray(IOSupplier<T> value) throws IOException {
		List<T> items = new ArrayList<>();
		int length = readVarInt();
		for (int i = 0; i < length; i++) {
			items.add(value.get());
		}
		return items;
	}

	public <T> List<T> readArray(int length, IOSupplier<T> value) throws IOException {
		List<T> items = new ArrayList<>();
		for (int i = 0; i < length; i++) {
			items.add(value.get());
		}
		return items;
	}

	public <T> T readPrefixedOptional(IOFunction<MCInputStream, T> value) throws IOException {
		if (readBoolean()) {
			return value.apply(this);
		}
		return null;
	}

	public <T> T readPrefixedOptional(IOSupplier<T> value) throws IOException {
		if (readBoolean()) {
			return value.get();
		}
		return null;
	}

	public OptionallyDirectRegistry readOptionallyDirectRegistry() throws IOException {
		OptionallyDirectRegistry r = new OptionallyDirectRegistry();
		int length = readVarInt() - 1;
		if (length == -1) {
			r.identifier = readString();
		} else {
			r.values = new int[length];
			for (int i = 0; i < r.values.length; i++) {
				r.values[i] = readVarInt();
			}
		}
		return r;
	}

	public <T> OptionallyDirectRegistryEntry<T> readOptionallyDirectRegistryEntry(IOSupplier<T> value) throws IOException {
		OptionallyDirectRegistryEntry<T> r = new OptionallyDirectRegistryEntry<>();
		r.id = readVarInt() - 1;
		if (r.id == -1) {
			r.value = value.get();
		}
		return r;
	}

	public InputStream wrapped() {
		return in;
	}
}
