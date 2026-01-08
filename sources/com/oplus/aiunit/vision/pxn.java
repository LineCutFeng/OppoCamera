package com.oplus.aiunit.vision;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;

/* compiled from: WatermarkPersonalizedEditTextItemView.kt */
/* loaded from: classes10.dex */
public final class pxn extends ShapeDrawable.ShaderFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int[] f8737a;

    public pxn(int[] iArr) {
        this.f8737a = iArr;
    }

    @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
    public final Shader resize(int i, int i2) {
        return new LinearGradient(0.0f, 0.0f, (float) i, (float) i2, this.f8737a, (float[]) null, Shader.TileMode.CLAMP);
    }
}
