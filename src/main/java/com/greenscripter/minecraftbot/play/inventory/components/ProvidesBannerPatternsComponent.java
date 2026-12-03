package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;
import com.greenscripter.minecraftbot.utils.play.OptionallyDirectRegistry;

public class ProvidesBannerPatternsComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:provides_banner_patterns");

	// Basic ProvidesBannerPatternsComponent HOLDERSET

	public OptionallyDirectRegistry holdersetValue;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeOptionallyDirectRegistry(holdersetValue);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		holdersetValue = in.readOptionallyDirectRegistry();
	}

}
