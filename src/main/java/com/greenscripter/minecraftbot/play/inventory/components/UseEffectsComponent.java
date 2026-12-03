package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class UseEffectsComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:use_effects");

	// Composite UseEffectsComponent -> {
	//   Basic ? BOOL
	//   Basic ? BOOL
	//   Basic ? FLOAT
	// }

	public boolean canSprint;
	public boolean interactVibrations;
	public float speedMultiplier;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeBoolean(canSprint);
		out.writeBoolean(interactVibrations);
		out.writeFloat(speedMultiplier);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		canSprint = in.readBoolean();
		interactVibrations = in.readBoolean();
		speedMultiplier = in.readFloat();
	}

}
