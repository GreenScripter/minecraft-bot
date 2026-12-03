package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class BrewingFuelComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:brewing_fuel");

	// Composite BrewingFuelComponent -> {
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

	public boolean usesAAndNotB2;
	public int usesIntValue;

	public String usesUtf8Value;

	public boolean speedMultiplierAAndNotB2;
	public float speedMultiplierFloatValue;

	public String speedMultiplierUtf8Value;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeBoolean(usesAAndNotB2);
		if (usesAAndNotB2) {
			out.writeInt(usesIntValue);
		}
		if (!usesAAndNotB2) {
			out.writeString(usesUtf8Value);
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
		usesAAndNotB2 = in.readBoolean();
		if (usesAAndNotB2) {
			usesIntValue = in.readInt();
		}
		if (!usesAAndNotB2) {
			usesUtf8Value = in.readString();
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
