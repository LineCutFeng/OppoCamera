package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.context.adapter;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.MeicamBackgroundStoryboard;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.MeicamCartoonStoryBoardEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.MeicamClipMultiFilterEffect;
import java.lang.reflect.Type;

/* loaded from: classes11.dex */
public class VideoClipEffectAdapter<T> implements JsonSerializer<T>, JsonDeserializer<T> {
    private static final String JSON_NAME_TYPE = "class_type";

    @Override // com.google.gson.JsonDeserializer
    public T deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonElement jsonElement2;
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        Type type2 = MeicamVideoClipEffect.class;
        if (!(asJsonObject == null || (jsonElement2 = asJsonObject.get(JSON_NAME_TYPE)) == null)) {
            String asString = jsonElement2.getAsString();
            if (MeicamCartoonStoryBoardEffect.JSON_TYPE_NAME.equals(asString)) {
                type2 = MeicamCartoonStoryBoardEffect.class;
            } else if (MeicamBackgroundStoryboard.JSON_TYPE_NAME.equals(asString)) {
                type2 = MeicamBackgroundStoryboard.class;
            } else if (!MeicamVideoClipEffect.JSON_TYPE_NAME.equals(asString)) {
                if (CustomClipEffect.JSON_TYPE_NAME.equals(asString)) {
                    type2 = CustomClipEffect.class;
                } else if (MeicamClipMultiEffect.JSON_TYPE_NAME.equals(asString)) {
                    type2 = MeicamClipMultiEffect.class;
                } else if (MeicamClipMultiFilterEffect.JSON_TYPE_NAME.equals(asString)) {
                    type2 = MeicamClipMultiFilterEffect.class;
                }
            }
        }
        return (T) jsonDeserializationContext.deserialize(jsonElement, type2);
    }

    @Override // com.google.gson.JsonSerializer
    public JsonElement serialize(T t, Type type, JsonSerializationContext jsonSerializationContext) {
        return jsonSerializationContext.serialize(t);
    }
}
