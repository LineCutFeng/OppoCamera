package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.context.adapter;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.oplus.aiunit.vision.ppc;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.MeicamCaption;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.MeicamStickerWatermark;
import java.lang.reflect.Type;

/* loaded from: classes11.dex */
public class BaseWaterMarkAdapter<T> implements JsonSerializer<T>, JsonDeserializer<T> {
    private static final String JSON_NAME_TYPE = "class_type";

    @Override // com.google.gson.JsonDeserializer
    public T deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        Type type2;
        JsonElement jsonElement2;
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        if (!(asJsonObject == null || (jsonElement2 = asJsonObject.get(JSON_NAME_TYPE)) == null)) {
            String asString = jsonElement2.getAsString();
            if ("meicamCptionWatermark".equals(asString)) {
                type2 = ppc.class;
            } else if (MeicamStickerWatermark.JSON_TYPE_NAME.equals(asString)) {
                type2 = MeicamStickerWatermark.class;
            }
            return (T) jsonDeserializationContext.deserialize(jsonElement, type2);
        }
        type2 = MeicamCaption.class;
        return (T) jsonDeserializationContext.deserialize(jsonElement, type2);
    }

    @Override // com.google.gson.JsonSerializer
    public JsonElement serialize(T t, Type type, JsonSerializationContext jsonSerializationContext) {
        return jsonSerializationContext.serialize(t);
    }
}
