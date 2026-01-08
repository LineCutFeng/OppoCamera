package com.oplus.gallery.photoeditor.editingvvm.operating;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.reflect.TypeToken;
import com.oplus.aiunit.vision.c08;
import com.oplus.aiunit.vision.gv;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qjh;
import com.oplus.aiunit.vision.t6e;
import com.oplus.aiunit.vision.tqm;
import com.oplus.aiunit.vision.yde;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import java.lang.reflect.Type;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JsonOperatingAdapter.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/operating/JsonOperatingAdapter;", "Lcom/google/gson/JsonSerializer;", "Lcom/oplus/aiunit/vision/yde;", "Lcom/google/gson/JsonDeserializer;", "<init>", "()V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class JsonOperatingAdapter implements JsonSerializer<yde>, JsonDeserializer<yde> {

    /* renamed from: a  reason: collision with root package name */
    public static final Map<String, TypeToken<? extends yde>> f14921a;

    static {
        AvEffect.j0.f14111a.getClass();
        Pair pair = TuplesKt.to(AvEffect.j0.b, new TypeToken<tqm>() { // from class: com.oplus.gallery.photoeditor.editingvvm.operating.JsonOperatingAdapter$Companion$classTypeMap$1
        });
        AvEffect.c.f14096a.getClass();
        Pair pair2 = TuplesKt.to(AvEffect.c.b, new TypeToken<gv>() { // from class: com.oplus.gallery.photoeditor.editingvvm.operating.JsonOperatingAdapter$Companion$classTypeMap$2
        });
        AvEffect.t.f14121a.getClass();
        Pair pair3 = TuplesKt.to(AvEffect.t.b, new TypeToken<c08>() { // from class: com.oplus.gallery.photoeditor.editingvvm.operating.JsonOperatingAdapter$Companion$classTypeMap$3
        });
        AvEffect.c0.f14097a.getClass();
        Pair pair4 = TuplesKt.to(AvEffect.c0.b, new TypeToken<qjh>() { // from class: com.oplus.gallery.photoeditor.editingvvm.operating.JsonOperatingAdapter$Companion$classTypeMap$4
        });
        AvEffect.a0.f14093a.getClass();
        f14921a = MapsKt.mapOf(pair, pair2, pair3, pair4, TuplesKt.to(AvEffect.a0.b, new TypeToken<t6e>() { // from class: com.oplus.gallery.photoeditor.editingvvm.operating.JsonOperatingAdapter$Companion$classTypeMap$5
        }));
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.google.gson.JsonDeserializer
    public final yde deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        Object obj;
        String str;
        Type type2;
        JsonElement jsonElement2;
        Intrinsics.checkNotNullParameter(jsonElement, "json");
        Intrinsics.checkNotNullParameter(jsonDeserializationContext, "context");
        yde yde = null;
        try {
            Result.Companion companion = Result.Companion;
            Map<String, TypeToken<? extends yde>> map = f14921a;
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            if (asJsonObject == null || (jsonElement2 = asJsonObject.get("effectName")) == null) {
                str = null;
            } else {
                str = jsonElement2.getAsString();
            }
            TypeToken<? extends yde> typeToken = map.get(str);
            if (typeToken != null) {
                type2 = typeToken.getType();
            } else {
                type2 = null;
            }
            Object deserialize = jsonDeserializationContext.deserialize(jsonElement, type2);
            Intrinsics.checkNotNull(deserialize, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.operating.OperatingRecord");
            obj = Result.m99constructorimpl((yde) deserialize);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r5 = Result.m102exceptionOrNullimpl(obj);
        if (r5 != null) {
            kg8.b.k(null, "JsonOperatingAdapter", 3, "deserialize: ", r5);
        }
        if (!Result.m105isFailureimpl(obj)) {
            yde = obj;
        }
        return yde;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.reflect.Type, com.google.gson.JsonSerializationContext] */
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(yde yde, Type type, JsonSerializationContext jsonSerializationContext) {
        Intrinsics.checkNotNullParameter(jsonSerializationContext, "context");
        JsonElement serialize = jsonSerializationContext.serialize(yde);
        Intrinsics.checkNotNullExpressionValue(serialize, "serialize(...)");
        return serialize;
    }
}
