package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class ItemAttributeModifiersEntrySub {

	// Composite ItemAttributeModifiersEntrySub -> {
	//   Referenced ? (net/minecraft/world/entity/ai/attributes/Attribute.STREAM_CODEC) [
	//     Basic ? VARINT
	//   ]
	//   Referenced ? (net/minecraft/world/entity/ai/attributes/AttributeModifier.STREAM_CODEC) [
	//     Composite ? -> {
	//       Basic ? UTF8
	//       Basic ? DOUBLE
	//       Referenced ? (net/minecraft/world/entity/ai/attributes/AttributeModifier$Operation.STREAM_CODEC) [
	//         Basic ? VARINT
	//       ]
	//     }
	//   ]
	//   Referenced ? (net/minecraft/world/entity/EquipmentSlotGroup.STREAM_CODEC) [
	//     Basic ? VARINT
	//   ]
	//   Referenced ? (net/minecraft/world/item/component/ItemAttributeModifiers$Display.STREAM_CODEC) [
	//     Referenced ? (net/minecraft/world/item/component/ItemAttributeModifiers$Display$Type.STREAM_CODEC) [
	//       Basic ? VARINT
	//     ]
	//   ]
	// }

	public int attribute;
	public String modifierId;
	public double modifierAmount;
	public int modifierOperation;
	public int slot;
	public int display;

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(attribute);
		out.writeString(modifierId);
		out.writeDouble(modifierAmount);
		out.writeVarInt(modifierOperation);
		out.writeVarInt(slot);
		out.writeVarInt(display);
	}

	public void fromBytes(MCInputStream in) throws IOException {
		attribute = in.readVarInt();
		modifierId = in.readString();
		modifierAmount = in.readDouble();
		modifierOperation = in.readVarInt();
		slot = in.readVarInt();
		display = in.readVarInt();
	}

}
