package com.oplus.aiunit.vision;

import androidx.annotation.ColorRes;
import com.oplus.gallery.photo_page.R$color;

/* compiled from: PhotoFloatingButtonTheme.kt */
/* loaded from: classes9.dex */
public final class zrf {
    public static final zrf f = new zrf(R$color.photopage_floating_background_light, R$color.photopage_btn_level2_shadow_color_light, R$color.photopage_floating_content_light, R$color.photopage_floating_border_color_light, R$color.photopage_floating_text_color_light);
    public static final zrf g = new zrf(R$color.photopage_floating_background, R$color.photopage_btn_level2_shadow_color, R$color.photopage_floating_content, R$color.photopage_floating_border_color, R$color.photopage_floating_text_color_dark);

    /* renamed from: a  reason: collision with root package name */
    public final int f13111a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public zrf(@ColorRes int i, @ColorRes int i2, @ColorRes int i3, @ColorRes int i4, @ColorRes int i5) {
        this.f13111a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    public final boolean equals(Object obj) {
        zrf zrf;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof zrf) && this.f13111a == (zrf = (zrf) obj).f13111a && this.b == zrf.b && this.c == zrf.c && this.d == zrf.d && this.e == zrf.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f13111a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhotoFloatingButtonTheme(background=");
        sb.append(this.f13111a);
        sb.append(", shadowColor=");
        sb.append(this.b);
        sb.append(", contentColor=");
        sb.append(this.c);
        sb.append(", borderColor=");
        sb.append(this.d);
        sb.append(", textColor=");
        return kj1.a(sb, this.e, ')');
    }
}
