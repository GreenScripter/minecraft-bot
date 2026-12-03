package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class ContainerComponentEntry {

	// Optional ContainerComponentEntry [Referenced ? (net/minecraft/world/item/ItemStackTemplate.STREAM_CODEC) [
	//   Composite ItemStackTemplateSub -> {
	//     Referenced ? (net/minecraft/world/item/Item.STREAM_CODEC) [
	//       Basic ? VARINT
	//     ]
	//     Basic ? VARINT
	//     Basic ? COMPONENTS
	//   }
	// ]]

	public boolean present;
	public ItemStackTemplateSub itemStackTemplateSub;

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeBoolean(present);
		if (present) {
			itemStackTemplateSub.toBytes(out);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		present = in.readBoolean();
		if (present) {
			itemStackTemplateSub = new ItemStackTemplateSub();
			itemStackTemplateSub.fromBytes(in);
		}
	}

}
