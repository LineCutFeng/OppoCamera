package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Texture.kt */
/* loaded from: classes12.dex */
public final class fzl {
    public static final TexConfig a(Bitmap.Config config) {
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
