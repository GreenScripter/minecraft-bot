package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class AttributeModifiersComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:attribute_modifiers");

	// Composite AttributeModifiersComponent -> {
	//   PrefixedArray ? [Referenced ? (net/minecraft/world/item/component/ItemAttributeModifiers$Entry.STREAM_CODEC) [
	//     Composite ItemAttributeModifiersEntrySub -> {
	//       Referenced ? (net/minecraft/world/entity/ai/attributes/Attribute.STREAM_CODEC) [
	//         Basic ? VARINT
	//       ]
	//       Referenced ? (net/minecraft/world/entity/ai/attributes/AttributeModifier.STREAM_CODEC) [
	//         Composite ? -> {
	//           Basic ? UTF8
	//           Basic ? DOUBLE
	//           Referenced ? (net/minecraft/world/entity/ai/attributes/AttributeModifier$Operation.STREAM_CODEC) [
	//             Basic ? VARINT
	//           ]
	//         }
	//       ]
	//       Referenced ? (net/minecraft/world/entity/EquipmentSlotGroup.STREAM_CODEC) [
	//         Basic ? VARINT
	//       ]
	//       Referenced ? (net/minecraft/world/item/component/ItemAttributeModifiers$Display.STREAM_CODEC) [
	//         Referenced ? (net/minecraft/world/item/component/ItemAttributeModifiers$Display$Type.STREAM_CODEC) [
	//           Basic ? VARINT
	//         ]
	//       ]
	//     }
	//   ]]
	// }

	public ItemAttributeModifiersEntrySub[] modifiersItemAttributeModifiersEntrySub;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(modifiersItemAttributeModifiersEntrySub.length);
		for (int i = 0; i < modifiersItemAttributeModifiersEntrySub.length; i++) {
			modifiersItemAttributeModifiersEntrySub[i].toBytes(out);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		modifiersItemAttributeModifiersEntrySub = new ItemAttributeModifiersEntrySub[in.readVarInt()];
		for (int i = 0; i < modifiersItemAttributeModifiersEntrySub.length; i++) {
			modifiersItemAttributeModifiersEntrySub[i] = new ItemAttributeModifiersEntrySub();
			modifiersItemAttributeModifiersEntrySub[i].fromBytes(in);
		}
	}

}
