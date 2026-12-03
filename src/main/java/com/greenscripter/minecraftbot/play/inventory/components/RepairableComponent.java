package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;
import com.greenscripter.minecraftbot.utils.play.OptionallyDirectRegistry;

public class RepairableComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:repairable");

	// Composite RepairableComponent -> {
	//   Basic ? HOLDERSET
	// }

	public OptionallyDirectRegistry items;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeOptionallyDirectRegistry(items);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		items = in.readOptionallyDirectRegistry();
	}

}
