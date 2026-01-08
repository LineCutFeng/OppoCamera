package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.context.adapter;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.MeicamAnimatedSticker;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.MeicamStickerEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.timeline.MeicamTimelineEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.track.MeicamTrackEffect;
import java.lang.reflect.Type;

/* loaded from: classes11.dex */
public class TimelineEffectAdapter<T> implements JsonSerializer<T>, JsonDeserializer<T> {
    private static final String JSON_NAME_TYPE = "class_type";

    @Override // com.google.gson.JsonDeserializer
    public T deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        Type type2;
        JsonElement jsonElement2;
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        if (!(asJsonObject == null || (jsonElement2 = asJsonObject.get(JSON_NAME_TYPE)) == null)) {
            String asString = jsonElement2.getAsString();
            if (MeicamStickerEffect.JSON_TYPE_NAME.equals(asString)) {
                type2 = MeicamStickerEffect.class;
            } else if (OpMergeEffect.JSON_TYPE_NAME.equals(asString)) {
                type2 = OpMergeEffect.class;
            } else if (MeicamAnimatedSticker.JSON_TYPE_NAME.equals(asString)) {
                type2 = MeicamAnimatedSticker.class;
            } else if (MeicamTrackEffect.JSON_TYPE_NAME.equals(asString)) {
                type2 = MeicamTrackEffect.class;
            }
            return (T) jsonDeserializationContext.deserialize(jsonElement, type2);
        }
        type2 = MeicamTimelineEffect.class;
        return (T) jsonDeserializationContext.deserialize(jsonElement, type2);
    }

    @Override // com.google.gson.JsonSerializer
    public JsonElement serialize(T t, Type type, JsonSerializationContext jsonSerializationContext) {
        return jsonSerializationContext.serialize(t);
    }
}
