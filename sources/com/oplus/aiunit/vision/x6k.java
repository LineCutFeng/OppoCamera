package com.oplus.aiunit.vision;

import android.content.Intent;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShareData.kt */
/* loaded from: classes10.dex */
public final class x6k {

    /* renamed from: a  reason: collision with root package name */
    public final Intent f11996a;
    public final f3a b;
    public final Function1<Integer, Unit> c;
    public final Function1<Integer, Unit> d;
    public final View.OnLongClickListener e;
    public final bv5 f;
    public final int g;

    public x6k() {
        this(null, null, null, null, null, 0, 127);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x6k)) {
            return false;
        }
        x6k x6k = (x6k) obj;
        if (Intrinsics.areEqual(this.f11996a, x6k.f11996a) && Intrinsics.areEqual(this.b, x6k.b) && Intrinsics.areEqual(this.c, x6k.c) && Intrinsics.areEqual(this.d, x6k.d) && Intrinsics.areEqual(this.e, x6k.e) && Intrinsics.areEqual(this.f, x6k.f) && this.g == x6k.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = 0;
        Intent intent = this.f11996a;
        if (intent == null) {
            i = 0;
        } else {
            i = intent.hashCode();
        }
        int i7 = i * 31;
        f3a f3a = this.b;
        if (f3a == null) {
            i2 = 0;
        } else {
            i2 = f3a.hashCode();
        }
        int i8 = (i7 + i2) * 31;
        Function1<Integer, Unit> function1 = this.c;
        if (function1 == null) {
            i3 = 0;
        } else {
            i3 = function1.hashCode();
        }
        int i9 = (i8 + i3) * 31;
        Function1<Integer, Unit> function12 = this.d;
        if (function12 == null) {
            i4 = 0;
        } else {
            i4 = function12.hashCode();
        }
        int i10 = (i9 + i4) * 31;
        View.OnLongClickListener onLongClickListener = this.e;
        if (onLongClickListener == null) {
            i5 = 0;
        } else {
            i5 = onLongClickListener.hashCode();
        }
        int i11 = (i10 + i5) * 31;
        bv5 bv5 = this.f;
        if (bv5 != null) {
            i6 = bv5.hashCode();
        }
        return Integer.hashCode(this.g) + ((i11 + i6) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShareData(shareIntent=");
        sb.append(this.f11996a);
        sb.append(", itemListener=");
        sb.append(this.b);
        sb.append(", addIconClickListener=");
        sb.append(this.c);
        sb.append(", deleteIconClickListener=");
        sb.append(this.d);
        sb.append(", longClick=");
        sb.append(this.e);
        sb.append(", dragListener=");
        sb.append(this.f);
        sb.append(", type=");
        return kj1.a(sb, this.g, ')');
    }

    public x6k(Intent intent, f3a f3a, m26 m26, n26 n26, bv5 bv5, int i, int i2) {
        intent = (i2 & 1) != 0 ? null : intent;
        f3a = (i2 & 2) != 0 ? null : f3a;
        m26 = (i2 & 4) != 0 ? null : m26;
        n26 = (i2 & 8) != 0 ? null : n26;
        bv5 = (i2 & 32) != 0 ? null : bv5;
        i = (i2 & 64) != 0 ? 0 : i;
        this.f11996a = intent;
        this.b = f3a;
        this.c = m26;
        this.d = n26;
        this.e = null;
        this.f = bv5;
        this.g = i;
    }
}
