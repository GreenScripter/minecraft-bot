package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;
import com.greenscripter.minecraftbot.utils.play.OptionallyDirectRegistry;

public class BlocksAttacksDamageReductionSub {

	// Composite BlocksAttacksDamageReductionSub -> {
	//   Basic ? FLOAT
	//   Optional ? [Basic ? HOLDERSET]
	//   Basic ? FLOAT
	//   Basic ? FLOAT
	// }

	public float horizontalBlockingAngle;
	public boolean typeRegistriesPresent;
	public OptionallyDirectRegistry typeHoldersetValue;

	public float base;
	public float factor;

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeFloat(horizontalBlockingAngle);
		out.writeBoolean(typeRegistriesPresent);
		if (typeRegistriesPresent) {
			out.writeOptionallyDirectRegistry(typeHoldersetValue);
		}
		out.writeFloat(base);
		out.writeFloat(factor);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		horizontalBlockingAngle = in.readFloat();
		typeRegistriesPresent = in.readBoolean();
		if (typeRegistriesPresent) {
			typeHoldersetValue = in.readOptionallyDirectRegistry();
		}
		base = in.readFloat();
		factor = in.readFloat();
	}

}
