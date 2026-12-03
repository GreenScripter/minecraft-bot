package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.nbt.NBTComponent;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class BlockEntityDataComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:block_entity_data");

	// Composite BlockEntityDataComponent -> {
	//   Basic ? VARINT
	//   Optional ? [Basic ? NBT]
	// }

	public int varintValue;
	public boolean present;
	public NBTComponent nbtValue;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(varintValue);
		out.writeBoolean(present);
		if (present) {
			out.writeNBT(nbtValue);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		varintValue = in.readVarInt();
		present = in.readBoolean();
		if (present) {
			nbtValue = in.readNBT();
		}
	}

}
