package com.oplus.gallery.foundation.codec.extend.portraitblur;

import android.util.Log;
import com.oplus.aiunit.vision.pel;
import com.oplus.gallery.foundation.codec.extend.ExtendStruct;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FrontDepthStruct.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/foundation/codec/extend/portraitblur/FrontDepthStruct;", "Lcom/oplus/gallery/foundation/codec/extend/portraitblur/PortraitBlurDepthStruct;", "Lcom/oplus/gallery/foundation/codec/extend/portraitblur/FrontDepthData;", "", "byteArray", "<init>", "([B)V", "libcodec_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FrontDepthStruct extends PortraitBlurDepthStruct<FrontDepthData> {
    public final pel.c[] H;
    public final pel.c[] I;
    public final pel.g[] w;
    public final pel.g[] x;
    public final pel.g[] y;
    public final pel.g[] z;

    /* renamed from: a  reason: collision with root package name */
    public final pel.c f13967a = new pel.c();
    public final pel.g b = new pel.g();
    public final pel.g c = new pel.g();
    public final pel.g d = new pel.g();
    public final pel.g e = new pel.g();
    public final pel.g f = new pel.g();
    public final pel.g g = new pel.g();
    public final pel.g h = new pel.g();
    public final pel.g i = new pel.g();
    public final pel.g j = new pel.g();
    public final pel.g k = new pel.g();
    public final pel.g l = new pel.g();
    public final pel.g m = new pel.g();
    public final pel.g n = new pel.g();
    public final pel.g o = new pel.g();
    public final pel.g p = new pel.g();
    public final pel.g q = new pel.g();
    public final pel.g r = new pel.g();
    public final pel.g s = new pel.g();
    public final pel.g t = new pel.g();
    public final pel.g u = new pel.g();
    public final pel.g v = new pel.g();
    public final pel.c A = new pel.c();
    public final pel.c B = new pel.c();
    public final pel.g C = new pel.g();
    public final pel.g D = new pel.g();
    public final pel.g E = new pel.g();
    public final pel.b F = new pel.b();
    public final pel.g G = new pel.g();
    public final pel.g J = new pel.g();
    public final pel.g K = new pel.g();
    public final pel.c L = new pel.c();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public FrontDepthStruct(byte[] bArr) {
        super(bArr);
        Intrinsics.checkNotNullParameter(bArr, "byteArray");
        pel.e[] array = array(new pel.g[10]);
        Intrinsics.checkNotNullExpressionValue(array, "array(...)");
        this.w = (pel.g[]) array;
        pel.e[] array2 = array(new pel.g[10]);
        Intrinsics.checkNotNullExpressionValue(array2, "array(...)");
        this.x = (pel.g[]) array2;
        pel.e[] array3 = array(new pel.g[10]);
        Intrinsics.checkNotNullExpressionValue(array3, "array(...)");
        this.y = (pel.g[]) array3;
        pel.e[] array4 = array(new pel.g[10]);
        Intrinsics.checkNotNullExpressionValue(array4, "array(...)");
        this.z = (pel.g[]) array4;
        pel.e[] array5 = array(new pel.c[32]);
        Intrinsics.checkNotNullExpressionValue(array5, "array(...)");
        this.H = (pel.c[]) array5;
        pel.e[] array6 = array(new pel.c[32]);
        Intrinsics.checkNotNullExpressionValue(array6, "array(...)");
        this.I = (pel.c[]) array6;
    }

    /* renamed from: e */
    public final FrontDepthData a() {
        Object obj;
        float f;
        pel.c cVar = this.f13967a;
        try {
            Result.Companion companion = Result.Companion;
            Float valueOf = Float.valueOf(cVar.c());
            Integer valueOf2 = Integer.valueOf(this.b.c());
            Integer valueOf3 = Integer.valueOf(this.c.c());
            Integer valueOf4 = Integer.valueOf(this.d.c());
            Integer valueOf5 = Integer.valueOf(this.e.c());
            Integer valueOf6 = Integer.valueOf(this.f.c());
            Integer valueOf7 = Integer.valueOf(this.g.c());
            Integer valueOf8 = Integer.valueOf(this.h.c());
            Integer valueOf9 = Integer.valueOf(this.i.c());
            Integer valueOf10 = Integer.valueOf(this.j.c());
            Integer valueOf11 = Integer.valueOf(this.k.c());
            Integer valueOf12 = Integer.valueOf(this.l.c());
            Integer valueOf13 = Integer.valueOf(this.m.c());
            Integer valueOf14 = Integer.valueOf(this.n.c());
            Integer valueOf15 = Integer.valueOf(this.o.c());
            Integer valueOf16 = Integer.valueOf(this.p.c());
            Integer valueOf17 = Integer.valueOf(this.q.c());
            Integer valueOf18 = Integer.valueOf(this.r.c());
            Integer valueOf19 = Integer.valueOf(this.s.c());
            Integer valueOf20 = Integer.valueOf(this.t.c());
            Integer valueOf21 = Integer.valueOf(this.u.c());
            Integer valueOf22 = Integer.valueOf(this.v.c());
            int[] c = ExtendStruct.c(this.w);
            int[] c2 = ExtendStruct.c(this.x);
            int[] c3 = ExtendStruct.c(this.y);
            int[] c4 = ExtendStruct.c(this.z);
            Float valueOf23 = Float.valueOf(this.A.c());
            Float valueOf24 = Float.valueOf(this.B.c());
            Integer valueOf25 = Integer.valueOf(this.C.c());
            Integer valueOf26 = Integer.valueOf(this.D.c());
            Integer valueOf27 = Integer.valueOf(this.E.c());
            Boolean valueOf28 = Boolean.valueOf(this.F.c());
            Integer valueOf29 = Integer.valueOf(this.G.c());
            float[] b = b(this.H);
            float[] b2 = b(this.I);
            Integer valueOf30 = Integer.valueOf(this.J.c());
            Integer valueOf31 = Integer.valueOf(this.K.c());
            if (cVar.c() >= 1.1f) {
                f = this.L.c();
            } else {
                f = 0.0f;
            }
            obj = Result.m99constructorimpl(new FrontDepthData(valueOf, valueOf2, valueOf3, valueOf4, valueOf5, valueOf6, valueOf7, valueOf8, valueOf9, valueOf10, valueOf11, valueOf12, valueOf13, valueOf14, valueOf15, valueOf16, valueOf17, valueOf18, valueOf19, valueOf20, valueOf21, valueOf22, c, c2, c3, c4, valueOf23, valueOf24, valueOf25, valueOf26, valueOf27, valueOf28, valueOf29, b, b2, valueOf30, valueOf31, Float.valueOf(f)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m102exceptionOrNullimpl(obj) != null) {
            Log.e("FrontDepthStruct", "toData: is error.");
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (FrontDepthData) obj;
    }
}
