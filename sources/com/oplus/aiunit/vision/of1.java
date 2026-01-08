package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AutoCorrectionTrackHelper.kt */
/* loaded from: classes10.dex */
public final class of1 {

    /* renamed from: a  reason: collision with root package name */
    public static long f8019a;
    public static long b;
    public static int c;
    public static int d;
    public static int e;

    public static void a(boolean z, String str) {
        Intrinsics.checkParameterIsNotNull(str, "errorMessage");
        if (!z) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(str.toString());
            i0c i0c = tmm.f10424a;
            String localizedMessage = illegalArgumentException.getLocalizedMessage();
            Intrinsics.checkExpressionValueIsNotNull(localizedMessage, "e.localizedMessage");
            i0c.d(i0c, "Preconditions", localizedMessage, illegalArgumentException, 8);
        }
    }
}
