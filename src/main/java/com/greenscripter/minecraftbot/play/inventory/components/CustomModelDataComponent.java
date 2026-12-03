package com.greenscripter.minecraftbot.play.inventory.components;

import java.io.IOException;

import com.greenscripter.minecraftbot.gameinfo.ComponentData;
import com.greenscripter.minecraftbot.play.inventory.Component;
import com.greenscripter.minecraftbot.utils.data.MCInputStream;
import com.greenscripter.minecraftbot.utils.data.MCOutputStream;

public class CustomModelDataComponent extends Component {

	public static final int componentId = ComponentData.get("minecraft:custom_model_data");

	// Composite CustomModelDataComponent -> {
	//   PrefixedArray ? [Basic ? FLOAT]
	//   PrefixedArray ? [Basic ? BOOL]
	//   PrefixedArray ? [Basic ? UTF8]
	//   PrefixedArray ? [Basic ? INT]
	// }

	public float[] floatsFloatValue;

	public boolean[] flagsBoolValue;

	public String[] stringsUtf8Value;

	public int[] colorsIntValue;

	public int id() {
		return componentId;
	}

	public void toBytes(MCOutputStream out) throws IOException {
		out.writeVarInt(floatsFloatValue.length);
		for (int i = 0; i < floatsFloatValue.length; i++) {
			out.writeFloat(floatsFloatValue[i]);
		}
		out.writeVarInt(flagsBoolValue.length);
		for (int i = 0; i < flagsBoolValue.length; i++) {
			out.writeBoolean(flagsBoolValue[i]);
		}
		out.writeVarInt(stringsUtf8Value.length);
		for (int i = 0; i < stringsUtf8Value.length; i++) {
			out.writeString(stringsUtf8Value[i]);
		}
		out.writeVarInt(colorsIntValue.length);
		for (int i = 0; i < colorsIntValue.length; i++) {
			out.writeInt(colorsIntValue[i]);
		}
	}

	public void fromBytes(MCInputStream in) throws IOException {
		floatsFloatValue = new float[in.readVarInt()];
		for (int i = 0; i < floatsFloatValue.length; i++) {
			floatsFloatValue[i] = in.readFloat();
		}
		flagsBoolValue = new boolean[in.readVarInt()];
		for (int i = 0; i < flagsBoolValue.length; i++) {
			flagsBoolValue[i] = in.readBoolean();
		}
		stringsUtf8Value = new String[in.readVarInt()];
		for (int i = 0; i < stringsUtf8Value.length; i++) {
			stringsUtf8Value[i] = in.readString();
		}
		colorsIntValue = new int[in.readVarInt()];
		for (int i = 0; i < colorsIntValue.length; i++) {
			colorsIntValue[i] = in.readInt();
		}
	}

}
