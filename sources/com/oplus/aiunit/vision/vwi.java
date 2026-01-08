package com.oplus.aiunit.vision;

import android.content.pm.ResolveInfo;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ResolveInfoWrapper.kt */
/* loaded from: classes6.dex */
public final class vwi {
    @JvmStatic
    public static final Object a(ResolveInfo resolveInfo) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(resolveInfo, "resolveInfo");
        try {
            Result.Companion companion = Result.Companion;
            Lazy lazy = gbn.f4514a;
            if (gbn.f(30, 4)) {
                obj2 = Integer.valueOf(new com.oplus.wrapper.content.pm.ResolveInfo(resolveInfo).getTargetUserId());
            } else {
                obj2 = resolveInfo.getClass().getField("targetUserId").get(resolveInfo);
            }
            obj = Result.m99constructorimpl(obj2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            q8j.f("ResolveInfoWrapper", "getTargetUserId, e:", r0);
        }
        if (Result.m105isFailureimpl(obj)) {
            return null;
        }
        return obj;
    }
}
