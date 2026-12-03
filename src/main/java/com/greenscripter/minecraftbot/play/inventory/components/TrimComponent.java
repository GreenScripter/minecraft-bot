package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.nbt.NBTComponent;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class TrimComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:trim");

	// Composite TrimComponent -> {
	//   Referenced ? (net/minecraft/world/item/equipment/trim/TrimMaterial.STREAM_CODEC) [
	//     OptionallyDirect ? [Referenced ? (net/minecraft/world/item/equipment/trim/TrimMaterial.DIRECT_STREAM_CODEC) [
	//       Composite ? -> {
	//         Basic ? UTF8
	//         Referenced ? (net/minecraft/network/chat/ComponentSerialization.STREAM_CODEC) [
	//           Basic ? NBT
	//         ]
	//       }
	//     ]]
	//   ]
	//   Referenced ? (net/minecraft/world/item/equipment/trim/TrimPattern.STREAM_CODEC) [
	//     OptionallyDirect ? [Referenced ? (net/minecraft/world/item/equipment/trim/TrimPattern.DIRECT_STREAM_CODEC) [
	//       Composite ? -> {
	//         Basic ? UTF8
	//         Referenced ? (net/minecraft/network/chat/ComponentSerialization.STREAM_CODEC) [
	//           Basic ? NBT
	//         ]
	//         Basic ? BOOL
	//       }
	//     ]]
	//   ]
	// }

	public int materialTrimMaterial;
	public String materialPaletteId;
	public NBTComponent materialDescription;

	public int patternTrimPattern;
	public String patternAssetId;
	public NBTComponent patternDescription;
	public boolean patternDecal;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(materialTrimMaterial + 1);
		if (materialTrimMaterial == -1) {
			out.writeString(materialPaletteId);
			out.writeNBT(materialDescription);
		}
		out.writeVarInt(patternTrimPattern + 1);
		if (patternTrimPattern == -1) {
			out.writeString(patternAssetId);
			out.writeNBT(patternDescription);
			out.writeBoolean(patternDecal);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		materialTrimMaterial = in.readVarInt() - 1;
		if (materialTrimMaterial == -1) {
			materialPaletteId = in.readString();
			materialDescription = in.readNBT();
		}
		patternTrimPattern = in.readVarInt() - 1;
		if (patternTrimPattern == -1) {
			patternAssetId = in.readString();
			patternDescription = in.readNBT();
			patternDecal = in.readBoolean();
		}
	}

}
