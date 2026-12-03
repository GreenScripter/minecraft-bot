package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;
import com.greenscripter.minecraftbot.utils.play.OptionallyDirectRegistry;

public class MobVisibilityComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:mob_visibility");

	// Composite MobVisibilityComponent -> {
	//   Basic ? HOLDERSET
	//   Basic ? FLOAT
	// }

	public OptionallyDirectRegistry targetingEntityTypes;
	public float visibility;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeOptionallyDirectRegistry(targetingEntityTypes);
		out.writeFloat(visibility);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		targetingEntityTypes = in.readOptionallyDirectRegistry();
		visibility = in.readFloat();
	}

}
