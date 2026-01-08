package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pel;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UTF8StringExt.kt */
/* loaded from: classes9.dex */
public final class d3n {
    public static final String a(pel.j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        try {
            Result.Companion companion = Result.Companion;
            return jVar.c();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.l("UTF8StringExt", 3, "getString error message is : " + c.getMessage(), null);
            }
            return null;
        }
    }
}
