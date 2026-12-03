package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class PotDecorationsComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:pot_decorations");

	// Composite PotDecorationsComponent -> {
	//   Optional ? [Referenced ? (net/minecraft/world/item/ItemStackTemplate.STREAM_CODEC) [
	//     Composite ItemStackTemplateSub -> {
	//       Referenced ? (net/minecraft/world/item/Item.STREAM_CODEC) [
	//         Basic ? VARINT
	//       ]
	//       Basic ? VARINT
	//       Basic ? COMPONENTS
	//     }
	//   ]]
	//   Optional ? [Referenced ? (net/minecraft/world/item/ItemStackTemplate.STREAM_CODEC) [
	//     Composite ItemStackTemplateSub -> {
	//       Referenced ? (net/minecraft/world/item/Item.STREAM_CODEC) [
	//         Basic ? VARINT
	//       ]
	//       Basic ? VARINT
	//       Basic ? COMPONENTS
	//     }
	//   ]]
	//   Optional ? [Referenced ? (net/minecraft/world/item/ItemStackTemplate.STREAM_CODEC) [
	//     Composite ItemStackTemplateSub -> {
	//       Referenced ? (net/minecraft/world/item/Item.STREAM_CODEC) [
	//         Basic ? VARINT
	//       ]
	//       Basic ? VARINT
	//       Basic ? COMPONENTS
	//     }
	//   ]]
	//   Optional ? [Referenced ? (net/minecraft/world/item/ItemStackTemplate.STREAM_CODEC) [
	//     Composite ItemStackTemplateSub -> {
	//       Referenced ? (net/minecraft/world/item/Item.STREAM_CODEC) [
	//         Basic ? VARINT
	//       ]
	//       Basic ? VARINT
	//       Basic ? COMPONENTS
	//     }
	//   ]]
	// }

	public boolean backPresent;
	public ItemStackTemplateSub backItemStackTemplateSub;

	public boolean leftPresent;
	public ItemStackTemplateSub leftItemStackTemplateSub;

	public boolean rightPresent;
	public ItemStackTemplateSub rightItemStackTemplateSub;

	public boolean frontPresent;
	public ItemStackTemplateSub frontItemStackTemplateSub;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeBoolean(backPresent);
		if (backPresent) {
			backItemStackTemplateSub.toBytes(out);
		}
		out.writeBoolean(leftPresent);
		if (leftPresent) {
			leftItemStackTemplateSub.toBytes(out);
		}
		out.writeBoolean(rightPresent);
		if (rightPresent) {
			rightItemStackTemplateSub.toBytes(out);
		}
		out.writeBoolean(frontPresent);
		if (frontPresent) {
			frontItemStackTemplateSub.toBytes(out);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		backPresent = in.readBoolean();
		if (backPresent) {
			backItemStackTemplateSub = new ItemStackTemplateSub();
			backItemStackTemplateSub.fromBytes(in);
		}
		leftPresent = in.readBoolean();
		if (leftPresent) {
			leftItemStackTemplateSub = new ItemStackTemplateSub();
			leftItemStackTemplateSub.fromBytes(in);
		}
		rightPresent = in.readBoolean();
		if (rightPresent) {
			rightItemStackTemplateSub = new ItemStackTemplateSub();
			rightItemStackTemplateSub.fromBytes(in);
		}
		frontPresent = in.readBoolean();
		if (frontPresent) {
			frontItemStackTemplateSub = new ItemStackTemplateSub();
			frontItemStackTemplateSub.fromBytes(in);
		}
	}

}
