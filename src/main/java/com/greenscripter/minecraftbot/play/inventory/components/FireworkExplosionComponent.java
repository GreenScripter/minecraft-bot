package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class FireworkExplosionComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:firework_explosion");

	// Composite FireworkExplosionComponent -> {
	//   Referenced ? (net/minecraft/world/item/component/FireworkExplosion$Shape.STREAM_CODEC) [
	//     Basic ? VARINT
	//   ]
	//   Referenced ? (net/minecraft/world/item/component/FireworkExplosion.COLOR_LIST_STREAM_CODEC) [
	//     PrefixedArray ? [Basic ? INT]
	//   ]
	//   Referenced ? (net/minecraft/world/item/component/FireworkExplosion.COLOR_LIST_STREAM_CODEC) [
	//     PrefixedArray ? [Basic ? INT]
	//   ]
	//   Basic ? BOOL
	//   Basic ? BOOL
	// }

	public int shape;
	public int[] colorsIntValue;

	public int[] fadeColorsIntValue;

	public boolean hasTrail;
	public boolean hasTwinkle;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(shape);
		out.writeVarInt(colorsIntValue.length);
		for (int i = 0; i < colorsIntValue.length; i++) {
			out.writeInt(colorsIntValue[i]);
		}
		out.writeVarInt(fadeColorsIntValue.length);
		for (int i = 0; i < fadeColorsIntValue.length; i++) {
			out.writeInt(fadeColorsIntValue[i]);
		}
		out.writeBoolean(hasTrail);
		out.writeBoolean(hasTwinkle);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		shape = in.readVarInt();
		colorsIntValue = new int[in.readVarInt()];
		for (int i = 0; i < colorsIntValue.length; i++) {
			colorsIntValue[i] = in.readInt();
		}
		fadeColorsIntValue = new int[in.readVarInt()];
		for (int i = 0; i < fadeColorsIntValue.length; i++) {
			fadeColorsIntValue[i] = in.readInt();
		}
		hasTrail = in.readBoolean();
		hasTwinkle = in.readBoolean();
	}

}
