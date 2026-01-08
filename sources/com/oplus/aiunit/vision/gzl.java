package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Texture.kt */
/* loaded from: classes9.dex */
public final class gzl {
    public static final Bitmap.Config a(TexConfig texConfig) {
        Intrinsics.checkNotNullParameter(texConfig, "<this>");
        if (texConfig == TexConfig.ALPHA_8) {
            return Bitmap.Config.ALPHA_8;
        }
        if (texConfig == TexConfig.RGB_565) {
            return Bitmap.Config.RGB_565;
        }
        if (texConfig == TexConfig.ARGB_8888) {
            return Bitmap.Config.ARGB_8888;
        }
        if (texConfig == TexConfig.RGBA_1010102) {
            return Bitmap.Config.RGBA_1010102;
        }
        if (texConfig == TexConfig.RGBA_F16) {
            return Bitmap.Config.RGBA_F16;
        }
        throw new IllegalArgumentException("This texConfig: <" + texConfig + "> cannot convert config! ");
    }

    public static final TexConfig b(Bitmap.Config config) {
        Intrinsics.checkNotNullParameter(config, "<this>");
        if (config == Bitmap.Config.ALPHA_8) {
            return TexConfig.ALPHA_8;
        }
        if (config == Bitmap.Config.ARGB_8888) {
            return TexConfig.ARGB_8888;
        }
        if (config == Bitmap.Config.RGBA_1010102) {
            return TexConfig.RGBA_1010102;
        }
        if (config == Bitmap.Config.RGBA_F16) {
            return TexConfig.RGBA_F16;
        }
        throw new IllegalArgumentException("This config <" + config + "> cannot convert TexConfig! ");
    }
}
