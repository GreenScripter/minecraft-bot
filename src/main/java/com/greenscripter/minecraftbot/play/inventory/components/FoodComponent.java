package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class FoodComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:food");

	// Composite FoodComponent -> {
	//   Basic ? VARINT
	//   Basic ? FLOAT
	//   Basic ? BOOL
	// }

	public int nutrition;
	public float saturation;
	public boolean canAlwaysEat;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(nutrition);
		out.writeFloat(saturation);
		out.writeBoolean(canAlwaysEat);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		nutrition = in.readVarInt();
		saturation = in.readFloat();
		canAlwaysEat = in.readBoolean();
	}

}
