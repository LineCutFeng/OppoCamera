package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ICaptionAbility.kt */
/* loaded from: classes7.dex */
public final class r3j<T> {

    /* renamed from: a  reason: collision with root package name */
    public final int f9264a;
    public final String b;
    public final T c;

    public r3j(int i, String str, T t) {
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        this.f9264a = i;
        this.b = str;
        this.c = t;
    }

    public final boolean equals(Object obj) {
        r3j r3j;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof r3j) && this.f9264a == (r3j = (r3j) obj).f9264a && Intrinsics.areEqual(this.b, r3j.b) && Intrinsics.areEqual(this.c, r3j.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int b = nl.b(this.b, Integer.hashCode(this.f9264a) * 31, 31);
        T t = this.c;
        if (t == null) {
            i = 0;
        } else {
            i = t.hashCode();
        }
        return b + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Result(code=");
        sb.append(this.f9264a);
        sb.append(", msg=");
        sb.append(this.b);
        sb.append(", data=");
        return gx2.a(sb, this.c, ")");
    }
}
