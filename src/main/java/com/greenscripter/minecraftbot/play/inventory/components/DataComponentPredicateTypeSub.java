package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class DataComponentPredicateTypeSub {

	// Either DataComponentPredicateTypeSub -> {
	//   Basic ? VARINT
	//   Basic ? VARINT
	// }

	public boolean aAndNotB;
	public int varintValue;

	public int varintValue2;

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeBoolean(aAndNotB);
		if (aAndNotB) {
			out.writeVarInt(varintValue);
		}
		if (!aAndNotB) {
			out.writeVarInt(varintValue2);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		aAndNotB = in.readBoolean();
		if (aAndNotB) {
			varintValue = in.readVarInt();
		}
		if (!aAndNotB) {
			varintValue2 = in.readVarInt();
		}
	}

}
