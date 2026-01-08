package com.oplus.gallery.videoeditorpage.memories.engine.meicam;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.oplus.aiunit.vision.crc;
import com.oplus.aiunit.vision.dy1;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoClipEffectAdapter.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/memories/engine/meicam/VideoClipEffectAdapter;", "Lcom/google/gson/JsonSerializer;", "Lcom/oplus/aiunit/vision/dy1;", "Lcom/google/gson/JsonDeserializer;", "<init>", "()V", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class VideoClipEffectAdapter implements JsonSerializer<dy1>, JsonDeserializer<dy1> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.google.gson.JsonDeserializer
    public final dy1 deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonElement jsonElement2;
        Intrinsics.checkNotNullParameter(jsonElement, "json");
        Intrinsics.checkNotNullParameter(jsonDeserializationContext, "context");
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        if (!(asJsonObject == null || (jsonElement2 = asJsonObject.get("class_type")) == null)) {
            Intrinsics.areEqual(MeicamVideoClipEffect.JSON_TYPE_NAME, jsonElement2.getAsString());
        }
        return (dy1) jsonDeserializationContext.deserialize(jsonElement, crc.class);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.reflect.Type, com.google.gson.JsonSerializationContext] */
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(dy1 dy1, Type type, JsonSerializationContext jsonSerializationContext) {
        Intrinsics.checkNotNullParameter(jsonSerializationContext, "context");
        return jsonSerializationContext.serialize(dy1);
    }
}
