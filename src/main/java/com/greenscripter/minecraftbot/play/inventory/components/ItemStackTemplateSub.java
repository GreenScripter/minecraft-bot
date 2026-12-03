package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.play.inventory.Components;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class ItemStackTemplateSub {

	// Composite ItemStackTemplateSub -> {
	//   Referenced ? (net/minecraft/world/item/Item.STREAM_CODEC) [
	//     Basic ? VARINT
	//   ]
	//   Basic ? VARINT
	//   Basic ? COMPONENTS
	// }

	public int item;
	public int count;
	public Components components;

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(item);
		out.writeVarInt(count);
		out.writeComponents(components);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		item = in.readVarInt();
		count = in.readVarInt();
		components = in.readComponents();
	}

}
