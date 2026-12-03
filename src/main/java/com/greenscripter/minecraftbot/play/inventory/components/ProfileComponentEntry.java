package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class ProfileComponentEntry {

	// Composite ProfileComponentEntry -> {
	//   Basic ? UTF8
	//   Basic ? UTF8
	//   Optional ? [Basic ? UTF8]
	// }

	public String utf8Value;
	public String utf8Value2;
	public boolean present;
	public String utf8Value3;

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeString(utf8Value);
		out.writeString(utf8Value2);
		out.writeBoolean(present);
		if (present) {
			out.writeString(utf8Value3);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		utf8Value = in.readString();
		utf8Value2 = in.readString();
		present = in.readBoolean();
		if (present) {
			utf8Value3 = in.readString();
		}
	}

}
