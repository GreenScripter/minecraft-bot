package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.nbt.NBTComponent;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class LoreComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:lore");

	// PrefixedArray LoreComponent [Referenced ? (net/minecraft/network/chat/ComponentSerialization.STREAM_CODEC) [
	//   Basic ? NBT
	// ]]

	public NBTComponent[] nbtValue;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(nbtValue.length);
		for (int i = 0; i < nbtValue.length; i++) {
			out.writeNBT(nbtValue[i]);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		nbtValue = new NBTComponent[in.readVarInt()];
		for (int i = 0; i < nbtValue.length; i++) {
			nbtValue[i] = in.readNBT();
		}
	}

}
