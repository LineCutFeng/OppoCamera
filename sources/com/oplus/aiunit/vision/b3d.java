package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.addon.osense.LongBgTaskQuotaManager;
import com.oplus.gallery.framework.abilities.download.ProcessResultCode;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModelLoadingTemplate.kt */
/* loaded from: classes9.dex */
public abstract class b3d extends rn {
    public final Context c;
    public final y1d d;
    public final Function0<Boolean> e;
    public final int f = -1;
    public w4i g;

    public b3d(Context context, y1d y1d, Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(y1d, "modelConfig");
        this.c = context;
        this.d = y1d;
        this.e = function0;
    }

    @Override // com.oplus.aiunit.vision.rn
    public final void a() {
        kg8.e(c(), TrackHelper.KEY_CANCEL, null);
        g(sn.INSTANCE);
        w4i w4i = this.g;
        if (w4i != null) {
            w4i.a();
        }
    }

    @Override // com.oplus.aiunit.vision.rn
    public final String b() {
        return m();
    }

    @Override // com.oplus.aiunit.vision.rn
    public final c5i d() {
        c5i c5i;
        c5i c5i2;
        boolean z;
        boolean z2;
        g(un.INSTANCE);
        y1d y1d = this.d;
        if (!y1d.l()) {
            kg8.e(c(), "load, isModelAllowDownload false, return", null);
            return new c5i(ProcessResultCode.NO_NEED_PROCESS);
        }
        Object obj = LongBgTaskQuotaManager.f13303a;
        Context context = this.c;
        LongBgTaskQuotaManager.a(context, c() + ".load");
        kg8.e(c(), "checkAndGetModelType, buildInVersion=" + j() + ", remoteVersion=" + n(), null);
        int i = 0;
        if (n() == -1 && j() == -1) {
            kg8.o(c(), "checkAndGetModelType, load none, both of remote and buildIn version invalid!", null);
        } else if (n() > j()) {
            if (y1d.e == null) {
                kg8.o(c(), "checkIfNeedLoadRemoteModel, return, remoteModelInfo=null", null);
                z = false;
            } else {
                if (k() < n()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean o = y1d.o();
                if (z2 || !o) {
                    z = true;
                } else {
                    z = false;
                }
                kg8.i(c(), new a3d(z, z2, o, this), 2);
            }
            if (z) {
                i = 2;
            }
        } else if (i()) {
            i = 1;
        }
        sum.a("load, loadModelType=", i, c(), null);
        try {
            Result.Companion companion = Result.Companion;
            if (i == 1) {
                c5i2 = o();
            } else if (i != 2) {
                c5i2 = new c5i(ProcessResultCode.NO_NEED_PROCESS);
            } else {
                c5i2 = p();
            }
            c5i = Result.m99constructorimpl(c5i2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            c5i = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(c5i);
        if (r1 != null) {
            jq.a("load, failed! error=", r1, c(), null);
        }
        c5i c5i3 = new c5i(ProcessResultCode.FAIL);
        if (Result.m105isFailureimpl(c5i)) {
            c5i = c5i3;
        }
        c5i c5i4 = (c5i) c5i;
        kg8.e(c(), "load, result=" + c5i4, null);
        Object obj2 = LongBgTaskQuotaManager.f13303a;
        LongBgTaskQuotaManager.d(context, c() + ".load");
        return c5i4;
    }

    public abstract ArrayList<u5i> h();

    public boolean i() {
        return false;
    }

    public int j() {
        return this.f;
    }

    public final int k() {
        return this.d.e();
    }

    public String l() {
        return this.d.g();
    }

    public abstract String m();

    public final int n() {
        qpi qpi = this.d.e;
        if (qpi != null) {
            return qpi.b;
        }
        return -1;
    }

    public c5i o() {
        return new c5i(ProcessResultCode.SUCCESS);
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [T, android.os.Handler] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.c5i p() {
        /*
            r7 = this;
            r7.q()
            r0 = 0
            kotlin.jvm.functions.Function0<java.lang.Boolean> r1 = r7.e
            r2 = 1
            if (r1 != 0) goto L_0x0013
            java.lang.String r1 = r7.c()
            java.lang.String r3 = "checkAllowContinue, allowContinueAction null, return"
            com.oplus.aiunit.vision.kg8.e(r1, r3, r0)
            goto L_0x0049
        L_0x0013:
            android.os.HandlerThread r1 = new android.os.HandlerThread
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "download_check_condition_"
            r3.<init>(r4)
            java.lang.String r4 = r7.m()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r4 = 4
            r1.<init>(r3, r4)
            r1.start()
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            android.os.Handler r4 = new android.os.Handler
            android.os.Looper r5 = r1.getLooper()
            com.oplus.aiunit.vision.z2d r6 = new com.oplus.aiunit.vision.z2d
            r6.<init>(r3, r1)
            r4.<init>(r5, r6)
            r3.element = r4
            r1 = 10000(0x2710, float:1.4013E-41)
            long r5 = (long) r1
            r4.sendEmptyMessageDelayed(r2, r5)
        L_0x0049:
            com.oplus.aiunit.vision.w4i r1 = new com.oplus.aiunit.vision.w4i
            java.util.ArrayList r3 = r7.h()
            java.lang.String r4 = r7.m()
            r1.<init>(r3, r4)
            r7.g = r1
            com.oplus.aiunit.vision.c5i r1 = r1.b()
            java.lang.String r3 = "processResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r3)
            boolean r3 = r1.b
            r4 = 0
            if (r3 == 0) goto L_0x00be
            int r3 = r7.k()
            r5 = -1
            if (r3 == r5) goto L_0x0070
            r3 = r2
            goto L_0x0071
        L_0x0070:
            r3 = r4
        L_0x0071:
            if (r3 == 0) goto L_0x0093
            java.lang.String r3 = r7.l()
            int r3 = r3.length()
            if (r3 <= 0) goto L_0x007e
            goto L_0x007f
        L_0x007e:
            r2 = r4
        L_0x007f:
            if (r2 == 0) goto L_0x0093
            java.lang.String r2 = r7.c()
            java.lang.String r3 = "onRemoteModelLoadFinish, set start refresh data flag"
            com.oplus.aiunit.vision.kg8.e(r2, r3, r0)
            android.content.Context r2 = r7.c
            java.lang.String r3 = r7.l()
            com.oplus.aiunit.vision.zn4.e(r2, r3, r4)
        L_0x0093:
            java.lang.String r2 = r7.c()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "onRemoteModelLoadFinish, set currentVersion "
            r3.<init>(r5)
            int r5 = r7.n()
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            com.oplus.aiunit.vision.kg8.e(r2, r3, r0)
            int r0 = r7.n()
            com.oplus.aiunit.vision.y1d r2 = r7.d
            r2.q(r0)
            r7.f()
            com.oplus.aiunit.vision.vn r0 = com.oplus.aiunit.vision.vn.INSTANCE
            r7.g(r0)
            goto L_0x00c7
        L_0x00be:
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r7.e(r1)
        L_0x00c7:
            r7.f9541a = r4
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.b3d.p():com.oplus.aiunit.vision.c5i");
    }

    public final String toString() {
        return c() + '[' + m() + ']';
    }

    public void q() {
    }
}
