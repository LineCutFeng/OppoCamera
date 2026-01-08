package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.oplus.ocs.camera.ipuapi.process.ProcessConfig;
import com.oplus.ocs.camera.ipuapi.process.a;
import com.oplus.ocs.camera.ipusdk.IPULog;
import com.oplus.ocs.camera.ipusdk.processunit.IProcessUnitSDK;
import com.oplus.ocs.camera.ipusdk.processunit.RequestKey;
import com.oplus.ocs.camera.ipusdk.processunit.frontblur.FrontBlurProcessUnitSDK;

/* compiled from: FrontBlurProcessUnit.java */
/* loaded from: classes11.dex */
public final class kc8 extends a<fc8, hc8, ic8> {
    @NonNull
    public final Context b;
    @NonNull
    public final FrontBlurProcessUnitSDK c = new FrontBlurProcessUnitSDK();

    public kc8(@NonNull Context context) {
        this.b = context;
    }

    @Override // com.oplus.ocs.camera.ipuapi.process.a
    @NonNull
    public final IProcessUnitSDK c() {
        return this.c;
    }

    @Override // com.oplus.ocs.camera.ipuapi.process.a
    public final boolean e() {
        return super.e();
    }

    /* renamed from: g */
    public final int b(fc8 fc8, Bitmap bitmap) {
        d(fc8);
        i(fc8, bitmap);
        return this.c.init(this.b);
    }

    /* renamed from: h */
    public final ic8 a(hc8 hc8, ProcessConfig processConfig) {
        super.a(hc8, processConfig);
        RequestKey<Double> requestKey = gc8.f4526a;
        Double valueOf = Double.valueOf(hc8.a());
        FrontBlurProcessUnitSDK frontBlurProcessUnitSDK = this.c;
        frontBlurProcessUnitSDK.setProcessParameter(requestKey, valueOf);
        if (hc8.b() != null) {
            jt9 b = hc8.b();
            frontBlurProcessUnitSDK.setProcessParameter(it9.f5628a, Integer.valueOf(b.o()));
            frontBlurProcessUnitSDK.setProcessParameter(it9.b, Integer.valueOf(b.a()));
            frontBlurProcessUnitSDK.setProcessParameter(it9.c, Integer.valueOf(b.j()));
            frontBlurProcessUnitSDK.setProcessParameter(it9.d, Float.valueOf(b.c()));
            frontBlurProcessUnitSDK.setProcessParameter(it9.e, Integer.valueOf(b.d()));
            frontBlurProcessUnitSDK.setProcessParameter(it9.f, Float.valueOf(b.p()));
            frontBlurProcessUnitSDK.setProcessParameter(it9.g, Integer.valueOf(b.e()));
            frontBlurProcessUnitSDK.setProcessParameter(it9.h, Integer.valueOf(b.k()));
            frontBlurProcessUnitSDK.setProcessParameter(it9.i, Integer.valueOf(b.l()));
            frontBlurProcessUnitSDK.setProcessParameter(it9.j, Float.valueOf(b.m()));
            frontBlurProcessUnitSDK.setProcessParameter(it9.k, Integer.valueOf(b.i()));
            frontBlurProcessUnitSDK.setProcessParameter(it9.l, b.f());
            frontBlurProcessUnitSDK.setProcessParameter(it9.m, b.n());
            frontBlurProcessUnitSDK.setProcessParameter(it9.n, b.b());
            frontBlurProcessUnitSDK.setProcessParameter(it9.o, Integer.valueOf(b.h()));
            frontBlurProcessUnitSDK.setProcessParameter(it9.p, b.g());
        }
        frontBlurProcessUnitSDK.processImage();
        ic8 ic8 = new ic8();
        ic8.setResultCode(((Integer) frontBlurProcessUnitSDK.getProcessResult(jc8.f5832a)).intValue());
        ic8.setResultBitmap((Bitmap) frontBlurProcessUnitSDK.getProcessResult(jc8.b));
        ic8.a((Bitmap) frontBlurProcessUnitSDK.getProcessResult(jc8.c));
        return ic8;
    }

