package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class ToolComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:tool");

	// Composite ToolComponent -> {
	//   PrefixedArray ? [Referenced ? (net/minecraft/world/item/component/Tool$Rule.STREAM_CODEC) [
	//     Composite ToolRuleSub -> {
	//       Basic ? HOLDERSET
	//       Optional ? [Basic ? FLOAT]
	//       Optional ? [Basic ? BOOL]
	//     }
	//   ]]
	//   Basic ? FLOAT
	//   Basic ? VARINT
	//   Basic ? BOOL
	// }

	public ToolRuleSub[] rulesToolRuleSub;

	public float defaultMiningSpeed;
	public int damagePerBlock;
	public boolean canDestroyBlocksInCreative;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(rulesToolRuleSub.length);
		for (int i = 0; i < rulesToolRuleSub.length; i++) {
			rulesToolRuleSub[i].toBytes(out);
		}
		out.writeFloat(defaultMiningSpeed);
		out.writeVarInt(damagePerBlock);
		out.writeBoolean(canDestroyBlocksInCreative);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		rulesToolRuleSub = new ToolRuleSub[in.readVarInt()];
		for (int i = 0; i < rulesToolRuleSub.length; i++) {
			rulesToolRuleSub[i] = new ToolRuleSub();
			rulesToolRuleSub[i].fromBytes(in);
		}
		defaultMiningSpeed = in.readFloat();
		damagePerBlock = in.readVarInt();
		canDestroyBlocksInCreative = in.readBoolean();
	}

}
