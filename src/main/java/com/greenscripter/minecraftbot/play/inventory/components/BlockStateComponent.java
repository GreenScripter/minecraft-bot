package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class BlockStateComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:block_state");

	// Referenced BlockStateComponent (net/minecraft/world/item/component/BlockItemStateProperties.PROPERTIES_STREAM_CODEC) [
	//   PrefixedArray ? [Composite BlockStateComponentEntry -> {
	//     Basic ? UTF8
	//     Basic ? UTF8
	//   }]
	// ]

	public BlockStateComponentEntry[] blockStateComponentEntry;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(blockStateComponentEntry.length);
		for (int i = 0; i < blockStateComponentEntry.length; i++) {
			blockStateComponentEntry[i].toBytes(out);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		blockStateComponentEntry = new BlockStateComponentEntry[in.readVarInt()];
		for (int i = 0; i < blockStateComponentEntry.length; i++) {
			blockStateComponentEntry[i] = new BlockStateComponentEntry();
			blockStateComponentEntry[i].fromBytes(in);
		}
	}

}
