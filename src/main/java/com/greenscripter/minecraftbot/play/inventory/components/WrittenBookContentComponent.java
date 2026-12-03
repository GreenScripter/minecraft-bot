package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class WrittenBookContentComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:written_book_content");

	// Composite WrittenBookContentComponent -> {
	//   Composite ? -> {
	//     Basic ? UTF8
	//     Optional ? [Basic ? UTF8]
	//   }
	//   Basic ? UTF8
	//   Basic ? VARINT
	//   PrefixedArray ? [Composite WrittenBookContentComponentEntry -> {
	//     Referenced ? (net/minecraft/network/chat/ComponentSerialization.STREAM_CODEC) [
	//       Basic ? NBT
	//     ]
	//     Optional ? [Referenced ? (net/minecraft/network/chat/ComponentSerialization.STREAM_CODEC) [
	//       Basic ? NBT
	//     ]]
	//   }]
	//   Basic ? BOOL
	// }

	public String titleUtf8Value;
	public boolean titlePresent;
	public String titleUtf8Value2;

	public String author;
	public int generation;
	public WrittenBookContentComponentEntry[] pagesWrittenBookContentComponentEntry;

	public boolean resolved;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeString(titleUtf8Value);
		out.writeBoolean(titlePresent);
		if (titlePresent) {
			out.writeString(titleUtf8Value2);
		}
		out.writeString(author);
		out.writeVarInt(generation);
		out.writeVarInt(pagesWrittenBookContentComponentEntry.length);
		for (int i = 0; i < pagesWrittenBookContentComponentEntry.length; i++) {
			pagesWrittenBookContentComponentEntry[i].toBytes(out);
		}
		out.writeBoolean(resolved);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		titleUtf8Value = in.readString();
		titlePresent = in.readBoolean();
		if (titlePresent) {
			titleUtf8Value2 = in.readString();
		}
		author = in.readString();
		generation = in.readVarInt();
		pagesWrittenBookContentComponentEntry = new WrittenBookContentComponentEntry[in.readVarInt()];
		for (int i = 0; i < pagesWrittenBookContentComponentEntry.length; i++) {
			pagesWrittenBookContentComponentEntry[i] = new WrittenBookContentComponentEntry();
			pagesWrittenBookContentComponentEntry[i].fromBytes(in);
		}
		resolved = in.readBoolean();
	}

}
