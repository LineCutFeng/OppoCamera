package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewCoordinateConverter.kt */
/* loaded from: classes11.dex */
public final class tln {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal<int[]> f10410a;
    public static final ThreadLocal<int[]> b;

    static {
        ThreadLocal<int[]> withInitial = ThreadLocal.withInitial(new sln());
        Intrinsics.checkNotNullExpressionValue(withInitial, "withInitial(...)");
        f10410a = withInitial;
        ThreadLocal<int[]> withInitial2 = ThreadLocal.withInitial(new sln());
        Intrinsics.checkNotNullExpressionValue(withInitial2, "withInitial(...)");
        b = withInitial2;
    }
}
