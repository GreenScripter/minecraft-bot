package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class ZombieNautilusVariantComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:zombie_nautilus/variant");

	// Basic ZombieNautilusVariantComponent VARINT

	public int varintValue;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(varintValue);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		varintValue = in.readVarInt();
	}

}
