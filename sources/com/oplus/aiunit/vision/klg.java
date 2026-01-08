package com.oplus.aiunit.vision;

import androidx.annotation.ColorRes;
import com.oplus.gallery.business_lib.R$color;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoPageTheme.kt */
/* loaded from: classes9.dex */
public final class klg {
    public static final klg i;
    public static final klg j;
    public static final klg k;

    /* renamed from: a  reason: collision with root package name */
    public final String f6372a;
    public final int b;
    public final twc c;
    public final czg d;
    public final zrf e;
    public final rxg f;
    public final int g;
    public final mpg h;

    static {
        int i2 = R$color.photopage_background_light;
        twc twc = twc.l;
        czg czg = czg.d;
        zrf zrf = zrf.f;
        rxg rxg = rxg.b;
        i = new klg("Light", i2, twc, czg, zrf, rxg, twc.c, mpg.e);
        int i3 = R$color.photopage_background;
        twc twc2 = twc.m;
        czg czg2 = czg.e;
        zrf zrf2 = zrf.g;
        rxg rxg2 = rxg.c;
        int i4 = twc2.c;
        mpg mpg = mpg.d;
        j = new klg("Dark", i3, twc2, czg2, zrf2, rxg2, i4, mpg);
        k = new klg("DarkDetails", i3, twc, czg2, zrf2, rxg, twc2.c, mpg);
    }

    public klg(String str, @ColorRes int i2, twc twc, czg czg, zrf zrf, rxg rxg, int i3, mpg mpg) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(twc, "menuDecorationTheme");
        Intrinsics.checkNotNullParameter(czg, "tagTheme");
        Intrinsics.checkNotNullParameter(zrf, "floatingButtonTheme");
        Intrinsics.checkNotNullParameter(rxg, "statusBarTheme");
        Intrinsics.checkNotNullParameter(mpg, "seekBarTheme");
        this.f6372a = str;
        this.b = i2;
        this.c = twc;
        this.d = czg;
        this.e = zrf;
        this.f = rxg;
        this.g = i3;
        this.h = mpg;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof klg)) {
            return false;
        }
        klg klg = (klg) obj;
        if (Intrinsics.areEqual(this.f6372a, klg.f6372a) && this.b == klg.b && Intrinsics.areEqual(this.c, klg.c) && Intrinsics.areEqual(this.d, klg.d) && Intrinsics.areEqual(this.e, klg.e) && Intrinsics.areEqual(this.f, klg.f) && this.g == klg.g && Intrinsics.areEqual(this.h, klg.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = l65.a(this.b, this.f6372a.hashCode() * 31, 31);
        int hashCode = this.d.hashCode();
        int hashCode2 = this.e.hashCode();
        int hashCode3 = this.f.hashCode();
        return this.h.hashCode() + l65.a(this.g, (hashCode3 + ((hashCode2 + ((hashCode + ((this.c.hashCode() + a2) * 31)) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "PhotoPageTheme(name=" + this.f6372a + ", background=" + this.b + ", menuDecorationTheme=" + this.c + ", tagTheme=" + this.d + ", floatingButtonTheme=" + this.e + ", statusBarTheme=" + this.f + ", thumbLineBackground=" + this.g + ", seekBarTheme=" + this.h + ')';
    }
}
