package com.oplus.aisubsystem.sdk.common.utils;

import androidx.exifinterface.media.ExifInterface;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0011\u0010\u0002\u001a\u00020\u0003\"\u0006\b\u0000\u0010\u0004\u0018\u0001H\b\u001a\u001e\u0010\u0005\u001a\u0004\u0018\u0001H\u0004\"\u0006\b\u0000\u0010\u0004\u0018\u0001*\u0004\u0018\u00010\u0001H\b¢\u0006\u0002\u0010\u0006\u001a!\u0010\u0005\u001a\u0004\u0018\u0001H\u0004\"\u0004\b\u0000\u0010\u0004*\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\b\u001a\u000e\u0010\t\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\n\u001a\u0016\u0010\t\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f\"\u000e\u0010\u0000\u001a\u00020\u0001XT¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"GSON_TAG", "", "genericType", "Ljava/lang/reflect/Type;", ExifInterface.GPS_DIRECTION_TRUE, "fromJson", "(Ljava/lang/String;)Ljava/lang/Object;", "type", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "toJson", "", "prettyPrinting", "", "aiunit.sdk.aisubsystem_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class GsonUtilsKt {
    public static final String GSON_TAG = "GsonUtils";

    public static final /* synthetic */ <T> T fromJson(String str) {
        T t;
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            Gson gson = new Gson();
            Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
            t = (T) Result.m99constructorimpl(gson.fromJson(str, (Class<Object>) Object.class));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            t = (T) Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(t);
        if (r0 != null) {
            SDKLog.e(GSON_TAG, "fromJson exception: " + r0);
        }
        if (Result.m105isFailureimpl(t)) {
            return null;
        }
        return t;
    }

    public static final /* synthetic */ <T> Type genericType() {
        Intrinsics.needClassReification();
        Type type = new TypeToken<T>() { // from class: com.oplus.aisubsystem.sdk.common.utils.GsonUtilsKt$genericType$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }

    public static final String toJson(Object obj) {
        Object obj2;
        String str = null;
        if (obj == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj2 = Result.m99constructorimpl(new Gson().toJson(obj));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj2);
        if (r1 != null) {
            SDKLog.e(GSON_TAG, "toJson exception: " + r1);
        }
        if (!Result.m105isFailureimpl(obj2)) {
            str = obj2;
        }
        return str;
    }

    public static final <T> T fromJson(String str, Type type) {
        T t;
        Intrinsics.checkNotNullParameter(type, "type");
        if (str == null || str.length() == 0) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            t = (T) Result.m99constructorimpl(new Gson().fromJson(str, type));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            t = (T) Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(t);
        if (r4 != null) {
            SDKLog.e(GSON_TAG, "fromJson exception: " + r4);
        }
        if (Result.m105isFailureimpl(t)) {
            return null;
        }
        return t;
    }

    public static final String toJson(Object obj, boolean z) {
        Object obj2;
        String str = null;
        if (obj == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj2 = Result.m99constructorimpl((z ? new GsonBuilder().setPrettyPrinting().create() : new Gson()).toJson(obj));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r4 = Result.m102exceptionOrNullimpl(obj2);
        if (r4 != null) {
            SDKLog.e(GSON_TAG, "toJson exception: " + r4);
        }
        if (!Result.m105isFailureimpl(obj2)) {
            str = obj2;
        }
        return str;
    }
}
