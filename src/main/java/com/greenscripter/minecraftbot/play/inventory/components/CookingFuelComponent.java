package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class CookingFuelComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:cooking_fuel");

	// Composite CookingFuelComponent -> {
	//   Referenced ? (net/minecraft/world/level/storage/loot/providers/number/ints/ResolvableInt.STREAM_CODEC) [
	//     Either ? -> {
	//       Referenced ? (net/minecraft/world/level/storage/loot/providers/number/ints/ResolvableInt$Constant.STREAM_CODEC) [
	//         Basic ? INT
	//       ]
	//       Referenced ? (net/minecraft/world/level/storage/loot/providers/number/ints/ResolvableInt$Reference.STREAM_CODEC) [
	//         Basic ? UTF8
	//       ]
	//     }
	//   ]
	//   Referenced ? (net/minecraft/world/level/storage/loot/providers/number/floats/ResolvableFloat.STREAM_CODEC) [
	//     Either ? -> {
	//       Referenced ? (net/minecraft/world/level/storage/loot/providers/number/floats/ResolvableFloat$Constant.STREAM_CODEC) [
	//         Basic ? FLOAT
	//       ]
	//       Referenced ? (net/minecraft/world/level/storage/loot/providers/number/floats/ResolvableFloat$Reference.STREAM_CODEC) [
	//         Basic ? UTF8
	//       ]
	//     }
	//   ]
	// }

	public boolean burnTimeAAndNotB2;
	public int burnTimeIntValue;

	public String burnTimeUtf8Value;

	public boolean speedMultiplierAAndNotB2;
	public float speedMultiplierFloatValue;

	public String speedMultiplierUtf8Value;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeBoolean(burnTimeAAndNotB2);
		if (burnTimeAAndNotB2) {
			out.writeInt(burnTimeIntValue);
		}
		if (!burnTimeAAndNotB2) {
			out.writeString(burnTimeUtf8Value);
		}
		out.writeBoolean(speedMultiplierAAndNotB2);
		if (speedMultiplierAAndNotB2) {
			out.writeFloat(speedMultiplierFloatValue);
		}
		if (!speedMultiplierAAndNotB2) {
			out.writeString(speedMultiplierUtf8Value);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		burnTimeAAndNotB2 = in.readBoolean();
		if (burnTimeAAndNotB2) {
			burnTimeIntValue = in.readInt();
		}
		if (!burnTimeAAndNotB2) {
			burnTimeUtf8Value = in.readString();
		}
		speedMultiplierAAndNotB2 = in.readBoolean();
		if (speedMultiplierAAndNotB2) {
			speedMultiplierFloatValue = in.readFloat();
		}
		if (!speedMultiplierAAndNotB2) {
			speedMultiplierUtf8Value = in.readString();
		}
	}

}
