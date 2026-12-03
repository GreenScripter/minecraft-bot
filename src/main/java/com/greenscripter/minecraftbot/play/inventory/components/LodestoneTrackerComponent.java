package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;
import com.greenscripter.minecraftbot.utils.play.Position;

public class LodestoneTrackerComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:lodestone_tracker");

	// Composite LodestoneTrackerComponent -> {
	//   Optional ? [Referenced ? (net/minecraft/core/GlobalPos.STREAM_CODEC) [
	//     Composite ? -> {
	//       Basic ? UTF8
	//       Basic ? BLOCKPOS
	//     }
	//   ]]
	//   Basic ? BOOL
	// }

	public boolean targetPresent;
	public String targetDimension;
	public Position targetPos;

	public boolean tracked;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeBoolean(targetPresent);
		if (targetPresent) {
			out.writeString(targetDimension);
			out.writePosition(targetPos);
		}
		out.writeBoolean(tracked);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		targetPresent = in.readBoolean();
		if (targetPresent) {
			targetDimension = in.readString();
			targetPos = in.readPosition();
		}
		tracked = in.readBoolean();
	}

}
