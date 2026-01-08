package com.oplus.gallery.photoeditor.editingvvm.aibesttake.gson;

import android.graphics.Rect;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/aibesttake/gson/JsonRectAdapter;", "Lcom/google/gson/JsonSerializer;", "Landroid/graphics/Rect;", "Lcom/google/gson/JsonDeserializer;", "<init>", "()V", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class JsonRectAdapter implements JsonSerializer<Rect>, JsonDeserializer<Rect> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.google.gson.JsonDeserializer
    public final Rect deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject jsonObject;
        int i;
        int i2;
        int i3;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonElement jsonElement4;
        JsonElement jsonElement5;
        Intrinsics.checkNotNullParameter(jsonDeserializationContext, "context");
        if (jsonElement != null) {
            jsonObject = jsonElement.getAsJsonObject();
        } else {
            jsonObject = null;
        }
        int i4 = 0;
        if (jsonObject == null || (jsonElement5 = jsonObject.get("left")) == null) {
            i = 0;
        } else {
            i = jsonElement5.getAsInt();
        }
        if (jsonObject == null || (jsonElement4 = jsonObject.get(GalleryOpenProvider.ALBUM_TAG_TOP)) == null) {
            i2 = 0;
        } else {
            i2 = jsonElement4.getAsInt();
        }
        if (jsonObject == null || (jsonElement3 = jsonObject.get("right")) == null) {
            i3 = 0;
        } else {
            i3 = jsonElement3.getAsInt();
        }
        if (!(jsonObject == null || (jsonElement2 = jsonObject.get(GalleryOpenProvider.ALBUM_TAG_BOTTOM)) == null)) {
            i4 = jsonElement2.getAsInt();
        }
        return new Rect(i, i2, i3, i4);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.reflect.Type, com.google.gson.JsonSerializationContext] */
    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(Rect rect, Type type, JsonSerializationContext jsonSerializationContext) {
        Rect rect2 = rect;
        Intrinsics.checkNotNullParameter(jsonSerializationContext, "context");
        JsonObject jsonObject = new JsonObject();
        if (rect2 != null) {
            jsonObject.addProperty("left", Integer.valueOf(rect2.left));
            jsonObject.addProperty(GalleryOpenProvider.ALBUM_TAG_TOP, Integer.valueOf(rect2.top));
            jsonObject.addProperty("right", Integer.valueOf(rect2.right));
            jsonObject.addProperty(GalleryOpenProvider.ALBUM_TAG_BOTTOM, Integer.valueOf(rect2.bottom));
        }
        return jsonObject;
    }
}
