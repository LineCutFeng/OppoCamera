package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.oplus.ocs.camera.ipuapi.process.ProcessConfig;
import com.oplus.ocs.camera.ipuapi.process.a;
import com.oplus.ocs.camera.ipusdk.IPULog;
import com.oplus.ocs.camera.ipusdk.processunit.IProcessUnitSDK;
import com.oplus.ocs.camera.ipusdk.processunit.RequestKey;
import com.oplus.ocs.camera.ipusdk.processunit.filter.FilterProcessUnitSDK;
import java.util.HashMap;
import java.util.List;

/* compiled from: FilterProcessUnit.java */
/* loaded from: classes11.dex */
public final class xz7 extends a<cz7, uz7, vz7> {
    @NonNull
    public final FilterProcessUnitSDK b = new FilterProcessUnitSDK();
    @NonNull
    public final Context c;

    public xz7(@NonNull Context context) {
        IPULog.i("FilterProcessUnit", "FilterProcessUnit");
        long currentTimeMillis = System.currentTimeMillis();
        this.c = context;
        IPULog.i("FilterProcessUnit", wr3.a(currentTimeMillis, new StringBuilder("FilterProcessUnit X, spend time: ")));
    }

    @Override // com.oplus.ocs.camera.ipuapi.process.a
    @NonNull
    public final IProcessUnitSDK c() {
        return this.b;
    }

    @Override // com.oplus.ocs.camera.ipuapi.process.a
    public final boolean e() {
        return super.e();
    }

    /* renamed from: g */
    public final int b(cz7 cz7, Bitmap bitmap) {
        d(cz7);
        i(cz7, bitmap);
        return this.b.init(this.c);
    }

    /* renamed from: h */
    public final vz7 a(uz7 uz7, ProcessConfig processConfig) {
        super.a(uz7, processConfig);
        int m = uz7.m();
        j(uz7, m);
        FilterProcessUnitSDK filterProcessUnitSDK = this.b;
        if (m == 2) {
            filterProcessUnitSDK.setProcessParameter(wz7.i, uz7.b());
        } else if (m == 9) {
            filterProcessUnitSDK.setProcessParameter(wz7.i, uz7.b());
            filterProcessUnitSDK.setProcessParameter(wz7.g, uz7.h());
            filterProcessUnitSDK.setProcessParameter(wz7.h, uz7.l());
        }
        vz7 vz7 = new vz7();
        Context context = this.c;
        if (!"com.oplus.camera".equals(context.getPackageName()) || 3 != m) {
            filterProcessUnitSDK.processImage();
            if (m != 3) {
                switch (m) {
                    case 8:
                        vz7.setResultCode(((Integer) filterProcessUnitSDK.getProcessResult(wz7.f11913a)).intValue());
                        ((Boolean) filterProcessUnitSDK.getProcessResult(wz7.c)).booleanValue();
                        break;
                    case 9:
                        vz7.setResultCode(((Integer) filterProcessUnitSDK.getProcessResult(wz7.f11913a)).intValue());
                        vz7.d((List) filterProcessUnitSDK.getProcessResult(wz7.d));
                        break;
                    case 10:
                        vz7.setResultCode(((Integer) filterProcessUnitSDK.getProcessResult(wz7.f11913a)).intValue());
                        vz7.c(context, (HashMap) filterProcessUnitSDK.getProcessResult(wz7.f));
                        vz7.b(context, (List) filterProcessUnitSDK.getProcessResult(wz7.e));
                        break;
                }
            } else {
                vz7.setResultCode(((Integer) filterProcessUnitSDK.getProcessResult(wz7.f11913a)).intValue());
                Bitmap bitmap = (Bitmap) filterProcessUnitSDK.getProcessResult(wz7.b);
            }
            return vz7;
        }
        vz7.setResultCode(0);
        return vz7;
    }

    public final void i(@NonNull cz7 cz7, Bitmap bitmap) {
        int i;
        int i2;
        if (bitmap != null) {
            i2 = bitmap.getWidth();
            i = bitmap.getHeight();
        } else {
            i2 = 0;
            i = 0;
        }
        RequestKey<Bitmap> requestKey = bz7.d;
        FilterProcessUnitSDK filterProcessUnitSDK = this.b;
        filterProcessUnitSDK.setInitParameter(requestKey, bitmap);
        RequestKey<Integer> requestKey2 = bz7.f2595a;
        cz7.getClass();
        filterProcessUnitSDK.setInitParameter(requestKey2, 0);
        filterProcessUnitSDK.setInitParameter(bz7.b, Integer.valueOf(i2));
        filterProcessUnitSDK.setInitParameter(bz7.c, Integer.valueOf(i));
        filterProcessUnitSDK.setInitParameter(bz7.e, Integer.valueOf(cz7.f3056a));
    }

