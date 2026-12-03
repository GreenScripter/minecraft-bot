package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.nbt.NBTComponent;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class WrittenBookContentComponentEntry {

	// Composite WrittenBookContentComponentEntry -> {
	//   Referenced ? (net/minecraft/network/chat/ComponentSerialization.STREAM_CODEC) [
	//     Basic ? NBT
	//   ]
	//   Optional ? [Referenced ? (net/minecraft/network/chat/ComponentSerialization.STREAM_CODEC) [
	//     Basic ? NBT
	//   ]]
	// }

	public NBTComponent nbtValue;
	public boolean present;
	public NBTComponent nbtValue2;

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeNBT(nbtValue);
		out.writeBoolean(present);
		if (present) {
			out.writeNBT(nbtValue2);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		nbtValue = in.readNBT();
		present = in.readBoolean();
		if (present) {
			nbtValue2 = in.readNBT();
		}
	}

}
