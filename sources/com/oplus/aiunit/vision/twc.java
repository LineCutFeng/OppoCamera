package com.oplus.aiunit.vision;

import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.StyleRes;
import com.oplus.gallery.photo_page.R$color;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$style;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MenuDecorationTheme.kt */
/* loaded from: classes9.dex */
public final class twc {
    public static final twc l;
    public static final twc m;
    public static final twc n;
    public static final twc o;
    public static final twc p;

    /* renamed from: a  reason: collision with root package name */
    public final String f10558a;
    public final boolean b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;

    static {
        Lazy lazy = nj1.f7615a;
        int i = R$color.photopage_menu_background_light;
        int i2 = R$color.photopage_menu_title_light;
        int i3 = R$color.photopage_menu_subtitle_light;
        int i4 = R$style.Photo_COUIToolBar_Title;
        int i5 = R$style.Photo_COUIToolBar_Subtitle;
        int i6 = R$dimen.photopage_top_menu_extra_padding_start;
        int i7 = R$dimen.photopage_top_menu_extra_padding_end;
        int i8 = R$dimen.photopage_top_menu_title_margin;
        int i9 = R$color.photo_page_menu_bar_blend_color;
        twc twc = new twc("Light", true, i, i2, i3, i4, i5, i6, i7, i8, i9);
        l = twc;
        a(twc, null, false, i, 2043);
        int i10 = R$color.photopage_menu_background;
        twc twc2 = new twc("Dark", false, i10, R$color.photopage_menu_title, R$color.photopage_menu_subtitle, i4, i5, i6, i7, i8, R$color.photo_page_menu_bar_blend_color_dark);
        m = twc2;
        a(twc2, null, false, i10, 2043);
        n = new twc("HalfImmersive", false, 17170445, twc2.d, twc2.e, R$style.Photo_COUIToolBar_HalfImmersive_Title, R$style.Photo_COUIToolBar_HalfImmersive_Subtitle, R$dimen.photopage_top_menu_extra_padding_start_half_immersive, R$dimen.photopage_top_menu_extra_padding_end_half_immersive, R$dimen.photopage_top_menu_title_margin_half_immersive, i9);
        o = a(twc2, "DarkTransparent", false, 17170445, 2040);
        p = a(twc, "LightTransparent", true, 17170445, 2040);
    }

    public twc(String str, boolean z, @ColorRes int i, @ColorRes int i2, @ColorRes int i3, @StyleRes int i4, @StyleRes int i5, @DimenRes int i6, @DimenRes int i7, @DimenRes int i8, @ColorRes int i9) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.f10558a = str;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = i7;
        this.j = i8;
        this.k = i9;
    }

    public static twc a(twc twc, String str, boolean z, int i, int i2) {
        String str2;
        boolean z2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        if ((i2 & 1) != 0) {
            str2 = twc.f10558a;
        } else {
            str2 = str;
        }
        if ((i2 & 2) != 0) {
            z2 = twc.b;
        } else {
            z2 = z;
        }
        if ((i2 & 4) != 0) {
            i3 = twc.c;
        } else {
            i3 = i;
        }
        if ((i2 & 8) != 0) {
            i4 = twc.d;
        } else {
            i4 = 0;
        }
        if ((i2 & 16) != 0) {
            i5 = twc.e;
        } else {
            i5 = 0;
        }
        if ((i2 & 32) != 0) {
            i6 = twc.f;
        } else {
            i6 = 0;
        }
        if ((i2 & 64) != 0) {
            i7 = twc.g;
        } else {
            i7 = 0;
        }
        if ((i2 & 128) != 0) {
            i8 = twc.h;
        } else {
            i8 = 0;
        }
        if ((i2 & 256) != 0) {
            i9 = twc.i;
        } else {
            i9 = 0;
        }
        if ((i2 & 512) != 0) {
            i10 = twc.j;
        } else {
            i10 = 0;
        }
        if ((i2 & 1024) != 0) {
            i11 = twc.k;
        } else {
            i11 = 0;
        }
        Intrinsics.checkNotNullParameter(str2, "name");
        return new twc(str2, z2, i3, i4, i5, i6, i7, i8, i9, i10, i11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof twc)) {
            return false;
        }
        twc twc = (twc) obj;
        if (Intrinsics.areEqual(this.f10558a, twc.f10558a) && this.b == twc.b && this.c == twc.c && this.d == twc.d && this.e == twc.e && this.f == twc.f && this.g == twc.g && this.h == twc.h && this.i == twc.i && this.j == twc.j && this.k == twc.k) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.k) + l65.a(this.j, l65.a(this.i, l65.a(this.h, l65.a(this.g, l65.a(this.f, l65.a(this.e, l65.a(this.d, l65.a(this.c, rd5.a(this.b, this.f10558a.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        return this.f10558a;
    }
}
