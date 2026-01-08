package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SecurityShareResponse.kt */
/* loaded from: classes8.dex */
public final class jpj {

    /* renamed from: a  reason: collision with root package name */
    public final int f5992a;
    public final String b;
    public final String c;

    public jpj(int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        this.f5992a = i;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        jpj jpj;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof jpj) && this.f5992a == (jpj = (jpj) obj).f5992a && Intrinsics.areEqual(this.b, jpj.b) && Intrinsics.areEqual(this.c, jpj.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int b = nl.b(this.b, Integer.hashCode(this.f5992a) * 31, 31);
        String str = this.c;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return b + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SecurityShareResponse(status=");
        sb.append(this.f5992a);
        sb.append(", msg=");
        sb.append(this.b);
        sb.append(", filePath=");
        return q15.a(sb, this.c, ')');
    }
}
