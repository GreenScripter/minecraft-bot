package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class ChargedProjectilesComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:charged_projectiles");

	// PrefixedArray ChargedProjectilesComponent [Referenced ? (net/minecraft/world/item/ItemStackTemplate.STREAM_CODEC) [
	//   Composite ItemStackTemplateSub -> {
	//     Referenced ? (net/minecraft/world/item/Item.STREAM_CODEC) [
	//       Basic ? VARINT
	//     ]
	//     Basic ? VARINT
	//     Basic ? COMPONENTS
	//   }
	// ]]

	public ItemStackTemplateSub[] itemStackTemplateSub;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(itemStackTemplateSub.length);
		for (int i = 0; i < itemStackTemplateSub.length; i++) {
			itemStackTemplateSub[i].toBytes(out);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		itemStackTemplateSub = new ItemStackTemplateSub[in.readVarInt()];
		for (int i = 0; i < itemStackTemplateSub.length; i++) {
			itemStackTemplateSub[i] = new ItemStackTemplateSub();
			itemStackTemplateSub[i].fromBytes(in);
		}
	}

}
