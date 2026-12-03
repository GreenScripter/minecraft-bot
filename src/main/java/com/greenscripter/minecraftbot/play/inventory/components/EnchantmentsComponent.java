package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class EnchantmentsComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:enchantments");

	// Composite EnchantmentsComponent -> {
	//   PrefixedArray ? [Composite EnchantmentsComponentEntry -> {
	//     Referenced ? (net/minecraft/world/item/enchantment/Enchantment.STREAM_CODEC) [
	//       Basic ? VARINT
	//     ]
	//     Basic ? VARINT
	//   }]
	// }

	public EnchantmentsComponentEntry[] lambdastatic2EnchantmentsComponentEntry;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(lambdastatic2EnchantmentsComponentEntry.length);
		for (int i = 0; i < lambdastatic2EnchantmentsComponentEntry.length; i++) {
			lambdastatic2EnchantmentsComponentEntry[i].toBytes(out);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		lambdastatic2EnchantmentsComponentEntry = new EnchantmentsComponentEntry[in.readVarInt()];
		for (int i = 0; i < lambdastatic2EnchantmentsComponentEntry.length; i++) {
			lambdastatic2EnchantmentsComponentEntry[i] = new EnchantmentsComponentEntry();
			lambdastatic2EnchantmentsComponentEntry[i].fromBytes(in);
		}
	}

}
