package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class StoredEnchantmentsComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:stored_enchantments");

	// Composite StoredEnchantmentsComponent -> {
	//   PrefixedArray ? [Composite StoredEnchantmentsComponentEntry -> {
	//     Referenced ? (net/minecraft/world/item/enchantment/Enchantment.STREAM_CODEC) [
	//       Basic ? VARINT
	//     ]
	//     Basic ? VARINT
	//   }]
	// }

	public StoredEnchantmentsComponentEntry[] lambdastatic2StoredEnchantmentsComponentEntry;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(lambdastatic2StoredEnchantmentsComponentEntry.length);
		for (int i = 0; i < lambdastatic2StoredEnchantmentsComponentEntry.length; i++) {
			lambdastatic2StoredEnchantmentsComponentEntry[i].toBytes(out);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		lambdastatic2StoredEnchantmentsComponentEntry = new StoredEnchantmentsComponentEntry[in.readVarInt()];
		for (int i = 0; i < lambdastatic2StoredEnchantmentsComponentEntry.length; i++) {
			lambdastatic2StoredEnchantmentsComponentEntry[i] = new StoredEnchantmentsComponentEntry();
			lambdastatic2StoredEnchantmentsComponentEntry[i].fromBytes(in);
		}
	}

}
