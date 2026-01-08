package com.oplus.tbluniformeditor.plugins.aibesttake.data;

import android.graphics.Rect;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JsonRectAdapter.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J$\u0010\f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000fH\u0016¨\u0006\u0010"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aibesttake/data/JsonRectAdapter;", "Lcom/google/gson/JsonSerializer;", "Landroid/graphics/Rect;", "Lcom/google/gson/JsonDeserializer;", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "serialize", MapBundleKey.MapObjKey.OBJ_SRC, "typeOfSrc", "Lcom/google/gson/JsonSerializationContext;", "libaibesttakeplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class JsonRectAdapter implements JsonSerializer<Rect>, JsonDeserializer<Rect> {
    @Override // com.google.gson.JsonDeserializer
    public Rect deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonElement jsonElement4;
        JsonElement jsonElement5;
        Intrinsics.checkNotNullParameter(jsonDeserializationContext, "context");
        JsonObject asJsonObject = jsonElement != null ? jsonElement.getAsJsonObject() : null;
        int i = 0;
        int asInt = (asJsonObject == null || (jsonElement5 = asJsonObject.get("left")) == null) ? 0 : jsonElement5.getAsInt();
        int asInt2 = (asJsonObject == null || (jsonElement4 = asJsonObject.get(GalleryOpenProvider.ALBUM_TAG_TOP)) == null) ? 0 : jsonElement4.getAsInt();
        int asInt3 = (asJsonObject == null || (jsonElement3 = asJsonObject.get("right")) == null) ? 0 : jsonElement3.getAsInt();
        if (!(asJsonObject == null || (jsonElement2 = asJsonObject.get(GalleryOpenProvider.ALBUM_TAG_BOTTOM)) == null)) {
            i = jsonElement2.getAsInt();
        }
        return new Rect(asInt, asInt2, asInt3, i);
    }

    public JsonElement serialize(Rect rect, Type type, JsonSerializationContext jsonSerializationContext) {
        Intrinsics.checkNotNullParameter(jsonSerializationContext, "context");
        JsonObject jsonObject = new JsonObject();
        if (rect != null) {
            jsonObject.addProperty("left", Integer.valueOf(rect.left));
            jsonObject.addProperty(GalleryOpenProvider.ALBUM_TAG_TOP, Integer.valueOf(rect.top));
            jsonObject.addProperty("right", Integer.valueOf(rect.right));
            jsonObject.addProperty(GalleryOpenProvider.ALBUM_TAG_BOTTOM, Integer.valueOf(rect.bottom));
        }
        return jsonObject;
    }
}
