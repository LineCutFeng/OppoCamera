package com.oplus.aiunit.vision;

import android.graphics.Path;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.layer.a;

/* compiled from: ShapeFill.java */
/* loaded from: classes.dex */
public final class h5k implements ys4 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f4925a;
    public final Path.FillType b;
    public final String c;
    @Nullable
    public final rv0 d;
    @Nullable
    public final yv0 e;
    public final boolean f;

    public h5k(String str, boolean z, Path.FillType fillType, @Nullable rv0 rv0, @Nullable yv0 yv0, boolean z2) {
        this.c = str;
        this.f4925a = z;
        this.b = fillType;
        this.d = rv0;
        this.e = yv0;
        this.f = z2;
    }

    @Override // com.oplus.aiunit.vision.ys4
    public final es4 a(g1c g1c, a aVar) {
        return new ky7(g1c, aVar, this);
    }

    public final String toString() {
        return lg2.c(new StringBuilder("ShapeFill{color=, fillEnabled="), this.f4925a, '}');
    }
}
