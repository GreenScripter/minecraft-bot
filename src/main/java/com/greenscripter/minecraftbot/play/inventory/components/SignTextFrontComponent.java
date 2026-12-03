package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.nbt.NBTComponent;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class SignTextFrontComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:sign_text_front");

	// Composite SignTextFrontComponent -> {
	//   FixedArray(4) ? [Referenced ? (net/minecraft/network/chat/ComponentSerialization.STREAM_CODEC) [
	//     Basic ? NBT
	//   ]]
	//   Optional ? [FixedArray(4) ? [Referenced ? (net/minecraft/network/chat/ComponentSerialization.STREAM_CODEC) [
	//     Basic ? NBT
	//   ]]]
	//   Referenced ? (net/minecraft/world/item/DyeColor.STREAM_CODEC) [
	//     Basic ? VARINT
	//   ]
	//   Basic ? BOOL
	// }

	public NBTComponent[] lambdastatic4NbtValue;

	public boolean filteredMessagesForSerializationPresent;
	public NBTComponent[] filteredMessagesForSerializationNbtValue;

	public int lambdastatic5;
	public boolean lambdastatic6;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		for (int i = 0; i < 4; i++) {
			out.writeNBT(lambdastatic4NbtValue[i]);
		}
		out.writeBoolean(filteredMessagesForSerializationPresent);
		if (filteredMessagesForSerializationPresent) {
			for (int i = 0; i < 4; i++) {
				out.writeNBT(filteredMessagesForSerializationNbtValue[i]);
			}
		}
		out.writeVarInt(lambdastatic5);
		out.writeBoolean(lambdastatic6);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		lambdastatic4NbtValue = new NBTComponent[4];
		for (int i = 0; i < 4; i++) {
			lambdastatic4NbtValue[i] = in.readNBT();
		}
		filteredMessagesForSerializationPresent = in.readBoolean();
		if (filteredMessagesForSerializationPresent) {
			filteredMessagesForSerializationNbtValue = new NBTComponent[4];
			for (int i = 0; i < 4; i++) {
				filteredMessagesForSerializationNbtValue[i] = in.readNBT();
			}
		}
		lambdastatic5 = in.readVarInt();
		lambdastatic6 = in.readBoolean();
	}

}