    public final void j(uz7 uz7, int i) {
        RequestKey<Context> requestKey = tz7.f10589a;
        FilterProcessUnitSDK filterProcessUnitSDK = this.b;
        filterProcessUnitSDK.setProcessParameter(requestKey, this.c);
        filterProcessUnitSDK.setProcessParameter(tz7.b, Integer.valueOf(i));
        filterProcessUnitSDK.setProcessParameter(tz7.c, 0);
        filterProcessUnitSDK.setProcessParameter(tz7.d, Integer.valueOf(uz7.i()));
        filterProcessUnitSDK.setProcessParameter(tz7.e, Integer.valueOf(uz7.p()));
        filterProcessUnitSDK.setProcessParameter(tz7.f, Integer.valueOf(uz7.f()));
        filterProcessUnitSDK.setProcessParameter(tz7.g, Integer.valueOf(uz7.g()));
        filterProcessUnitSDK.setProcessParameter(tz7.h, Integer.valueOf(uz7.k()));
        filterProcessUnitSDK.setProcessParameter(tz7.i, Integer.valueOf(uz7.o()));
        filterProcessUnitSDK.setProcessParameter(tz7.j, 0);
        filterProcessUnitSDK.setProcessParameter(tz7.k, uz7.e());
        RequestKey<Boolean> requestKey2 = tz7.l;
        Boolean bool = Boolean.FALSE;
        filterProcessUnitSDK.setProcessParameter(requestKey2, bool);
        filterProcessUnitSDK.setProcessParameter(tz7.m, Integer.valueOf(uz7.n()));
        RequestKey<Float> requestKey3 = tz7.n;
        Float valueOf = Float.valueOf(0.0f);
        filterProcessUnitSDK.setProcessParameter(requestKey3, valueOf);
        filterProcessUnitSDK.setProcessParameter(tz7.o, valueOf);
        filterProcessUnitSDK.setProcessParameter(tz7.p, bool);
        filterProcessUnitSDK.setProcessParameter(tz7.q, bool);
        filterProcessUnitSDK.setProcessParameter(tz7.u, valueOf);
        filterProcessUnitSDK.setProcessParameter(tz7.v, valueOf);
        filterProcessUnitSDK.setProcessParameter(tz7.w, valueOf);
        filterProcessUnitSDK.setProcessParameter(tz7.x, valueOf);
        filterProcessUnitSDK.setProcessParameter(tz7.y, valueOf);
        filterProcessUnitSDK.setProcessParameter(tz7.z, valueOf);
        filterProcessUnitSDK.setProcessParameter(tz7.A, valueOf);
        filterProcessUnitSDK.setProcessParameter(tz7.B, valueOf);
        filterProcessUnitSDK.setProcessParameter(tz7.C, valueOf);
        filterProcessUnitSDK.setProcessParameter(tz7.G, valueOf);
        filterProcessUnitSDK.setProcessParameter(tz7.D, Float.valueOf(uz7.a()));
        filterProcessUnitSDK.setProcessParameter(tz7.E, (Object) null);
        filterProcessUnitSDK.setProcessParameter(tz7.F, uz7.d());
        filterProcessUnitSDK.setProcessParameter(tz7.r, bool);
        filterProcessUnitSDK.setProcessParameter(tz7.s, bool);
        filterProcessUnitSDK.setProcessParameter(tz7.t, Boolean.valueOf(uz7.j()));
        filterProcessUnitSDK.setProcessParameter(tz7.I, 0);
        filterProcessUnitSDK.setProcessParameter(tz7.J, (Object) null);
        filterProcessUnitSDK.setProcessParameter(tz7.L, (Object) null);
        filterProcessUnitSDK.setProcessParameter(tz7.M, 0);
        filterProcessUnitSDK.setProcessParameter(tz7.H, bool);
        filterProcessUnitSDK.setProcessParameter(tz7.K, uz7.c());
        filterProcessUnitSDK.setProcessParameter(tz7.N, 0);
        filterProcessUnitSDK.setProcessParameter(tz7.O, 0);
        filterProcessUnitSDK.setProcessParameter(tz7.P, 0);
        filterProcessUnitSDK.setProcessParameter(tz7.Q, 0);
    }
}
