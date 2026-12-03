package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class WeaponComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:weapon");

	// Composite WeaponComponent -> {
	//   Basic ? VARINT
	//   Basic ? FLOAT
	// }

	public int itemDamagePerAttack;
	public float disableBlockingForSeconds;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(itemDamagePerAttack);
		out.writeFloat(disableBlockingForSeconds);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		itemDamagePerAttack = in.readVarInt();
		disableBlockingForSeconds = in.readFloat();
	}

}
