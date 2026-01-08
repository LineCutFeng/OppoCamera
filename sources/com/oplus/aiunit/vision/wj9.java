package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.asi;
import com.oplus.aiunit.vision.bs7;
import com.oplus.aiunit.vision.ch9;
import com.oplus.aiunit.vision.jfi;
import com.oplus.aiunit.vision.vj9;
import com.oplus.aiunit.vision.vyl;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.nio.Buffer;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GxResourcesImpl.kt */
/* loaded from: classes8.dex */
public final class wj9 implements vj9, wi9, dh9, ji9, pj9, mk9, vk9, lj9, sj9 {

    /* renamed from: a  reason: collision with root package name */
    public final fh9 f11718a;
    public final /* synthetic */ wi9 b;
    public final /* synthetic */ dh9 c;
    public final /* synthetic */ ji9 d;
    public final /* synthetic */ pj9 e;
    public final /* synthetic */ mk9 f;
    public final /* synthetic */ vk9 g;
    public final /* synthetic */ lj9 h;
    public final /* synthetic */ sj9 i;

    public wj9() {
        hh9 hh9 = new hh9();
        xi9 xi9 = new xi9(hh9);
        eh9 eh9 = new eh9(hh9);
        li9 li9 = new li9(hh9);
        qj9 qj9 = new qj9(hh9);
        nk9 nk9 = new nk9(hh9, li9);
        xk9 xk9 = new xk9(hh9);
        zj9 zj9 = new zj9(hh9);
        mj9 mj9 = new mj9(hh9);
        tj9 tj9 = new tj9(hh9, li9, qj9, nk9);
        Intrinsics.checkNotNullParameter(hh9, "dispensers");
        Intrinsics.checkNotNullParameter(xi9, "hwBufferWorker");
        Intrinsics.checkNotNullParameter(eh9, "bufferWorker");
        Intrinsics.checkNotNullParameter(li9, "fboWorker");
        Intrinsics.checkNotNullParameter(qj9, "rboWorker");
        Intrinsics.checkNotNullParameter(nk9, "texWorker");
        Intrinsics.checkNotNullParameter(xk9, "vaoWorker");
        Intrinsics.checkNotNullParameter(zj9, "shaderWorker");
        Intrinsics.checkNotNullParameter(mj9, "programWorker");
        Intrinsics.checkNotNullParameter(tj9, "renderTargetWorker");
        this.f11718a = hh9;
        this.b = xi9;
        this.c = eh9;
        this.d = li9;
        this.e = qj9;
        this.f = nk9;
        this.g = xk9;
        this.h = mj9;
        this.i = tj9;
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.lj9
    public final void a(z5i z5i) {
        Intrinsics.checkNotNullParameter(z5i, "program");
        this.h.a(z5i);
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.mk9
    public final Bitmap b(vyl vyl) {
        Intrinsics.checkNotNullParameter(vyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        return this.f.b(vyl);
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.dh9
    public final ch9 c(ch9.a aVar, Buffer buffer) {
        Intrinsics.checkNotNullParameter(aVar, "type");
        Intrinsics.checkNotNullParameter(buffer, "data");
        return this.c.c(aVar, buffer);
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.mk9
    public final boolean d(vyl vyl, vj9.d<?> dVar) {
        Intrinsics.checkNotNullParameter(vyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(dVar, "texSource");
        return this.f.d(vyl, dVar);
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.wi9
    public final vi9 e(int i, int i2, int i3, long j) {
        return this.b.e(i, i2, i3, j);
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.sj9
    public final boolean f(asi asi, tii tii, wj4 wj4, Float f, Integer num) {
        Intrinsics.checkNotNullParameter(asi, TypedValues.AttributesType.S_TARGET);
        return this.i.f(asi, tii, wj4, f, num);
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.mk9
    public final vyl g(int i, int i2, vyl.b bVar, vyl.e eVar, boolean z) {
        Intrinsics.checkNotNullParameter(bVar, "format");
        Intrinsics.checkNotNullParameter(eVar, "type");
        return this.f.g(i, i2, bVar, eVar, z);
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.mk9
    public final void h(vyl vyl) {
        Intrinsics.checkNotNullParameter(vyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        this.f.h(vyl);
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.sj9
    public final vj9.b i(asi asi, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(asi, TypedValues.AttributesType.S_TARGET);
        return this.i.i(asi, z, z2, z3);
    }

    @Override // com.oplus.aiunit.vision.vj9
    public final String j() {
        return this.f11718a.j();
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.sj9
    public final asi k(int i, int i2, List<? extends vyl.b> list, asi.a aVar, vj9.c cVar) {
        Intrinsics.checkNotNullParameter(list, "colorFormats");
        return this.i.k(i, i2, list, aVar, cVar);
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.ji9
    public final bs7 l(Map<bs7.a, ? extends List<? extends yk9>> map) {
        Intrinsics.checkNotNullParameter(map, "attachments");
        return this.d.l(map);
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.lj9
    public final z5i m(String str, String str2, vk4 vk4) {
        Intrinsics.checkNotNullParameter(str, "vertShaderSource");
        Intrinsics.checkNotNullParameter(str2, "fragShaderSource");
        Intrinsics.checkNotNullParameter(vk4, "buildResult");
        return this.h.m(str, str2, vk4);
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.mk9
    public final int n() {
        return this.f.n();
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.sj9
    public final vj9.b o(asi asi, List<? extends vyl> list, jfi jfi, jfi jfi2) {
        Intrinsics.checkNotNullParameter(asi, TypedValues.AttributesType.S_TARGET);
        Intrinsics.checkNotNullParameter(list, "colorBuffers");
        return this.i.o(asi, list, jfi, jfi2);
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.mk9
    public final int p(int i, int i2, vyl vyl) {
        Intrinsics.checkNotNullParameter(vyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        return this.f.p(i, i2, vyl);
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.vk9
    public final ran q(z5i z5i, ch9 ch9, Map<ch9, ? extends List<vj9.e>> map) {
        Intrinsics.checkNotNullParameter(z5i, "program");
        Intrinsics.checkNotNullParameter(ch9, "ebo");
        Intrinsics.checkNotNullParameter(map, "data");
        return this.g.q(z5i, ch9, map);
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.vk9
    public final void r(ran ran) {
        Intrinsics.checkNotNullParameter(ran, "vao");
        this.g.r(ran);
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.wi9
    public final void s(vi9 vi9) {
        Intrinsics.checkNotNullParameter(vi9, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        this.b.s(vi9);
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.ji9
    public final int t() {
        return this.d.t();
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.sj9
    public final void u(asi asi) {
        Intrinsics.checkNotNullParameter(asi, TypedValues.AttributesType.S_TARGET);
        this.i.u(asi);
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.ji9
    public final void v(bs7 bs7) {
        Intrinsics.checkNotNullParameter(bs7, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        this.d.v(bs7);
    }

    @Override // com.oplus.aiunit.vision.vj9, com.oplus.aiunit.vision.dh9
    public final void w(ch9 ch9) {
        Intrinsics.checkNotNullParameter(ch9, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        this.c.w(ch9);
    }

    @Override // com.oplus.aiunit.vision.ji9
    public final boolean x(bs7 bs7, Map<bs7.a, ? extends List<? extends yk9>> map) {
        Intrinsics.checkNotNullParameter(bs7, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        Intrinsics.checkNotNullParameter(map, "attachments");
        return this.d.x(bs7, map);
    }

    @Override // com.oplus.aiunit.vision.pj9
    public final void y(jfi jfi) {
        Intrinsics.checkNotNullParameter(jfi, "rbo");
        this.e.y(jfi);
    }

    @Override // com.oplus.aiunit.vision.pj9
    public final jfi z(int i, int i2, jfi.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "format");
        return this.e.z(i, i2, aVar);
    }
}
