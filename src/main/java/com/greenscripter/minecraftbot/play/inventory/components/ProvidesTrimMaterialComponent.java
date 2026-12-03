package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.nbt.NBTComponent;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class ProvidesTrimMaterialComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:provides_trim_material");

	// OptionallyDirect ProvidesTrimMaterialComponent [Referenced ? (net/minecraft/world/item/equipment/trim/TrimMaterial.DIRECT_STREAM_CODEC) [
	//   Composite ? -> {
	//     Basic ? UTF8
	//     Referenced ? (net/minecraft/network/chat/ComponentSerialization.STREAM_CODEC) [
	//       Basic ? NBT
	//     ]
	//   }
	// ]]

	public int trimMaterial;
	public String paletteId;
	public NBTComponent description;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(trimMaterial + 1);
		if (trimMaterial == -1) {
			out.writeString(paletteId);
			out.writeNBT(description);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		trimMaterial = in.readVarInt() - 1;
		if (trimMaterial == -1) {
			paletteId = in.readString();
			description = in.readNBT();
		}
	}

}
