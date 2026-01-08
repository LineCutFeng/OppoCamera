package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ITapDatabase.kt */
/* loaded from: classes6.dex */
public final class b75 {

    /* renamed from: a  reason: collision with root package name */
    public final String f2236a;
    public final int b;
    public final Class<?>[] c;
    public final boolean d;
    public final os5 e;

    public b75(String str, int i, Class[] clsArr, os5 os5, int i2) {
        Intrinsics.checkParameterIsNotNull(str, "dbName");
        Intrinsics.checkParameterIsNotNull(clsArr, "dbTableClasses");
        Intrinsics.checkParameterIsNotNull(os5, "mDowngradeCallback");
        this.d = false;
        this.c = clsArr;
        this.f2236a = str;
        this.b = i;
        this.e = os5;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public b75(String str, int i, Class<?>[] clsArr, os5 os5) {
        this(str, i, clsArr, os5, 0);
        Intrinsics.checkParameterIsNotNull(str, "dbName");
        Intrinsics.checkParameterIsNotNull(clsArr, "dbTableClasses");
        Intrinsics.checkParameterIsNotNull(os5, "mDowngradeCallback");
    }
}
