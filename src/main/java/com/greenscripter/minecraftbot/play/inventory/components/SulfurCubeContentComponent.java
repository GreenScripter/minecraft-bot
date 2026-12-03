package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class SulfurCubeContentComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:sulfur_cube_content");

	// Referenced SulfurCubeContentComponent (net/minecraft/world/item/ItemStackTemplate.STREAM_CODEC) [
	//   Composite ItemStackTemplateSub -> {
	//     Referenced ? (net/minecraft/world/item/Item.STREAM_CODEC) [
	//       Basic ? VARINT
	//     ]
	//     Basic ? VARINT
	//     Basic ? COMPONENTS
	//   }
	// ]

	public ItemStackTemplateSub itemStackTemplateSub;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		itemStackTemplateSub.toBytes(out);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		itemStackTemplateSub = new ItemStackTemplateSub();
		itemStackTemplateSub.fromBytes(in);
	}

}
