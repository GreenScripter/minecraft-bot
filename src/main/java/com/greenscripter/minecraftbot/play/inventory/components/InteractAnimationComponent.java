package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class InteractAnimationComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:interact_animation");

	// Composite InteractAnimationComponent -> {
	//   Referenced ? (net/minecraft/world/item/SwingAnimationType.STREAM_CODEC) [
	//     Basic ? VARINT
	//   ]
	//   Basic ? VARINT
	// }

	public int type;
	public int duration;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(type);
		out.writeVarInt(duration);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		type = in.readVarInt();
		duration = in.readVarInt();
	}

}
