package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: DiskLruCacheLoader.kt */
/* loaded from: classes9.dex */
public final class hl5 {
    public static fl5 a(il5 il5) {
        Object obj;
        tt7 tt7 = new tt7(il5.c);
        fl5 fl5 = null;
        try {
            Result.Companion companion = Result.Companion;
            fl5 = fl5.X(tt7, il5.d, il5.e, il5.f, true);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 != null) {
            kg8.G(3, "DiskLruCacheLoader", "getDiskLruCacheFile ex=" + r7.getMessage());
        }
        return fl5;
    }
}
