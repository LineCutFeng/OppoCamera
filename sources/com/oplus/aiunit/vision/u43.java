package com.oplus.aiunit.vision;

/* compiled from: CaptionTextRequest.kt */
/* loaded from: classes7.dex */
public final class u43 extends n13 {
    public String e;
    public String f;
    public int g;
    public float h;

    @Override // com.oplus.aiunit.vision.n13
    public final int a() {
        return 2;
    }

    @Override // com.oplus.aiunit.vision.dv1
    public final String toString() {
        String str = this.c;
        String str2 = this.f3427a;
        String str3 = this.d;
        int i = this.b;
        String i2 = st0.i(i);
        String str4 = this.e;
        String str5 = this.f;
        int i3 = this.g;
        float f = this.h;
        StringBuilder a2 = xdo.a("CaptionTextRequest{requestQuery='", str, "', rawQuery='", str2, "', completedQuery='");
        q2o.a(a2, str3, "', entityType=", i, "(");
        ydo.a(a2, i2, ", termPhrase=", str4, ", querySql=");
        q2o.a(a2, str5, ", termPosition=", i3, ", labelWeight=");
        return j61.a(a2, f, "}");
    }
}
