package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class UseCooldownComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:use_cooldown");

	// Composite UseCooldownComponent -> {
	//   Basic ? FLOAT
	//   Optional ? [Basic ? UTF8]
	// }

	public float seconds;
	public boolean cooldownGroupPresent;
	public String cooldownGroupUtf8Value;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeFloat(seconds);
		out.writeBoolean(cooldownGroupPresent);
		if (cooldownGroupPresent) {
			out.writeString(cooldownGroupUtf8Value);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		seconds = in.readFloat();
		cooldownGroupPresent = in.readBoolean();
		if (cooldownGroupPresent) {
			cooldownGroupUtf8Value = in.readString();
		}
	}

}
