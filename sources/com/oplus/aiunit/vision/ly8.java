package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.util.Size;
import com.oplus.aiunit.vision.nxg;
import com.oplus.aiunit.vision.vyk;
import com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GestureScrollerAnimControl.kt */
@SourceDebugExtension({"SMAP\nGestureScrollerAnimControl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GestureScrollerAnimControl.kt\ncom/oplus/gallery/photopager/animationcontrol/scrollerimpl/GestureScrollerAnimControl$animationProperties$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1007:1\n1#2:1008\n*E\n"})
/* loaded from: classes10.dex */
public final class ly8 implements fy0 {

    /* renamed from: a  reason: collision with root package name */
    public final RectF f6964a;
    public final RectF b;
    public Function0<Float> c;
    public Function0<Float> d;
    public Function0<Float> e;
    public Function0<Float> f;
    public Function0<Float> g;
    public Function0<Float> h;
    public Function0<Float> i;
    public Function0<Float> j;
    public Function0<Float> k;
    public Function0<gy0> l;
    public final /* synthetic */ ky8 m;

    public ly8(ky8 ky8) {
        this.m = ky8;
        RectF rectF = new RectF();
        rectF.setEmpty();
        this.f6964a = rectF;
        RectF rectF2 = new RectF();
        rectF2.setEmpty();
        this.b = rectF2;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final void a(nxg.c cVar) {
        this.k = cVar;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final void b(vyk.c cVar) {
        this.e = cVar;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final void c(nxg.d dVar) {
        this.l = dVar;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final Size d() {
        qza qza = this.m.g;
        return new Size(qza.c - qza.f9220a, qza.d - qza.b);
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final tx0 e() {
        return this.m;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final void f() {
        this.f = null;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final RectF g() {
        RectF rectF = this.b;
        a aVar = this.m.p;
        rectF.set(aVar.h(), aVar.j(), aVar.i(), aVar.g());
        return rectF;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final Size getContentSize() {
        return this.m.f;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final void h() {
        this.g = null;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final void i() {
        this.j = null;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final void j() {
        this.h = null;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final void k(Function0<Float> function0) {
        this.d = function0;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final void l(Function0<Float> function0) {
        this.c = function0;
    }

    @Override // com.oplus.aiunit.vision.fy0
    public final void m() {
        this.i = null;
    }

    public final RectF n() {
        RectF rectF = this.f6964a;
        a aVar = this.m.o;
        rectF.set(aVar.h(), aVar.j(), aVar.i(), aVar.g());
        return rectF;
    }
}
