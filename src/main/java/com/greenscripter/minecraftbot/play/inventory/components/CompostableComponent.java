package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class CompostableComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:compostable");

	// Composite CompostableComponent -> {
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
	// }

	public boolean layersAAndNotB2;
	public int layersIntValue;

	public String layersUtf8Value;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeBoolean(layersAAndNotB2);
		if (layersAAndNotB2) {
			out.writeInt(layersIntValue);
		}
		if (!layersAAndNotB2) {
			out.writeString(layersUtf8Value);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		layersAAndNotB2 = in.readBoolean();
		if (layersAAndNotB2) {
			layersIntValue = in.readInt();
		}
		if (!layersAAndNotB2) {
			layersUtf8Value = in.readString();
		}
	}

}
