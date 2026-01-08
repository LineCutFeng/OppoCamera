package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GooglePassScanInfo.kt */
/* loaded from: classes9.dex */
public final class c89 {

    /* renamed from: a  reason: collision with root package name */
    public final PendingIntent f2681a;
    public final boolean b;

    public c89() {
        this((PendingIntent) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c89)) {
            return false;
        }
        c89 c89 = (c89) obj;
        if (Intrinsics.areEqual(this.f2681a, c89.f2681a) && this.b == c89.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        PendingIntent pendingIntent = this.f2681a;
        if (pendingIntent == null) {
            i = 0;
        } else {
            i = pendingIntent.hashCode();
        }
        return Boolean.hashCode(this.b) + (i * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GooglePassScanInfo(pendingIntent=");
        sb.append(this.f2681a);
        sb.append(", isException=");
        return lg2.c(sb, this.b, ')');
    }

    public /* synthetic */ c89(PendingIntent pendingIntent, int i) {
        this((i & 1) != 0 ? null : pendingIntent, false);
    }

    public c89(PendingIntent pendingIntent, boolean z) {
        this.f2681a = pendingIntent;
        this.b = z;
    }
}
