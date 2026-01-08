package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.context.adapter;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.timeline.MeicamTimelineEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.track.MeicamTrackEffect;
import java.lang.reflect.Type;

/* loaded from: classes11.dex */
public class BaseVideoFxAdapter<T> implements JsonSerializer<T>, JsonDeserializer<T> {
    private static final String JSON_NAME_TYPE = "class_type";
    private static final String TAG = "BaseVideoFxAdapter";

    @Override // com.google.gson.JsonDeserializer
    public T deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        Type type2;
        JsonElement jsonElement2;
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        if (!(asJsonObject == null || (jsonElement2 = asJsonObject.get(JSON_NAME_TYPE)) == null)) {
            String asString = jsonElement2.getAsString();
            if (MeicamTrackEffect.JSON_TYPE_NAME.equals(asString)) {
                type2 = MeicamTrackEffect.class;
            } else if (CustomEffect.JSON_TYPE_NAME.equals(asString)) {
                type2 = CustomEffect.class;
            } else {
                kg8.n(TAG, "no targetClass");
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
