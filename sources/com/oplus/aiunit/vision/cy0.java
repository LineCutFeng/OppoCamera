package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.util.Size;
import com.oplus.aiunit.vision.nxg;
import com.oplus.aiunit.vision.vyk;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AnimationPropertiesProvider.kt */
@SourceDebugExtension({"SMAP\nAnimationPropertiesProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationPropertiesProvider.kt\ncom/oplus/gallery/photopager/animationcontrol/AnimationPropertiesProviderKt$createAnimationPropertyProvider$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,239:1\n1#2:240\n*E\n"})
/* loaded from: classes10.dex */
public final class cy0 implements fy0 {

    /* renamed from: a  reason: collision with root package name */
    public final Size f3038a;
    public final Size b;
    public final tx0 c;
    public final RectF d;
    public Function0<Float> e;
    public Function0<Float> f;
    public Function0<Float> g;
    public Function0<Float> h;
    public Function0<Float> i;
    public Function0<Float> j;
    public Function0<Float> k;
    public Function0<Float> l;
    public Function0<Float> m;
    public Function0<gy0> n;

    public cy0(Size size, Size size2, tx0 tx0) {
        this.f3038a = new Size(size.getWidth(), size.getHeight());
        this.b = new Size(size2.getWidth(), size2.getHeight());
        this.c = tx0;
        new RectF().setEmpty();
        RectF rectF = new RectF();
        rectF.setEmpty();
        this.d = rectF;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final void a(nxg.c cVar) {
        this.m = cVar;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final void b(vyk.c cVar) {
        this.g = cVar;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final void c(nxg.d dVar) {
        this.n = dVar;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final Size d() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final tx0 e() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final void f() {
        this.h = null;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final RectF g() {
        return this.d;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final Size getContentSize() {
        return this.f3038a;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final void h() {
        this.i = null;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final void i() {
        this.l = null;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final void j() {
        this.j = null;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final void k(Function0<Float> function0) {
        this.f = function0;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final void l(Function0<Float> function0) {
        this.e = function0;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final void m() {
        this.k = null;
    }
}
