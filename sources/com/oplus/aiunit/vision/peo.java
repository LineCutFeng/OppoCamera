package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class peo {

    /* renamed from: a  reason: collision with root package name */
    public final String f8476a;
    public final String b;
    public final String c;
    public final keo d;

    public peo(String str, String str2, String str3, keo keo) {
        cx7.a(str, "status", str2, NotificationCompat.CATEGORY_MESSAGE, str3, "traceId");
        this.f8476a = str;
        this.b = str2;
        this.c = str3;
        this.d = keo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof peo)) {
            return false;
        }
        peo peo = (peo) obj;
        if (Intrinsics.areEqual(this.f8476a, peo.f8476a) && Intrinsics.areEqual(this.b, peo.b) && Intrinsics.areEqual(this.c, peo.c) && Intrinsics.areEqual(this.d, peo.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int b = nl.b(this.c, nl.b(this.b, this.f8476a.hashCode() * 31, 31), 31);
        keo keo = this.d;
        if (keo == null) {
            i = 0;
        } else {
            i = keo.hashCode();
        }
        return b + i;
    }

    public final String toString() {
        return "EncryptResponseModel(status=" + this.f8476a + ", msg=" + this.b + ", traceId=" + this.c + ", data=" + this.d + ')';
    }
}
