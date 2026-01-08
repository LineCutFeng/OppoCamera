package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.fw7;
import com.oplus.gallery.foundation.networkaccess.db.DownloadDb;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* compiled from: DownloadSend.java */
/* loaded from: classes9.dex */
public final class vt5 extends kbd {
    public final /* synthetic */ String g;
    public final /* synthetic */ Map h = null;
    public final /* synthetic */ w48 i = null;
    public final /* synthetic */ u3j j;
    public final /* synthetic */ tt7 k;
    public final /* synthetic */ Context l;
    public final /* synthetic */ s6i m;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vt5(s6i s6i, String str, ot5 ot5, tt7 tt7, Context context, s6i s6i2) {
        super(s6i);
        this.g = str;
        this.j = ot5;
        this.k = tt7;
        this.l = context;
        this.m = s6i2;
    }

    @Override // com.oplus.aiunit.vision.hhd
    public final pyi b() {
        pyi pyi;
        pyi a2;
        pyi pyi2;
        Context context = this.l;
        w48 w48 = this.i;
        Map map = this.h;
        u3j u3j = this.j;
        String str = this.g;
        try {
            a2 = fhd.b().a(str, map, w48, new hb5(), new fw7());
            kg8.e("DownloadSend", "doTask, fileSizeResponseBean code=" + a2, null);
        } catch (Exception e) {
            kg8.o("DownloadSend", "doTask, Exception: " + f87.e(e.toString()), null);
            pyi = pyi.d(-1, e.getMessage());
        }
        if (a2.a() != 0) {
            pyi d = pyi.d(a2.a(), a2.b());
            kg8.o("DownloadSend", "doTask, get fileSizeResponseBean failed! response=" + d, null);
            u3j.a(d);
            return d;
        }
        fw7.a aVar = (fw7.a) a2.c();
        boolean z = aVar.f4305a;
        kg8.e("DownloadSend", "doTask, isHaveAcceptRanges=" + z, null);
        tt7 tt7 = this.k;
        if (z) {
            tt7 tt72 = new tt7(tt7.f() + ".tmp");
            DownloadDb downloadDb = ss5.a(context).f10053a;
            boolean c = c(aVar.b, (List) downloadDb.runInTransaction(new Callable(str, aVar, tt72) { // from class: com.oplus.aiunit.vision.qt5
                public final /* synthetic */ String b;
                public final /* synthetic */ fw7.a c;
                public final /* synthetic */ tt7 d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                /* JADX WARNING: Removed duplicated region for block: B:19:0x0071  */
                /* JADX WARNING: Removed duplicated region for block: B:20:0x0073  */
                /* JADX WARNING: Removed duplicated region for block: B:26:0x0089 A[LOOP:0: B:25:0x0087->B:26:0x0089, LOOP_END] */
                @Override // java.util.concurrent.Callable
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public final java.lang.Object call() {
                    /*
                        r14 = this;
                        com.oplus.gallery.foundation.networkaccess.db.DownloadDb r0 = com.oplus.gallery.foundation.networkaccess.db.DownloadDb.this
                        com.oplus.aiunit.vision.f8n r1 = r0.d()
                        java.lang.String r2 = r14.b
                        com.oplus.aiunit.vision.h8n r1 = r1.c(r2)
                        com.oplus.aiunit.vision.fw7$a r3 = r14.c
                        java.lang.String r4 = "DownloadSend"
                        r5 = 0
                        if (r1 == 0) goto L_0x003f
                        com.oplus.aiunit.vision.tt7 r14 = new com.oplus.aiunit.vision.tt7
                        java.lang.String r2 = r1.c
                        r14.<init>(r2)
                        boolean r2 = r14.e()
                        if (r2 == 0) goto L_0x0039
                        boolean r2 = r14.q()
                        if (r2 == 0) goto L_0x0039
                        long r6 = r1.d
                        long r2 = r3.b
                        int r2 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
                        if (r2 != 0) goto L_0x0039
                        com.oplus.aiunit.vision.at5 r14 = r0.c()
                        java.lang.String r2 = r1.c
                        java.util.ArrayList r14 = r14.d(r2)
                        goto L_0x0060
                    L_0x0039:
                        java.io.File r14 = r14.b
                        r14.deleteOnExit()
                        goto L_0x005f
                    L_0x003f:
                        com.oplus.aiunit.vision.h8n r1 = new com.oplus.aiunit.vision.h8n
                        r1.<init>()
                        r1.b = r2
                        com.oplus.aiunit.vision.tt7 r14 = r14.d
                        java.lang.String r14 = r14.f()
                        r1.c = r14
                        long r2 = r3.b
                        r1.d = r2
                        com.oplus.aiunit.vision.f8n r14 = r0.d()
                        long r2 = r14.a(r1)
                        java.lang.String r14 = "getDbData : UrlFileMapEntity.insertRowId:"
                        com.oplus.aiunit.vision.db1.a(r14, r2, r4, r5)
                    L_0x005f:
                        r14 = r5
                    L_0x0060:
                        if (r14 == 0) goto L_0x0068
                        int r2 = r14.size()
                        if (r2 != 0) goto L_0x00c7
                    L_0x0068:
                        long r2 = r1.d
                        r6 = 1048576(0x100000, double:5.180654E-318)
                        int r14 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                        if (r14 > 0) goto L_0x0073
                        r14 = 1
                        goto L_0x007d
                    L_0x0073:
                        r6 = 3145728(0x300000, double:1.554196E-317)
                        int r14 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                        if (r14 > 0) goto L_0x007c
                        r14 = 2
                        goto L_0x007d
                    L_0x007c:
                        r14 = 3
                    L_0x007d:
                        com.oplus.aiunit.vision.at5 r2 = r0.c()
                        java.lang.String r3 = r1.c
                        r2.c(r3)
                        r2 = 0
                    L_0x0087:
                        if (r2 >= r14) goto L_0x00bd
                        com.oplus.aiunit.vision.ct5 r3 = new com.oplus.aiunit.vision.ct5
                        r3.<init>()
                        java.lang.String r6 = r1.c
                        r3.b = r6
                        long r6 = (long) r2
                        r3.c = r6
                        long r8 = r1.d
                        long r10 = (long) r14
                        long r12 = r8 + r10
                        long r12 = r12 / r10
                        long r6 = r6 * r12
                        r3.d = r6
                        int r2 = r2 + 1
                        long r6 = (long) r2
                        long r12 = r12 * r6
                        long r6 = java.lang.Math.min(r12, r8)
                        r8 = 1
                        long r6 = r6 - r8
                        r3.e = r6
                        r6 = 0
                        r3.f = r6
                        com.oplus.aiunit.vision.at5 r6 = r0.c()
                        long r6 = r6.a(r3)
                        java.lang.String r3 = "getDbData : UrlFileMapEntity.insertRowId2:"
                        com.oplus.aiunit.vision.db1.a(r3, r6, r4, r5)
                        goto L_0x0087
                    L_0x00bd:
                        com.oplus.aiunit.vision.at5 r14 = r0.c()
                        java.lang.String r0 = r1.c
                        java.util.ArrayList r14 = r14.d(r0)
                    L_0x00c7:
                        return r14
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qt5.call():java.lang.Object");
                }
            }), new ut5(this));
            if (c) {
                pyi2 = pyi.d(-1, "");
            } else {
                pyi d2 = pyi.d(0, "");
                DownloadDb downloadDb2 = ss5.a(context).f10053a;
                downloadDb2.runInTransaction(new rt5(0, downloadDb2, str, tt72));
                if (tt7.e() && tt7.q()) {
                    boolean d3 = tt7.d();
                    kg8.e("DownloadSend", "doTask, downloadFile exist, delete result=" + d3, null);
                }
                boolean renameTo = tt72.b.renameTo(tt7.b);
                kg8.e("DownloadSend", "doTask, rename result=" + renameTo, null);
                if (renameTo) {
                    d2.f(tt7);
                } else {
                    d2.f(tt72);
                }
                pyi2 = d2;
            }
            kg8.e("DownloadSend", "doTask, haveError=" + c + ", response=" + pyi2, null);
            pyi = pyi2;
        } else {
            pyi = fhd.b().a(str, map, w48, new hb5(), new cw7(tt7, this.m));
        }
        if (u3j == null) {
            return pyi;
        }
        kg8.e("DownloadSend", "doTask, finish onResult, response=" + pyi, null);
        u3j.a(pyi);
        return pyi;
    }
}
