package com.oplus.aiunit.vision;

import androidx.annotation.ColorRes;
import com.oplus.gallery.photo_page.R$color;

/* compiled from: PhotoPlaySeekBarTheme.kt */
/* loaded from: classes9.dex */
public final class mpg {
    public static final mpg d;
    public static final mpg e;

    /* renamed from: a  reason: collision with root package name */
    public final int f7273a;
    public final int b;
    public final int c;

    static {
        int i = R$color.photopage_playback_seekbar_primary_color;
        d = new mpg(i, i, R$color.photopage_playback_seekbar_bg_color);
        int i2 = R$color.photopage_playback_seekbar_primary_color_dark;
        e = new mpg(i2, i2, R$color.photopage_playback_seekbar_bg_color_dark);
    }

    public mpg(@ColorRes int i, @ColorRes int i2, @ColorRes int i3) {
        this.f7273a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        mpg mpg;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof mpg) && this.f7273a == (mpg = (mpg) obj).f7273a && this.b == mpg.b && this.c == mpg.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + l65.a(this.b, Integer.hashCode(this.f7273a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhotoPlaySeekBarTheme(seekBarProgressColor=");
        sb.append(this.f7273a);
        sb.append(", seekBarThumbColor=");
        sb.append(this.b);
        sb.append(", seekBarBackgroundColor=");
        return kj1.a(sb, this.c, ')');
    }
}
