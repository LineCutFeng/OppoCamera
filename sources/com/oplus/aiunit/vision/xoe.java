package com.oplus.aiunit.vision;

import android.content.pm.OplusPackageManager;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: PackageManagerWrapper.kt */
/* loaded from: classes6.dex */
public final class xoe {

    /* renamed from: a  reason: collision with root package name */
    public static final xoe f12210a = new xoe();

    public static Class a() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(OplusPackageManager.class);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            q8j.f("PackageManagerWrapper", "getOplusPackageManagerClass, e:", r1);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (Class) obj;
    }
}
