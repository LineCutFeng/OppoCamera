package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.oplus.ocs.camera.ipuapi.process.ProcessConfig;
import com.oplus.ocs.camera.ipuapi.process.a;
import com.oplus.ocs.camera.ipusdk.IPULog;
import com.oplus.ocs.camera.ipusdk.processunit.IProcessUnitSDK;
import com.oplus.ocs.camera.ipusdk.processunit.RequestKey;
import com.oplus.ocs.camera.ipusdk.processunit.backblur.BackBlurProcessUnitSDK;

/* compiled from: BackBlurProcessUnit.java */
/* loaded from: classes11.dex */
public final class jj1 extends a<ej1, gj1, hj1> {
    @NonNull
    public final Context b;
    @NonNull
    public final BackBlurProcessUnitSDK c = new BackBlurProcessUnitSDK();

    public jj1(@NonNull Context context) {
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
    public final int b(ej1 ej1, Bitmap bitmap) {
        d(ej1);
        i(ej1, bitmap);
        return this.c.init(this.b);
    }

    /* renamed from: h */
    public final hj1 a(gj1 gj1, ProcessConfig processConfig) {
        super.a(gj1, processConfig);
        RequestKey<Integer> requestKey = fj1.f4160a;
        Integer valueOf = Integer.valueOf(gj1.g());
        BackBlurProcessUnitSDK backBlurProcessUnitSDK = this.c;
        backBlurProcessUnitSDK.setProcessParameter(requestKey, valueOf);
        backBlurProcessUnitSDK.setProcessParameter(fj1.b, Integer.valueOf(gj1.h()));
        backBlurProcessUnitSDK.setProcessParameter(fj1.c, Integer.valueOf(gj1.a()));
        backBlurProcessUnitSDK.setProcessParameter(fj1.d, 0);
        backBlurProcessUnitSDK.setProcessParameter(fj1.e, 0);
        backBlurProcessUnitSDK.setProcessParameter(fj1.f, gj1.d());
        backBlurProcessUnitSDK.setProcessParameter(fj1.g, gj1.c());
        backBlurProcessUnitSDK.setProcessParameter(fj1.h, Integer.valueOf(gj1.e()));
        backBlurProcessUnitSDK.setProcessParameter(fj1.i, Float.valueOf(gj1.b()));
        backBlurProcessUnitSDK.setProcessParameter(fj1.j, Boolean.valueOf(gj1.i()));
        if (gj1.f() != null) {
            jt9 f = gj1.f();
            backBlurProcessUnitSDK.setProcessParameter(it9.f5628a, Integer.valueOf(f.o()));
            backBlurProcessUnitSDK.setProcessParameter(it9.b, Integer.valueOf(f.a()));
            backBlurProcessUnitSDK.setProcessParameter(it9.c, Integer.valueOf(f.j()));
            backBlurProcessUnitSDK.setProcessParameter(it9.d, Float.valueOf(f.c()));
            backBlurProcessUnitSDK.setProcessParameter(it9.e, Integer.valueOf(f.d()));
            backBlurProcessUnitSDK.setProcessParameter(it9.f, Float.valueOf(f.p()));
            backBlurProcessUnitSDK.setProcessParameter(it9.g, Integer.valueOf(f.e()));
            backBlurProcessUnitSDK.setProcessParameter(it9.h, Integer.valueOf(f.k()));
            backBlurProcessUnitSDK.setProcessParameter(it9.i, Integer.valueOf(f.l()));
            backBlurProcessUnitSDK.setProcessParameter(it9.j, Float.valueOf(f.m()));
            backBlurProcessUnitSDK.setProcessParameter(it9.k, Integer.valueOf(f.i()));
            backBlurProcessUnitSDK.setProcessParameter(it9.l, f.f());
            backBlurProcessUnitSDK.setProcessParameter(it9.m, f.n());
            backBlurProcessUnitSDK.setProcessParameter(it9.n, f.b());
            backBlurProcessUnitSDK.setProcessParameter(it9.o, Integer.valueOf(f.h()));
            backBlurProcessUnitSDK.setProcessParameter(it9.p, f.g());
        }
        backBlurProcessUnitSDK.processImage();
        hj1 hj1 = new hj1();
        hj1.setResultCode(((Integer) backBlurProcessUnitSDK.getProcessResult(ij1.f5516a)).intValue());
        hj1.setResultBitmap((Bitmap) backBlurProcessUnitSDK.getProcessResult(ij1.b));
        hj1.a((Bitmap) backBlurProcessUnitSDK.getProcessResult(ij1.c));
        return hj1;
    }

    public final void i(@NonNull ej1 ej1, Bitmap bitmap) {
        lx2 lx2 = ej1.f3706a;
        BackBlurProcessUnitSDK backBlurProcessUnitSDK = this.c;
        if (lx2 != null) {
            backBlurProcessUnitSDK.setInitParameter(dj1.b, Integer.valueOf(lx2.f6953a));
            backBlurProcessUnitSDK.setInitParameter(dj1.c, Integer.valueOf(ej1.f3706a.b));
            RequestKey<Integer> requestKey = dj1.d;
            ej1.f3706a.getClass();
            backBlurProcessUnitSDK.setInitParameter(requestKey, 0);
            RequestKey<Integer> requestKey2 = dj1.e;
            ej1.f3706a.getClass();
            backBlurProcessUnitSDK.setInitParameter(requestKey2, 0);
            backBlurProcessUnitSDK.setInitParameter(dj1.f3297a, Integer.valueOf(ej1.f3706a.c));
            backBlurProcessUnitSDK.setInitParameter(dj1.j, Integer.valueOf(ej1.f3706a.d));
            backBlurProcessUnitSDK.setInitParameter(dj1.k, ej1.f3706a.e);
        }
        lx2 lx22 = ej1.b;
        if (lx22 != null) {
            backBlurProcessUnitSDK.setInitParameter(dj1.f, Integer.valueOf(lx22.f6953a));
            backBlurProcessUnitSDK.setInitParameter(dj1.g, Integer.valueOf(ej1.b.b));
            backBlurProcessUnitSDK.setInitParameter(dj1.l, Integer.valueOf(ej1.b.c));
            backBlurProcessUnitSDK.setInitParameter(dj1.i, Integer.valueOf(ej1.b.d));
            backBlurProcessUnitSDK.setInitParameter(dj1.h, ej1.b.e);
        }
        lx2 lx23 = ej1.c;
        if (lx23 != null) {
            backBlurProcessUnitSDK.setInitParameter(dj1.m, Integer.valueOf(lx23.f6953a));
            backBlurProcessUnitSDK.setInitParameter(dj1.n, Integer.valueOf(ej1.c.b));
            backBlurProcessUnitSDK.setInitParameter(dj1.o, Integer.valueOf(ej1.c.c));
            backBlurProcessUnitSDK.setInitParameter(dj1.p, Integer.valueOf(ej1.c.d));
            backBlurProcessUnitSDK.setInitParameter(dj1.q, ej1.c.e);
        }
        if (ej1.e != null) {
            IPULog.d("BackBlurProcessUnit", "setInitParameter, params: " + ej1.e);
            backBlurProcessUnitSDK.setInitParameter(dj1.v, Integer.valueOf(ej1.e.f7364a));
            backBlurProcessUnitSDK.setInitParameter(dj1.w, Float.valueOf(ej1.e.t));
            backBlurProcessUnitSDK.setInitParameter(dj1.x, Integer.valueOf(ej1.e.b));
            backBlurProcessUnitSDK.setInitParameter(dj1.y, Integer.valueOf(ej1.e.c));
            backBlurProcessUnitSDK.setInitParameter(dj1.z, Integer.valueOf(ej1.e.d));
            backBlurProcessUnitSDK.setInitParameter(dj1.A, Integer.valueOf(ej1.e.e));
            RequestKey<Integer> requestKey3 = dj1.B;
            ej1.e.getClass();
            backBlurProcessUnitSDK.setInitParameter(requestKey3, 0);
            backBlurProcessUnitSDK.setInitParameter(dj1.C, Float.valueOf(ej1.e.s));
            backBlurProcessUnitSDK.setInitParameter(dj1.D, Integer.valueOf(ej1.e.f));
            backBlurProcessUnitSDK.setInitParameter(dj1.E, Integer.valueOf(ej1.e.g));
            backBlurProcessUnitSDK.setInitParameter(dj1.F, Integer.valueOf(ej1.e.h));
            backBlurProcessUnitSDK.setInitParameter(dj1.G, Integer.valueOf(ej1.e.i));
            backBlurProcessUnitSDK.setInitParameter(dj1.H, Integer.valueOf(ej1.e.j));
            backBlurProcessUnitSDK.setInitParameter(dj1.t, Integer.valueOf(ej1.e.n));
            backBlurProcessUnitSDK.setInitParameter(dj1.r, Integer.valueOf(ej1.e.l));
            backBlurProcessUnitSDK.setInitParameter(dj1.s, Integer.valueOf(ej1.e.m));
            backBlurProcessUnitSDK.setInitParameter(dj1.u, Integer.valueOf(ej1.e.k));
            backBlurProcessUnitSDK.setInitParameter(dj1.I, Integer.valueOf(ej1.e.o));
            backBlurProcessUnitSDK.setInitParameter(dj1.J, Integer.valueOf(ej1.e.p));
            backBlurProcessUnitSDK.setInitParameter(dj1.K, Integer.valueOf(ej1.e.q));
            backBlurProcessUnitSDK.setInitParameter(dj1.L, Integer.valueOf(ej1.e.r));
            backBlurProcessUnitSDK.setInitParameter(dj1.O, Integer.valueOf(ej1.e.u));
            backBlurProcessUnitSDK.setInitParameter(dj1.P, Integer.valueOf(ej1.e.v));
            backBlurProcessUnitSDK.setInitParameter(dj1.Q, Integer.valueOf(ej1.e.w));
            backBlurProcessUnitSDK.setInitParameter(dj1.R, Integer.valueOf(ej1.e.x));
            backBlurProcessUnitSDK.setInitParameter(dj1.S, Float.valueOf(ej1.e.y));
            backBlurProcessUnitSDK.setInitParameter(dj1.T, Float.valueOf(ej1.e.z));
            backBlurProcessUnitSDK.setInitParameter(dj1.U, Integer.valueOf(ej1.e.A));
            backBlurProcessUnitSDK.setInitParameter(dj1.V, ej1.e.B);
            backBlurProcessUnitSDK.setInitParameter(dj1.W, ej1.e.C);
            backBlurProcessUnitSDK.setInitParameter(dj1.X, ej1.e.D);
            backBlurProcessUnitSDK.setInitParameter(dj1.Y, ej1.e.E);
        }
        if (ej1.f != null) {
            IPULog.d("BackBlurProcessUnit", "setInitParameter, hdrParams: " + ej1.f);
            backBlurProcessUnitSDK.setInitParameter(it9.f5628a, Integer.valueOf(ej1.f.o()));
            backBlurProcessUnitSDK.setInitParameter(it9.b, Integer.valueOf(ej1.f.a()));
            backBlurProcessUnitSDK.setInitParameter(it9.c, Integer.valueOf(ej1.f.j()));
            backBlurProcessUnitSDK.setInitParameter(it9.d, Float.valueOf(ej1.f.c()));
            backBlurProcessUnitSDK.setInitParameter(it9.e, Integer.valueOf(ej1.f.d()));
            backBlurProcessUnitSDK.setInitParameter(it9.f, Float.valueOf(ej1.f.p()));
            backBlurProcessUnitSDK.setInitParameter(it9.g, Integer.valueOf(ej1.f.e()));
            backBlurProcessUnitSDK.setInitParameter(it9.h, Integer.valueOf(ej1.f.k()));
            backBlurProcessUnitSDK.setInitParameter(it9.i, Integer.valueOf(ej1.f.l()));
            backBlurProcessUnitSDK.setInitParameter(it9.j, Float.valueOf(ej1.f.m()));
            backBlurProcessUnitSDK.setInitParameter(it9.k, Integer.valueOf(ej1.f.i()));
            backBlurProcessUnitSDK.setInitParameter(it9.l, ej1.f.f());
            backBlurProcessUnitSDK.setInitParameter(it9.m, ej1.f.n());
            backBlurProcessUnitSDK.setInitParameter(it9.n, ej1.f.b());
            backBlurProcessUnitSDK.setInitParameter(it9.o, Integer.valueOf(ej1.f.h()));
            backBlurProcessUnitSDK.setInitParameter(it9.p, ej1.f.g());
        }
        q6o q6o = ej1.d;
        if (q6o != null) {
            backBlurProcessUnitSDK.setInitParameter(dj1.N, (Bitmap) q6o.b);
        }
        backBlurProcessUnitSDK.setInitParameter(dj1.M, bitmap);
    }
}
