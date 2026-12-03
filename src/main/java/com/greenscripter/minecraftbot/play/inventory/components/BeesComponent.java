package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class BeesComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:bees");

	// PrefixedArray BeesComponent [Referenced ? (net/minecraft/world/level/block/entity/BeehiveBlockEntity$Occupant.STREAM_CODEC) [
	//   Composite BeehiveBlockEntityOccupantSub -> {
	//     Composite ? -> {
	//       Referenced ? (net/minecraft/world/entity/EntityType.STREAM_CODEC) [
	//         Basic ? VARINT
	//       ]
	//       Optional ? [Basic ? NBT]
	//     }
	//     Basic ? VARINT
	//     Basic ? VARINT
	//   }
	// ]]

	public BeehiveBlockEntityOccupantSub[] beehiveBlockEntityOccupantSub;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(beehiveBlockEntityOccupantSub.length);
		for (int i = 0; i < beehiveBlockEntityOccupantSub.length; i++) {
			beehiveBlockEntityOccupantSub[i].toBytes(out);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		beehiveBlockEntityOccupantSub = new BeehiveBlockEntityOccupantSub[in.readVarInt()];
		for (int i = 0; i < beehiveBlockEntityOccupantSub.length; i++) {
			beehiveBlockEntityOccupantSub[i] = new BeehiveBlockEntityOccupantSub();
			beehiveBlockEntityOccupantSub[i].fromBytes(in);
		}
	}

}
