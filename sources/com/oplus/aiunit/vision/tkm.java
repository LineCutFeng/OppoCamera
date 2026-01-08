package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditingLogExt.kt */
/* loaded from: classes9.dex */
public final class tkm {

    /* renamed from: a  reason: collision with root package name */
    public final int f10397a;
    public final String b;
    public final String c;
    public final long d;
    public long e;

    public tkm(int i, String str, String str2) {
        long currentTimeMillis = System.currentTimeMillis();
        long currentTimeMillis2 = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(str2, NotificationCompat.CATEGORY_MESSAGE);
        this.f10397a = i;
        this.b = str;
        this.c = str2;
        this.d = currentTimeMillis;
        this.e = currentTimeMillis2;
    }

    public final boolean equals(Object obj) {
        tkm tkm;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof tkm) && this.f10397a == (tkm = (tkm) obj).f10397a && Intrinsics.areEqual(this.b, tkm.b) && Intrinsics.areEqual(this.c, tkm.c) && this.d == tkm.d && this.e == tkm.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + u8b.a(this.d, nl.b(this.c, nl.b(this.b, Integer.hashCode(this.f10397a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TraceEntry(requestCode=");
        sb.append(this.f10397a);
        sb.append(", tag=");
        sb.append(this.b);
        sb.append(", msg=");
        sb.append(this.c);
        sb.append(", startTime=");
        sb.append(this.d);
        sb.append(", endTime=");
        return mu7.a(sb, this.e, ')');
    }
}
