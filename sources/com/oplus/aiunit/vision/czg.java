package com.oplus.aiunit.vision;

import androidx.annotation.ColorRes;
import com.oplus.gallery.photo_page.R$color;

/* compiled from: PhotoTagTheme.kt */
/* loaded from: classes9.dex */
public final class czg {
    public static final czg d = new czg(R$color.photopage_detail_tag_bg_color_light, R$color.photopage_detail_tag_text_color_light, R$color.photopage_detail_tag_borderColor_color_light);
    public static final czg e = new czg(R$color.photopage_detail_tag_bg_color, R$color.photopage_detail_tag_text_color, R$color.photopage_detail_tag_borderColor_color);

    /* renamed from: a  reason: collision with root package name */
    public final int f3058a;
    public final int b;
    public final int c;

    public czg(@ColorRes int i, @ColorRes int i2, @ColorRes int i3) {
        this.f3058a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        czg czg;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof czg) && this.f3058a == (czg = (czg) obj).f3058a && this.b == czg.b && this.c == czg.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l65.a(this.b, Integer.hashCode(this.f3058a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhotoTagTheme(background=");
        sb.append(this.f3058a);
        sb.append(", tintColor=");
        sb.append(this.b);
        sb.append(", borderColor=");
        return kj1.a(sb, this.c, ')');
    }
}
