package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.nbt.NBTComponent;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class PaintingVariantComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:painting/variant");

	// OptionallyDirect PaintingVariantComponent [Referenced ? (net/minecraft/world/entity/decoration/painting/PaintingVariant.DIRECT_STREAM_CODEC) [
	//   Composite ? -> {
	//     Basic ? VARINT
	//     Basic ? VARINT
	//     Basic ? UTF8
	//     Referenced ? (net/minecraft/network/chat/ComponentSerialization.TRUSTED_OPTIONAL_STREAM_CODEC) [
	//       Optional ? [Referenced ? (net/minecraft/network/chat/ComponentSerialization.TRUSTED_STREAM_CODEC) [
	//         Basic ? NBT
	//       ]]
	//     ]
	//     Referenced ? (net/minecraft/network/chat/ComponentSerialization.TRUSTED_OPTIONAL_STREAM_CODEC) [
	//       Optional ? [Referenced ? (net/minecraft/network/chat/ComponentSerialization.TRUSTED_STREAM_CODEC) [
	//         Basic ? NBT
	//       ]]
	//     ]
	//   }
	// ]]

	public int paintingVariant;
	public int width;
	public int height;
	public String assetId;
	public boolean titlePresent;
	public NBTComponent titleNbtValue;

	public boolean authorPresent;
	public NBTComponent authorNbtValue;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(paintingVariant + 1);
		if (paintingVariant == -1) {
			out.writeVarInt(width);
			out.writeVarInt(height);
			out.writeString(assetId);
			out.writeBoolean(titlePresent);
			if (titlePresent) {
				out.writeNBT(titleNbtValue);
			}
			out.writeBoolean(authorPresent);
			if (authorPresent) {
				out.writeNBT(authorNbtValue);
			}
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		paintingVariant = in.readVarInt() - 1;
		if (paintingVariant == -1) {
			width = in.readVarInt();
			height = in.readVarInt();
			assetId = in.readString();
			titlePresent = in.readBoolean();
			if (titlePresent) {
				titleNbtValue = in.readNBT();
			}
			authorPresent = in.readBoolean();
			if (authorPresent) {
				authorNbtValue = in.readNBT();
			}
		}
	}

}
