package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.R$drawable;
import com.oplus.gallery.photoeditor.gl.texure.AnimationGradientTexture;
import com.oplus.gallery.pictureeditorpage.app.aiidphoto.common.BackgroundConfig;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoBackgroundEntry.kt */
/* loaded from: classes10.dex */
public final class p6f {
    public static final AnimationGradientTexture.a e;
    public static final AnimationGradientTexture.a f;
    public static final AnimationGradientTexture.a g;
    public static final AnimationGradientTexture.a h;
    public static final AnimationGradientTexture.a i;
    public static final AnimationGradientTexture.a j;
    public static final AnimationGradientTexture.a k;

    /* renamed from: a  reason: collision with root package name */
    public final int f8358a;
    public final AnimationGradientTexture.a b;
    public final BackgroundConfig c;
    public static final AnimationGradientTexture.a d = AnimationGradientTexture.u;
    public static final p6f l = new p6f(R$drawable.picture3d_editor_ic_background_color_white_normal);

    /* compiled from: PhotoBackgroundEntry.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f8359a;

        static {
            int[] iArr = new int[AnimationGradientTexture.GradientType.values().length];
            try {
                iArr[AnimationGradientTexture.GradientType.LinearGradient.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnimationGradientTexture.GradientType.CircularGradient.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnimationGradientTexture.GradientType.SolidColor.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f8359a = iArr;
        }
    }

    static {
        AnimationGradientTexture.GradientType gradientType = AnimationGradientTexture.GradientType.LinearGradient;
        e = new AnimationGradientTexture.a(gradientType, 0.0f, 0.0f, 0.0f, 1.0f, -10987432, -4276546);
        AnimationGradientTexture.GradientType gradientType2 = AnimationGradientTexture.GradientType.SolidColor;
        f = new AnimationGradientTexture.a(gradientType2, 0.0f, 0.0f, 0.0f, 0.0f, -65536, -65536);
        g = new AnimationGradientTexture.a(gradientType, 0.0f, 0.0f, 0.0f, 1.0f, -10944502, -27223);
        AnimationGradientTexture.GradientType gradientType3 = AnimationGradientTexture.GradientType.CircularGradient;
        h = new AnimationGradientTexture.a(gradientType3, 0.5f, 0.5f, 0.0f, 0.0f, -27223, -10944502);
        i = new AnimationGradientTexture.a(gradientType2, 0.0f, 0.0f, 0.0f, 0.0f, -12349733, -12349733);
        j = new AnimationGradientTexture.a(gradientType, 0.0f, 0.0f, 0.0f, 1.0f, -16098128, -6170889);
        k = new AnimationGradientTexture.a(gradientType3, 0.5f, 0.5f, 0.0f, 0.0f, -6170889, -16098128);
    }

    public p6f(int i2) {
        BackgroundConfig backgroundConfig;
        BackgroundConfig backgroundConfig2;
        this.f8358a = i2;
        this.b = null;
        AnimationGradientTexture.a aVar = d;
        this.b = aVar;
        if (i2 != R$drawable.picture3d_editor_ic_background_color_white_normal) {
            if (i2 == R$drawable.picture3d_editor_ic_background_gradient_color_grey_normal) {
                aVar = e;
            } else if (i2 == R$drawable.picture3d_editor_ic_background_color_red_normal) {
                aVar = f;
            } else if (i2 == R$drawable.picture3d_editor_ic_background_gradient_color_red_normal) {
                aVar = g;
            } else if (i2 == R$drawable.picture3d_editor_ic_background_radial_color_red_normal) {
                aVar = h;
            } else if (i2 == R$drawable.picture3d_editor_ic_background_color_blue_normal) {
                aVar = i;
            } else if (i2 == R$drawable.picture3d_editor_ic_background_gradient_color_blue_normal) {
                aVar = j;
            } else if (i2 == R$drawable.picture3d_editor_ic_background_radial_color_blue_normal) {
                aVar = k;
            }
        }
        this.b = aVar;
        if (aVar != null) {
            int i3 = a.f8359a[aVar.f15130a.ordinal()];
            int i4 = aVar.g;
            int i5 = aVar.f;
            if (i3 == 1) {
                backgroundConfig2 = new BackgroundConfig(i5, i4, BackgroundConfig.GradientBgType.LINEAR_GRADIENT);
            } else if (i3 == 2) {
                backgroundConfig2 = new BackgroundConfig(i5, i4, BackgroundConfig.GradientBgType.RADIAL_GRADIENT);
            } else if (i3 != 3) {
                backgroundConfig = new BackgroundConfig(-1);
            } else {
                backgroundConfig2 = new BackgroundConfig(i5);
            }
            backgroundConfig = backgroundConfig2;
        } else {
            backgroundConfig = new BackgroundConfig(-1);
        }
        this.c = backgroundConfig;
    }

    public final boolean equals(Object obj) {
        p6f p6f;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof p6f) && this.f8358a == (p6f = (p6f) obj).f8358a && Intrinsics.areEqual(this.b, p6f.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        int hashCode = Integer.hashCode(this.f8358a) * 31;
        AnimationGradientTexture.a aVar = this.b;
        if (aVar == null) {
            i2 = 0;
        } else {
            i2 = aVar.hashCode();
        }
        return hashCode + i2;
    }

    public final String toString() {
        return "PhotoBackgroundEntry(resourceId=" + this.f8358a + ", gradientConfig=" + this.b + ')';
    }
}
