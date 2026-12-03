package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class WritableBookContentComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:writable_book_content");

	// PrefixedArray WritableBookContentComponent [Composite WritableBookContentComponentEntry -> {
	//   Basic ? UTF8
	//   Optional ? [Basic ? UTF8]
	// }]

	public WritableBookContentComponentEntry[] writableBookContentComponentEntry;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(writableBookContentComponentEntry.length);
		for (int i = 0; i < writableBookContentComponentEntry.length; i++) {
			writableBookContentComponentEntry[i].toBytes(out);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		writableBookContentComponentEntry = new WritableBookContentComponentEntry[in.readVarInt()];
		for (int i = 0; i < writableBookContentComponentEntry.length; i++) {
			writableBookContentComponentEntry[i] = new WritableBookContentComponentEntry();
			writableBookContentComponentEntry[i].fromBytes(in);
		}
	}

}
