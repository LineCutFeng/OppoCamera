package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: SegmentResult.kt */
/* loaded from: classes10.dex */
public final class yqj {

    /* renamed from: a  reason: collision with root package name */
    public final int f12674a;
    public final int b;
    public final String c;

    public yqj(int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        this.f12674a = i;
        this.b = i2;
        this.c = str;
    }

    public final boolean a() {
        return StringsKt__StringsJVMKt.startsWith$default(this.c, "person", false, 2, null);
    }

    public final boolean equals(Object obj) {
        yqj yqj;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof yqj) && this.f12674a == (yqj = (yqj) obj).f12674a && this.b == yqj.b && Intrinsics.areEqual(this.c, yqj.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + l65.a(this.b, Integer.hashCode(this.f12674a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SegmentationLayer(maskArea=");
        sb.append(this.f12674a);
        sb.append(", maskFlag=");
        sb.append(this.b);
        sb.append(", tag=");
        return q15.a(sb, this.c, ')');
    }
}
