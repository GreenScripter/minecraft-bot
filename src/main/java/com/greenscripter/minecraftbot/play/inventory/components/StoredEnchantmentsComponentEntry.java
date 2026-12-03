package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class StoredEnchantmentsComponentEntry {

	// Composite StoredEnchantmentsComponentEntry -> {
	//   Referenced ? (net/minecraft/world/item/enchantment/Enchantment.STREAM_CODEC) [
	//     Basic ? VARINT
	//   ]
	//   Basic ? VARINT
	// }

	public int varintValue;
	public int varintValue2;

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(varintValue);
		out.writeVarInt(varintValue2);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		varintValue = in.readVarInt();
		varintValue2 = in.readVarInt();
	}

}
