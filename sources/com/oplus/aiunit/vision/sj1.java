package com.oplus.aiunit.vision;

import androidx.core.view.ViewCompat;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BackgroundParams.kt */
/* loaded from: classes11.dex */
public final class sj1 {

    /* renamed from: a  reason: collision with root package name */
    public final String f9948a;
    public final int b;
    public final String c;
    public final float d;
    public final float e;
    public final boolean f;

    /* compiled from: BackgroundParams.kt */
    /* loaded from: classes11.dex */
    public static final class a {
        @JvmStatic
        public static sj1 a(int i) {
            return new sj1("Color Solid", i, 0.0f, false, 60);
        }
    }

    public sj1(String str, int i, float f, boolean z, int i2) {
        String str2;
        str = (i2 & 1) != 0 ? "Color Solid" : str;
        i = (i2 & 2) != 0 ? ViewCompat.MEASURED_STATE_MASK : i;
        if ((i2 & 4) != 0) {
            str2 = "";
        } else {
            str2 = null;
        }
        f = (i2 & 16) != 0 ? 0.0f : f;
        z = (i2 & 32) != 0 ? false : z;
        this.f9948a = str;
        this.b = i;
        this.c = str2;
        this.d = 0.0f;
        this.e = f;
        this.f = z;
    }

    public final int a() {
        return this.b;
    }

    public final String b() {
        return this.f9948a;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(sj1.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.params.BackgroundParams");
        sj1 sj1 = (sj1) obj;
        if (!Intrinsics.areEqual(this.f9948a, sj1.f9948a) || this.b != sj1.b || !Intrinsics.areEqual(this.c, sj1.c)) {
            return false;
        }
        if (this.d == sj1.d) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        if (this.e == sj1.e) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && this.f == sj1.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + ym4.a(this.e, ym4.a(this.d, nl.b(this.c, ((this.f9948a.hashCode() * 31) + this.b) * 31, 31), 31), 31);
    }
}
