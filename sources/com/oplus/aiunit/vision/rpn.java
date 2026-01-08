package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkInfo.kt */
/* loaded from: classes9.dex */
public final class rpn {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f9571a;
    public final String b;
    public final int c;
    public final boolean d;

    public rpn() {
        this(0, false, (String) null, 15);
    }

    public final boolean equals(Object obj) {
        rpn rpn;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof rpn) && this.f9571a == (rpn = (rpn) obj).f9571a && Intrinsics.areEqual(this.b, rpn.b) && this.c == rpn.c && this.d == rpn.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + l65.a(this.c, nl.b(this.b, Boolean.hashCode(this.f9571a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatermarkDevice(isHasselDevice=");
        sb.append(this.f9571a);
        sb.append(", deviceName=");
        sb.append(this.b);
        sb.append(", subWatermarkType=");
        sb.append(this.c);
        sb.append(", isLumoDevice=");
        return lg2.c(sb, this.d, ')');
    }

    public rpn(int i, boolean z, String str, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "deviceName");
        this.f9571a = z;
        this.b = str;
        this.c = i;
        this.d = z2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ rpn(int r3, boolean r4, java.lang.String r5, int r6) {
        /*
            r2 = this;
            r0 = r6 & 1
            r1 = 0
            if (r0 == 0) goto L_0x0006
            r4 = r1
        L_0x0006:
            r0 = r6 & 2
            if (r0 == 0) goto L_0x0011
            java.lang.String r5 = android.os.Build.MODEL
            java.lang.String r0 = "MODEL"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
        L_0x0011:
            r6 = r6 & 4
            if (r6 == 0) goto L_0x001b
            com.oplus.gallery.framework.abilities.watermark.file.SubWatermarkType r3 = com.oplus.gallery.framework.abilities.watermark.file.SubWatermarkType.SUB_WATERMARK_DEFAULT
            int r3 = r3.getValue()
        L_0x001b:
            r2.<init>(r3, r4, r5, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.rpn.<init>(int, boolean, java.lang.String, int):void");
    }
}
