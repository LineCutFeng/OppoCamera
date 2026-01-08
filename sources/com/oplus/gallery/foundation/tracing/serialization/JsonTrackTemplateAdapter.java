package com.oplus.gallery.foundation.tracing.serialization;

import android.util.ArrayMap;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.znm;
import com.oplus.gallery.foundation.tracing.template.SingleTrackTemplate;
import com.oplus.gallery.foundation.tracing.template.StatisticTrackTemplate;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JsonTrackTemplateAdapter.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u00012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/foundation/tracing/serialization/JsonTrackTemplateAdapter;", "Lcom/google/gson/JsonSerializer;", "Lcom/oplus/aiunit/vision/znm;", "Lcom/google/gson/JsonDeserializer;", "libtracing_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class JsonTrackTemplateAdapter implements JsonSerializer<znm<?>>, JsonDeserializer<znm<?>> {
    public static final Map<String, TypeToken<? extends znm<?>>> b = MapsKt.mapOf(TuplesKt.to(SingleTrackTemplate.class.getName(), new TypeToken<SingleTrackTemplate>() { // from class: com.oplus.gallery.foundation.tracing.serialization.JsonTrackTemplateAdapter$Companion$STABLE_CLASS_TYPE_MAP$1
    }), TuplesKt.to(StatisticTrackTemplate.class.getName(), new TypeToken<StatisticTrackTemplate>() { // from class: com.oplus.gallery.foundation.tracing.serialization.JsonTrackTemplateAdapter$Companion$STABLE_CLASS_TYPE_MAP$2
    }));

    /* renamed from: a  reason: collision with root package name */
    public final ArrayMap<String, TypeToken<? extends znm<?>>> f13988a;

    public JsonTrackTemplateAdapter(Map<String, ? extends TypeToken<? extends znm<?>>> map) {
        Intrinsics.checkNotNullParameter(map, "classTypeMap");
        ArrayMap<String, TypeToken<? extends znm<?>>> arrayMap = new ArrayMap<>();
        arrayMap.putAll(b);
        arrayMap.putAll(map);
        this.f13988a = arrayMap;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.google.gson.JsonDeserializer
    public final znm<?> deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        Object obj;
        String str;
        Type type2;
        znm znm;
        JsonElement jsonElement2;
        Intrinsics.checkNotNullParameter(jsonElement, "json");
        Intrinsics.checkNotNullParameter(jsonDeserializationContext, "context");
        znm<?> znm2 = null;
        try {
            Result.Companion companion = Result.Companion;
            ArrayMap<String, TypeToken<? extends znm<?>>> arrayMap = this.f13988a;
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            if (asJsonObject == null || (jsonElement2 = asJsonObject.get("className")) == null) {
                str = null;
            } else {
                str = jsonElement2.getAsString();
            }
            TypeToken<? extends znm<?>> typeToken = arrayMap.get(str);
            if (typeToken != null) {
                type2 = typeToken.getType();
            } else {
                type2 = null;
            }
            Object deserialize = jsonDeserializationContext.deserialize(jsonElement, type2);
            if (deserialize instanceof znm) {
                znm = (znm) deserialize;
            } else {
                znm = null;
            }
            obj = Result.m99constructorimpl(znm);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.o("JsonTemplateAdapter", "deserialize: ", r3);
        }
        if (!Result.m105isFailureimpl(obj)) {
            znm2 = obj;
        }
        return znm2;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.reflect.Type, com.google.gson.JsonSerializationContext] */
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(znm<?> znm, Type type, JsonSerializationContext jsonSerializationContext) {
        Intrinsics.checkNotNullParameter(jsonSerializationContext, "context");
        JsonElement serialize = jsonSerializationContext.serialize(znm);
        Intrinsics.checkNotNullExpressionValue(serialize, "serialize(...)");
        return serialize;
    }
}
