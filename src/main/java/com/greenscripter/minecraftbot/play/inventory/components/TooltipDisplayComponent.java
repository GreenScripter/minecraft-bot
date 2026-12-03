package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class TooltipDisplayComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:tooltip_display");

	// Composite TooltipDisplayComponent -> {
	//   Basic ? BOOL
	//   PrefixedArray ? [Basic ? VARINT]
	// }

	public boolean hideTooltip;
	public int[] hiddenComponentsVarintValue;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeBoolean(hideTooltip);
		out.writeVarInt(hiddenComponentsVarintValue.length);
		for (int i = 0; i < hiddenComponentsVarintValue.length; i++) {
			out.writeVarInt(hiddenComponentsVarintValue[i]);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		hideTooltip = in.readBoolean();
		hiddenComponentsVarintValue = new int[in.readVarInt()];
		for (int i = 0; i < hiddenComponentsVarintValue.length; i++) {
			hiddenComponentsVarintValue[i] = in.readVarInt();
		}
	}

}
