package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.aiunit.vision.tui;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Request.kt */
/* loaded from: classes10.dex */
public final class lui {

    /* renamed from: a  reason: collision with root package name */
    public final long f6928a;
    public final long b;
    public final Object c;
    public final Bundle d;
    public final a e;
    public final Function0<Unit> f;

    /* compiled from: Request.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a(long j, fme fme);
    }

    public lui() {
        throw null;
    }

    public lui(long j, Object obj, tui.b bVar, Function0 function0) {
        long currentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(obj, "data");
        this.f6928a = j;
        this.b = currentTimeMillis;
        this.c = obj;
        this.d = null;
        this.e = bVar;
        this.f = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lui)) {
            return false;
        }
        lui lui = (lui) obj;
        if (this.f6928a == lui.f6928a && this.b == lui.b && Intrinsics.areEqual(this.c, lui.c) && Intrinsics.areEqual(this.d, lui.d) && Intrinsics.areEqual(this.e, lui.e) && Intrinsics.areEqual(this.f, lui.f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int hashCode = (this.c.hashCode() + u8b.a(this.b, Long.hashCode(this.f6928a) * 31, 31)) * 31;
        int i3 = 0;
        Bundle bundle = this.d;
        if (bundle == null) {
            i = 0;
        } else {
            i = bundle.hashCode();
        }
        int i4 = (hashCode + i) * 31;
        a aVar = this.e;
        if (aVar == null) {
            i2 = 0;
        } else {
            i2 = aVar.hashCode();
        }
        int i5 = (i4 + i2) * 31;
        Function0<Unit> function0 = this.f;
        if (function0 != null) {
            i3 = function0.hashCode();
        }
        return i5 + i3;
    }

    public final String toString() {
        return super.toString();
    }
}
