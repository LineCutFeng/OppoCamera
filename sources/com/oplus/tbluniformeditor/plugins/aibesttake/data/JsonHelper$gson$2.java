package com.oplus.tbluniformeditor.plugins.aibesttake.data;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: JsonHelper.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class JsonHelper$gson$2 extends Lambda implements Function0<Gson> {
    public static final JsonHelper$gson$2 INSTANCE = new JsonHelper$gson$2();

    public JsonHelper$gson$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Gson invoke() {
        return new GsonBuilder().registerTypeAdapter(Bitmap.class, new JsonBitmapAdapter()).registerTypeAdapter(Rect.class, new JsonRectAdapter()).serializeNulls().create();
    }
}
