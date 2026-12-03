package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class BlockStateComponentEntry {

	// Composite BlockStateComponentEntry -> {
	//   Basic ? UTF8
	//   Basic ? UTF8
	// }

	public String utf8Value;
	public String utf8Value2;

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeString(utf8Value);
		out.writeString(utf8Value2);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		utf8Value = in.readString();
		utf8Value2 = in.readString();
	}

}
