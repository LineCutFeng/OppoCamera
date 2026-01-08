package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SuperTextProperties.kt */
/* loaded from: classes9.dex */
public final class bjl {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f2398a;
    public final int b;
    public final int c;
    public final int d;

    public bjl(byte[] bArr, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bArr, TriggerEvent.NOTIFICATION_TAG);
        this.f2398a = bArr;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bjl)) {
            return false;
        }
        bjl bjl = (bjl) obj;
        if (Intrinsics.areEqual(this.f2398a, bjl.f2398a) && this.b == bjl.b && this.c == bjl.c && this.d == bjl.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + l65.a(this.c, l65.a(this.b, Arrays.hashCode(this.f2398a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataBlockInfo(tag=");
        tb.b(this.f2398a, sb, ", offset=");
        sb.append(this.b);
        sb.append(", length=");
        sb.append(this.c);
        sb.append(", version=");
        return kj1.a(sb, this.d, ')');
    }
}
