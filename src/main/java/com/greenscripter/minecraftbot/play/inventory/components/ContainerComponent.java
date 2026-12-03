package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class ContainerComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:container");

	// PrefixedArray ContainerComponent [Optional ContainerComponentEntry [Referenced ? (net/minecraft/world/item/ItemStackTemplate.STREAM_CODEC) [
	//   Composite ItemStackTemplateSub -> {
	//     Referenced ? (net/minecraft/world/item/Item.STREAM_CODEC) [
	//       Basic ? VARINT
	//     ]
	//     Basic ? VARINT
	//     Basic ? COMPONENTS
	//   }
	// ]]]

	public ContainerComponentEntry[] containerComponentEntry;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(containerComponentEntry.length);
		for (int i = 0; i < containerComponentEntry.length; i++) {
			containerComponentEntry[i].toBytes(out);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		containerComponentEntry = new ContainerComponentEntry[in.readVarInt()];
		for (int i = 0; i < containerComponentEntry.length; i++) {
			containerComponentEntry[i] = new ContainerComponentEntry();
			containerComponentEntry[i].fromBytes(in);
		}
	}

}
