package com.oplus.aiunit.vision;

import android.graphics.Path;
import com.oplus.anim.model.content.GradientType;
import com.oplus.anim.model.layer.a;

/* compiled from: GradientFill.java */
/* loaded from: classes7.dex */
public final class x89 implements xs4 {

    /* renamed from: a  reason: collision with root package name */
    public final GradientType f12008a;
    public final Path.FillType b;
    public final vv0 c;
    public final xv0 d;
    public final cw0 e;
    public final cw0 f;
    public final String g;
    public final boolean h;

    public x89(String str, GradientType gradientType, Path.FillType fillType, vv0 vv0, xv0 xv0, cw0 cw0, cw0 cw02, boolean z) {
        this.f12008a = gradientType;
        this.b = fillType;
        this.c = vv0;
        this.d = xv0;
        this.e = cw0;
        this.f = cw02;
        this.g = str;
        this.h = z;
    }

    @Override // com.oplus.aiunit.vision.xs4
    public final ds4 a(az6 az6, ky6 ky6, a aVar) {
        return new z89(az6, ky6, aVar, this);
    }
}
