package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class UseRemainderComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:use_remainder");

	// Composite UseRemainderComponent -> {
	//   Referenced ? (net/minecraft/world/item/ItemStackTemplate.STREAM_CODEC) [
	//     Composite ItemStackTemplateSub -> {
	//       Referenced ? (net/minecraft/world/item/Item.STREAM_CODEC) [
	//         Basic ? VARINT
	//       ]
	//       Basic ? VARINT
	//       Basic ? COMPONENTS
	//     }
	//   ]
	// }

	public ItemStackTemplateSub convertInto;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		convertInto.toBytes(out);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		convertInto = new ItemStackTemplateSub();
		convertInto.fromBytes(in);
	}

}
