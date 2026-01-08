package com.airbnb.lottie.model.content;

import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.oplus.aiunit.vision.dw0;
import com.oplus.aiunit.vision.e99;
import com.oplus.aiunit.vision.es4;
import com.oplus.aiunit.vision.g1c;
import com.oplus.aiunit.vision.uv0;
import com.oplus.aiunit.vision.wv0;
import com.oplus.aiunit.vision.ys4;
import com.oplus.aiunit.vision.yv0;
import java.util.ArrayList;
import java.util.List;

/* compiled from: GradientStroke.java */
/* loaded from: classes.dex */
public final class a implements ys4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f466a;
    public final GradientType b;
    public final wv0 c;
    public final yv0 d;
    public final dw0 e;
    public final dw0 f;
    public final uv0 g;
    public final ShapeStroke.LineCapType h;
    public final ShapeStroke.LineJoinType i;
    public final float j;
    public final List<uv0> k;
    @Nullable
    public final uv0 l;
    public final boolean m;

    public a(String str, GradientType gradientType, wv0 wv0, yv0 yv0, dw0 dw0, dw0 dw02, uv0 uv0, ShapeStroke.LineCapType lineCapType, ShapeStroke.LineJoinType lineJoinType, float f, ArrayList arrayList, @Nullable uv0 uv02, boolean z) {
        this.f466a = str;
        this.b = gradientType;
        this.c = wv0;
        this.d = yv0;
        this.e = dw0;
        this.f = dw02;
        this.g = uv0;
        this.h = lineCapType;
        this.i = lineJoinType;
        this.j = f;
        this.k = arrayList;
        this.l = uv02;
        this.m = z;
    }

    @Override // com.oplus.aiunit.vision.ys4
    public final es4 a(g1c g1c, com.airbnb.lottie.model.layer.a aVar) {
        return new e99(g1c, aVar, this);
    }
}
