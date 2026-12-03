package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class TooltipStyleComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:tooltip_style");

	// Basic TooltipStyleComponent UTF8

	public String utf8Value;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeString(utf8Value);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		utf8Value = in.readString();
	}

}
