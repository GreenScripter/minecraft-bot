package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.nbt.NBTComponent;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class BeehiveBlockEntityOccupantSub {

	// Composite BeehiveBlockEntityOccupantSub -> {
	//   Composite ? -> {
	//     Referenced ? (net/minecraft/world/entity/EntityType.STREAM_CODEC) [
	//       Basic ? VARINT
	//     ]
	//     Optional ? [Basic ? NBT]
	//   }
	//   Basic ? VARINT
	//   Basic ? VARINT
	// }

	public int entityDataVarintValue;
	public boolean entityDataPresent;
	public NBTComponent entityDataNbtValue;

	public int ticksInHive;
	public int minTicksInHive;

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(entityDataVarintValue);
		out.writeBoolean(entityDataPresent);
		if (entityDataPresent) {
			out.writeNBT(entityDataNbtValue);
		}
		out.writeVarInt(ticksInHive);
		out.writeVarInt(minTicksInHive);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		entityDataVarintValue = in.readVarInt();
		entityDataPresent = in.readBoolean();
		if (entityDataPresent) {
			entityDataNbtValue = in.readNBT();
		}
		ticksInHive = in.readVarInt();
		minTicksInHive = in.readVarInt();
	}

}
