package com.oplus.aiunit.vision;

import android.graphics.Path;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.layer.a;

/* compiled from: GradientFill.java */
/* loaded from: classes.dex */
public final class y89 implements ys4 {

    /* renamed from: a  reason: collision with root package name */
    public final GradientType f12450a;
    public final Path.FillType b;
    public final wv0 c;
    public final yv0 d;
    public final dw0 e;
    public final dw0 f;
    public final String g;
    public final boolean h;

    public y89(String str, GradientType gradientType, Path.FillType fillType, wv0 wv0, yv0 yv0, dw0 dw0, dw0 dw02, boolean z) {
        this.f12450a = gradientType;
        this.b = fillType;
        this.c = wv0;
        this.d = yv0;
        this.e = dw0;
        this.f = dw02;
        this.g = str;
        this.h = z;
    }

    @Override // com.oplus.aiunit.vision.ys4
    public final es4 a(g1c g1c, a aVar) {
        return new a99(g1c, aVar, this);
    }
}
