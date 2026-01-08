package com.oplus.tbluniformeditor.plugins.aibesttake.data;

import androidx.exifinterface.media.ExifInterface;
import com.google.gson.Gson;
import com.oplus.aiunit.vision.cj0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JsonHelper.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J)\u0010\f\u001a\u0004\u0018\u0001H\r\"\u0004\b\u0000\u0010\r2\u0006\u0010\u000e\u001a\u00020\u00042\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\r0\u0010¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0001R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R#\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aibesttake/data/JsonHelper;", "", "()V", "TAG", "", "gson", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "getGson", "()Lcom/google/gson/Gson;", "gson$delegate", "Lkotlin/Lazy;", "fromJson", ExifInterface.GPS_DIRECTION_TRUE, "jsonString", "clazz", "Ljava/lang/Class;", "(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;", "toJson", "bean", "libaibesttakeplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class JsonHelper {
    private static final String TAG = "JsonHelper";
    public static final JsonHelper INSTANCE = new JsonHelper();
    private static final Lazy gson$delegate = LazyKt.lazy(JsonHelper$gson$2.INSTANCE);

    private JsonHelper() {
    }

    private final Gson getGson() {
        return (Gson) gson$delegate.getValue();
    }

    public final <T> T fromJson(String str, Class<T> cls) {
        T t;
        Intrinsics.checkNotNullParameter(str, "jsonString");
        Intrinsics.checkNotNullParameter(cls, "clazz");
        try {
            Result.Companion companion = Result.Companion;
            t = (T) Result.m99constructorimpl(getGson().fromJson(str, (Class<Object>) cls));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            t = (T) Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(t);
        if (r3 != null) {
            cj0.f(TAG, " [fromJson] onFailure, " + r3, null);
        }
        if (Result.m105isFailureimpl(t)) {
            return null;
        }
        return t;
    }

    public final String toJson(Object obj) {
        Object obj2;
        Intrinsics.checkNotNullParameter(obj, "bean");
        try {
            Result.Companion companion = Result.Companion;
            obj2 = Result.m99constructorimpl(getGson().toJson(obj));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj2);
        if (r4 != null) {
            cj0.f(TAG, " [toJson] onFailure, " + r4, null);
        }
        if (Result.m105isFailureimpl(obj2)) {
            obj2 = null;
        }
        return (String) obj2;
    }
}
