package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class DyedColorComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:dyed_color");

	// Composite DyedColorComponent -> {
	//   Basic ? INT
	// }

	public int rgb;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeInt(rgb);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		rgb = in.readInt();
	}

}
