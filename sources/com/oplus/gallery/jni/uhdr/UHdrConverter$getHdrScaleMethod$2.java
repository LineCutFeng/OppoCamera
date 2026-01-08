package com.oplus.gallery.jni.uhdr;

import android.util.Log;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: UHdrConverter.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/lang/reflect/Method;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class UHdrConverter$getHdrScaleMethod$2 extends Lambda implements Function0<Method> {
    public static final UHdrConverter$getHdrScaleMethod$2 INSTANCE = new UHdrConverter$getHdrScaleMethod$2();

    public UHdrConverter$getHdrScaleMethod$2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Method invoke() {
        Object obj;
        UHdrConverter uHdrConverter = UHdrConverter.INSTANCE;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(uHdrConverter.getClass().getMethod("getHdrScale", new Class[0]));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            Log.e("UHdrConverter", "Failed to get method: getHdrScale", r0);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (Method) obj;
    }
}
