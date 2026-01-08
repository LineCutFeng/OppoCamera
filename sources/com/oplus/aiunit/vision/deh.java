package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import com.oplus.tbluniformeditor.common.opengl2.texture.TexConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PluginTexture.kt */
/* loaded from: classes12.dex */
public final class deh extends zqa {
    public final Function0<Unit> o;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public deh(int i, int i2, int i3, TexConfig texConfig, ColorSpace colorSpace, Function0<Unit> function0) {
        super(i, i2, i3, texConfig, colorSpace, 0.0f, 96);
        Intrinsics.checkNotNullParameter(texConfig, "texConfig");
        Intrinsics.checkNotNullParameter(colorSpace, "colorSpace");
        Intrinsics.checkNotNullParameter(function0, "reuseCallBack");
        this.o = function0;
    }

    @Override // com.oplus.aiunit.vision.xyl, com.oplus.aiunit.vision.lka
    public final void a() {
        this.o.invoke();
    }

    @Override // com.oplus.aiunit.vision.xyl, com.oplus.aiunit.vision.nja
    public final void recycle() {
        a();
    }
}
