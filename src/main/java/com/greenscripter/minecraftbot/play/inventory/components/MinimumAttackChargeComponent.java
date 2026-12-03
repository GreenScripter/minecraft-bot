package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class MinimumAttackChargeComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:minimum_attack_charge");

	// Basic MinimumAttackChargeComponent FLOAT

	public float floatValue;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeFloat(floatValue);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		floatValue = in.readFloat();
	}

}
