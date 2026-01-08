package com.oplus.aiunit.vision;

import kotlin.jvm.JvmField;

/* compiled from: BaseRetrievalRequest.kt */
/* loaded from: classes7.dex */
public abstract class dv1 {
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public String f3427a;
    @JvmField
    public int b;
    @JvmField
    public String c = "";
    @JvmField
    public String d = "";

    public String toString() {
        String str = this.c;
        String str2 = this.f3427a;
        String str3 = this.d;
        int i = this.b;
        String i2 = st0.i(i);
        StringBuilder a2 = xdo.a("BaseRetrievalRequest{requestQuery='", str, "', rawQuery='", str2, "', completedQuery='");
        q2o.a(a2, str3, "', entityType=", i, "(");
        return vdo.a(a2, i2, ")}");
    }
}
