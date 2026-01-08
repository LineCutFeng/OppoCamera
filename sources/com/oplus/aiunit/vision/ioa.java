package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ITexture.kt */
/* loaded from: classes9.dex */
public interface ioa extends oja, mka {

    /* compiled from: ITexture.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static int a(int i) {
            switch (i) {
                case 32857:
                case 34842:
                case 35907:
                    return 6408;
                case 33321:
                    return 6403;
                case 34837:
                    return 6407;
                default:
                    return i;
            }
        }

        public static int b(TexConfig texConfig) {
            Intrinsics.checkNotNullParameter(texConfig, "<this>");
            if (texConfig == TexConfig.ALPHA_8) {
                return 33321;
            }
            if (texConfig == TexConfig.ARGB_8888) {
                return 6408;
            }
            if (texConfig == TexConfig.RGBA_F16) {
                return 34842;
            }
            if (texConfig == TexConfig.RGB_32F) {
                return 34837;
            }
            if (texConfig == TexConfig.RGBA_1010102) {
                return 32857;
            }
            return -1;
        }

        public static int c(TexConfig texConfig) {
            Intrinsics.checkNotNullParameter(texConfig, "<this>");
            if (texConfig != TexConfig.ALPHA_8) {
                if (texConfig == TexConfig.RGB_565) {
                    return 33635;
                }
                if (texConfig != TexConfig.ARGB_8888) {
                    if (texConfig == TexConfig.RGBA_F16) {
                        return 5131;
                    }
                    if (texConfig == TexConfig.RGB_32F) {
                        return 5126;
                    }
                    if (texConfig == TexConfig.RGBA_1010102) {
                        return 33640;
                    }
                    return -1;
                }
            }
            return 5121;
        }
    }

    /* compiled from: ITexture.kt */
    /* loaded from: classes9.dex */
    public static final class b {
        public static /* synthetic */ Bitmap a(ioa ioa, boolean z, int i) {
            float f;
            if ((i & 1) != 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if ((i & 2) != 0) {
                z = false;
            }
            return ioa.A(f, z);
        }
    }

    Bitmap A(float f, boolean z);

    void L();

    ioa O();

    void V(int i);

    int c();

    ColorSpace g();

    HardwareBuffer getBuffer();

    int getHeight();

    TexConfig getTexConfig();

    int getTextureId();

    int getWidth();

    float h();

    ColorSpace j();

    wyl k();

    int l();

    void load();

    void p();

    void s(ColorSpace colorSpace);

    boolean z();
}
