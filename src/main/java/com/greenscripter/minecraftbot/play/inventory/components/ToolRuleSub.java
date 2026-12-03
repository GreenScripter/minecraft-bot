package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;
import com.greenscripter.minecraftbot.utils.play.OptionallyDirectRegistry;

public class ToolRuleSub {

	// Composite ToolRuleSub -> {
	//   Basic ? HOLDERSET
	//   Optional ? [Basic ? FLOAT]
	//   Optional ? [Basic ? BOOL]
	// }

	public OptionallyDirectRegistry blocks;
	public boolean speedPresent;
	public float speedFloatValue;

	public boolean correctForDropsPresent;
	public boolean correctForDropsBoolValue;

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeOptionallyDirectRegistry(blocks);
		out.writeBoolean(speedPresent);
		if (speedPresent) {
			out.writeFloat(speedFloatValue);
		}
		out.writeBoolean(correctForDropsPresent);
		if (correctForDropsPresent) {
			out.writeBoolean(correctForDropsBoolValue);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		blocks = in.readOptionallyDirectRegistry();
		speedPresent = in.readBoolean();
		if (speedPresent) {
			speedFloatValue = in.readFloat();
		}
		correctForDropsPresent = in.readBoolean();
		if (correctForDropsPresent) {
			correctForDropsBoolValue = in.readBoolean();
		}
	}

}
