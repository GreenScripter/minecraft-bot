package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;
import com.greenscripter.minecraftbot.utils.play.OptionallyDirectRegistry;

public class DamageResistantComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:damage_resistant");

	// Composite DamageResistantComponent -> {
	//   Basic ? HOLDERSET
	// }

	public OptionallyDirectRegistry types;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeOptionallyDirectRegistry(types);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		types = in.readOptionallyDirectRegistry();
	}

}
