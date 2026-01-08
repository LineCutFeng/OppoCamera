package com.oplus.anim.model.content;

import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.az6;
import com.oplus.aiunit.vision.cw0;
import com.oplus.aiunit.vision.d99;
import com.oplus.aiunit.vision.ds4;
import com.oplus.aiunit.vision.ky6;
import com.oplus.aiunit.vision.tv0;
import com.oplus.aiunit.vision.vv0;
import com.oplus.aiunit.vision.xs4;
import com.oplus.aiunit.vision.xv0;
import com.oplus.anim.model.content.ShapeStroke;
import java.util.ArrayList;
import java.util.List;

/* compiled from: GradientStroke.java */
/* loaded from: classes7.dex */
public final class a implements xs4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f13220a;
    public final GradientType b;
    public final vv0 c;
    public final xv0 d;
    public final cw0 e;
    public final cw0 f;
    public final tv0 g;
    public final ShapeStroke.LineCapType h;
    public final ShapeStroke.LineJoinType i;
    public final float j;
    public final List<tv0> k;
    @Nullable
    public final tv0 l;
    public final boolean m;

    public a(String str, GradientType gradientType, vv0 vv0, xv0 xv0, cw0 cw0, cw0 cw02, tv0 tv0, ShapeStroke.LineCapType lineCapType, ShapeStroke.LineJoinType lineJoinType, float f, ArrayList arrayList, @Nullable tv0 tv02, boolean z) {
        this.f13220a = str;
        this.b = gradientType;
        this.c = vv0;
        this.d = xv0;
        this.e = cw0;
        this.f = cw02;
        this.g = tv0;
        this.h = lineCapType;
        this.i = lineJoinType;
        this.j = f;
        this.k = arrayList;
        this.l = tv02;
        this.m = z;
    }

    @Override // com.oplus.aiunit.vision.xs4
    public final ds4 a(az6 az6, ky6 ky6, com.oplus.anim.model.layer.a aVar) {
        return new d99(az6, aVar, this);
    }
}
