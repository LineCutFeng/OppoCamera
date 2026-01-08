package com.oplus.gallery.foundation.tracing.serialization;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.foundation.tracing.track.LinkTrack;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.foundation.tracing.track.StatisticTrack;
import com.oplus.gallery.foundation.tracing.track.Track;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JsonTrackAdapter.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/foundation/tracing/serialization/JsonTrackAdapter;", "Lcom/google/gson/JsonSerializer;", "Lcom/oplus/gallery/foundation/tracing/track/Track;", "Lcom/google/gson/JsonDeserializer;", "<init>", "()V", "libtracing_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class JsonTrackAdapter implements JsonSerializer<Track>, JsonDeserializer<Track> {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<String, TypeToken<? extends Track>> f13987a = MapsKt.mapOf(TuplesKt.to(SingleTrack.class.getName(), new TypeToken<SingleTrack>() { // from class: com.oplus.gallery.foundation.tracing.serialization.JsonTrackAdapter$Companion$classTypeMap$1
    }), TuplesKt.to(LinkTrack.class.getName(), new TypeToken<LinkTrack>() { // from class: com.oplus.gallery.foundation.tracing.serialization.JsonTrackAdapter$Companion$classTypeMap$2
    }), TuplesKt.to(StatisticTrack.class.getName(), new TypeToken<StatisticTrack>() { // from class: com.oplus.gallery.foundation.tracing.serialization.JsonTrackAdapter$Companion$classTypeMap$3
    }));

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.google.gson.JsonDeserializer
    public final Track deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        Object obj;
        String str;
        Type type2;
        Track track;
        JsonElement jsonElement2;
        Intrinsics.checkNotNullParameter(jsonElement, "json");
        Intrinsics.checkNotNullParameter(jsonDeserializationContext, "context");
        Track track2 = null;
        try {
            Result.Companion companion = Result.Companion;
            Map<String, TypeToken<? extends Track>> map = f13987a;
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            if (asJsonObject == null || (jsonElement2 = asJsonObject.get("className")) == null) {
                str = null;
            } else {
                str = jsonElement2.getAsString();
            }
            TypeToken<? extends Track> typeToken = map.get(str);
            if (typeToken != null) {
                type2 = typeToken.getType();
            } else {
                type2 = null;
            }
            Object deserialize = jsonDeserializationContext.deserialize(jsonElement, type2);
            if (deserialize instanceof Track) {
                track = (Track) deserialize;
            } else {
                track = null;
            }
            obj = Result.m99constructorimpl(track);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj);
        if (r4 != null) {
            kg8.o("JsonTrackAdapter", "deserialize: ", r4);
        }
        if (!Result.m105isFailureimpl(obj)) {
            track2 = obj;
        }
        return track2;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.reflect.Type, com.google.gson.JsonSerializationContext] */
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(Track track, Type type, JsonSerializationContext jsonSerializationContext) {
        Intrinsics.checkNotNullParameter(jsonSerializationContext, "context");
        JsonElement serialize = jsonSerializationContext.serialize(track);
        Intrinsics.checkNotNullExpressionValue(serialize, "serialize(...)");
        return serialize;
    }
}