    public final void i(@NonNull fc8 fc8, Bitmap bitmap) {
        RequestKey<Integer> requestKey = ec8.f3634a;
        Integer valueOf = Integer.valueOf(fc8.f4076a);
        FrontBlurProcessUnitSDK frontBlurProcessUnitSDK = this.c;
        frontBlurProcessUnitSDK.setInitParameter(requestKey, valueOf);
        frontBlurProcessUnitSDK.setInitParameter(ec8.b, Integer.valueOf(fc8.b));
        frontBlurProcessUnitSDK.setInitParameter(ec8.c, Integer.valueOf(fc8.c));
        frontBlurProcessUnitSDK.setInitParameter(ec8.h, Integer.valueOf(fc8.d));
        frontBlurProcessUnitSDK.setInitParameter(ec8.i, Integer.valueOf(fc8.e));
        frontBlurProcessUnitSDK.setInitParameter(ec8.j, Integer.valueOf(fc8.f));
        frontBlurProcessUnitSDK.setInitParameter(ec8.k, Integer.valueOf(fc8.g));
        frontBlurProcessUnitSDK.setInitParameter(ec8.l, fc8.h);
        frontBlurProcessUnitSDK.setInitParameter(ec8.m, fc8.i);
        frontBlurProcessUnitSDK.setInitParameter(ec8.n, fc8.j);
        frontBlurProcessUnitSDK.setInitParameter(ec8.o, Integer.valueOf(fc8.k));
        frontBlurProcessUnitSDK.setInitParameter(ec8.p, Integer.valueOf(fc8.l));
        frontBlurProcessUnitSDK.setInitParameter(ec8.q, Integer.valueOf(fc8.m));
        frontBlurProcessUnitSDK.setInitParameter(ec8.r, Boolean.valueOf(fc8.n));
        tx2 tx2 = fc8.o;
        if (!(tx2 == null || tx2.e == null)) {
            frontBlurProcessUnitSDK.setInitParameter(ec8.y, Integer.valueOf(tx2.f10563a));
            frontBlurProcessUnitSDK.setInitParameter(ec8.z, Integer.valueOf(fc8.o.b));
            frontBlurProcessUnitSDK.setInitParameter(ec8.A, Integer.valueOf(fc8.o.c));
            frontBlurProcessUnitSDK.setInitParameter(ec8.B, Integer.valueOf(fc8.o.d));
            frontBlurProcessUnitSDK.setInitParameter(ec8.C, Integer.valueOf(fc8.o.e.f10122a));
            frontBlurProcessUnitSDK.setInitParameter(ec8.D, Integer.valueOf(fc8.o.e.b));
            frontBlurProcessUnitSDK.setInitParameter(ec8.E, fc8.o.e.c);
            RequestKey<Integer> requestKey2 = ec8.F;
            fc8.o.e.getClass();
            frontBlurProcessUnitSDK.setInitParameter(requestKey2, 0);
            RequestKey<Integer> requestKey3 = ec8.G;
            fc8.o.e.getClass();
            frontBlurProcessUnitSDK.setInitParameter(requestKey3, 0);
            frontBlurProcessUnitSDK.setInitParameter(ec8.H, fc8.o.e.d);
        }
        sx2 sx2 = fc8.p;
        if (!(sx2 == null || sx2.d == null)) {
            frontBlurProcessUnitSDK.setInitParameter(ec8.d, Integer.valueOf(sx2.f10122a));
            frontBlurProcessUnitSDK.setInitParameter(ec8.e, Integer.valueOf(fc8.p.b));
            frontBlurProcessUnitSDK.setInitParameter(ec8.I, fc8.p.c);
            RequestKey<Integer> requestKey4 = ec8.J;
            fc8.p.getClass();
            frontBlurProcessUnitSDK.setInitParameter(requestKey4, 0);
            RequestKey<Integer> requestKey5 = ec8.g;
            fc8.p.getClass();
            frontBlurProcessUnitSDK.setInitParameter(requestKey5, 0);
            frontBlurProcessUnitSDK.setInitParameter(ec8.f, fc8.p.d);
        }
        sx2 sx22 = fc8.q;
        if (!(sx22 == null || sx22.d == null)) {
            frontBlurProcessUnitSDK.setInitParameter(ec8.K, Integer.valueOf(sx22.f10122a));
            frontBlurProcessUnitSDK.setInitParameter(ec8.L, Integer.valueOf(fc8.q.b));
            frontBlurProcessUnitSDK.setInitParameter(ec8.M, fc8.q.c);
            RequestKey<Integer> requestKey6 = ec8.N;
            fc8.q.getClass();
            frontBlurProcessUnitSDK.setInitParameter(requestKey6, 0);
            RequestKey<Integer> requestKey7 = ec8.O;
            fc8.q.getClass();
            frontBlurProcessUnitSDK.setInitParameter(requestKey7, 0);
            frontBlurProcessUnitSDK.setInitParameter(ec8.P, fc8.q.d);
        }
        sx2 sx23 = fc8.r;
        if (!(sx23 == null || sx23.d == null)) {
            frontBlurProcessUnitSDK.setInitParameter(ec8.Q, Integer.valueOf(sx23.f10122a));
            frontBlurProcessUnitSDK.setInitParameter(ec8.R, Integer.valueOf(fc8.r.b));
            frontBlurProcessUnitSDK.setInitParameter(ec8.S, fc8.r.c);
            RequestKey<Integer> requestKey8 = ec8.T;
            fc8.r.getClass();
            frontBlurProcessUnitSDK.setInitParameter(requestKey8, 0);
            RequestKey<Integer> requestKey9 = ec8.U;
            fc8.r.getClass();
            frontBlurProcessUnitSDK.setInitParameter(requestKey9, 0);
            frontBlurProcessUnitSDK.setInitParameter(ec8.V, fc8.r.d);
        }
        sx2 sx24 = fc8.s;
        if (!(sx24 == null || sx24.d == null)) {
            frontBlurProcessUnitSDK.setInitParameter(ec8.s, Integer.valueOf(sx24.f10122a));
            frontBlurProcessUnitSDK.setInitParameter(ec8.t, Integer.valueOf(fc8.s.b));
            frontBlurProcessUnitSDK.setInitParameter(ec8.u, fc8.s.c);
            RequestKey<Integer> requestKey10 = ec8.v;
            fc8.s.getClass();
            frontBlurProcessUnitSDK.setInitParameter(requestKey10, 0);
            RequestKey<Integer> requestKey11 = ec8.w;
            fc8.s.getClass();
            frontBlurProcessUnitSDK.setInitParameter(requestKey11, 0);
            frontBlurProcessUnitSDK.setInitParameter(ec8.x, fc8.s.d);
        }
        q6o q6o = fc8.t;
        if (q6o != null) {
            frontBlurProcessUnitSDK.setInitParameter(ec8.c0, (Bitmap) q6o.b);
        }
        frontBlurProcessUnitSDK.setInitParameter(ec8.W, fc8.u);
        frontBlurProcessUnitSDK.setInitParameter(ec8.X, fc8.v);
        frontBlurProcessUnitSDK.setInitParameter(ec8.Y, Integer.valueOf(fc8.w));
        frontBlurProcessUnitSDK.setInitParameter(ec8.Z, Integer.valueOf(fc8.x));
        frontBlurProcessUnitSDK.setInitParameter(ec8.a0, Float.valueOf(fc8.y));
        frontBlurProcessUnitSDK.setInitParameter(ec8.b0, bitmap);
        if (fc8.z != null) {
            IPULog.d("FrontBlurProcessUnit", "setInitParameter, hdrParams: " + fc8.z);
            frontBlurProcessUnitSDK.setInitParameter(it9.f5628a, Integer.valueOf(fc8.z.o()));
            frontBlurProcessUnitSDK.setInitParameter(it9.b, Integer.valueOf(fc8.z.a()));
            frontBlurProcessUnitSDK.setInitParameter(it9.c, Integer.valueOf(fc8.z.j()));
            frontBlurProcessUnitSDK.setInitParameter(it9.d, Float.valueOf(fc8.z.c()));
            frontBlurProcessUnitSDK.setInitParameter(it9.e, Integer.valueOf(fc8.z.d()));
            frontBlurProcessUnitSDK.setInitParameter(it9.f, Float.valueOf(fc8.z.p()));
            frontBlurProcessUnitSDK.setInitParameter(it9.g, Integer.valueOf(fc8.z.e()));
            frontBlurProcessUnitSDK.setInitParameter(it9.h, Integer.valueOf(fc8.z.k()));
            frontBlurProcessUnitSDK.setInitParameter(it9.i, Integer.valueOf(fc8.z.l()));
            frontBlurProcessUnitSDK.setInitParameter(it9.j, Float.valueOf(fc8.z.m()));
            frontBlurProcessUnitSDK.setInitParameter(it9.k, Integer.valueOf(fc8.z.i()));
            frontBlurProcessUnitSDK.setInitParameter(it9.l, fc8.z.f());
            frontBlurProcessUnitSDK.setInitParameter(it9.m, fc8.z.n());
            frontBlurProcessUnitSDK.setInitParameter(it9.n, fc8.z.b());
            frontBlurProcessUnitSDK.setInitParameter(it9.o, Integer.valueOf(fc8.z.h()));
            frontBlurProcessUnitSDK.setInitParameter(it9.p, fc8.z.g());
        }
    }
}
