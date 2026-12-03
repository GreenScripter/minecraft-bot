package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.nbt.NBTComponent;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class DebugStickStateComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:debug_stick_state");

	// Basic DebugStickStateComponent NBT

	public NBTComponent nbtValue;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeNBT(nbtValue);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		nbtValue = in.readNBT();
	}

}
