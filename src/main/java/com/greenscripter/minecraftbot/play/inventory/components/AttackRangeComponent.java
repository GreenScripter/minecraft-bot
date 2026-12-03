package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class AttackRangeComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:attack_range");

	// Composite AttackRangeComponent -> {
	//   Basic ? FLOAT
	//   Basic ? FLOAT
	//   Basic ? FLOAT
	//   Basic ? FLOAT
	//   Basic ? FLOAT
	//   Basic ? FLOAT
	// }

	public float minReach;
	public float maxReach;
	public float minCreativeReach;
	public float maxCreativeReach;
	public float hitboxMargin;
	public float mobFactor;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeFloat(minReach);
		out.writeFloat(maxReach);
		out.writeFloat(minCreativeReach);
		out.writeFloat(maxCreativeReach);
		out.writeFloat(hitboxMargin);
		out.writeFloat(mobFactor);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		minReach = in.readFloat();
		maxReach = in.readFloat();
		minCreativeReach = in.readFloat();
		maxCreativeReach = in.readFloat();
		hitboxMargin = in.readFloat();
		mobFactor = in.readFloat();
	}

}
