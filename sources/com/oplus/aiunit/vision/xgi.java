package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.MatrixCursor;
import com.oplus.aiunit.vision.r0m;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* compiled from: RecommendCacheManager.kt */
/* loaded from: classes9.dex */
public final class xgi {

    /* renamed from: a  reason: collision with root package name */
    public final Context f12112a;
    public final hw8 b;
    public final vjb c;
    public final vgi d = new vgi();
    public Job e;

    /* compiled from: RecommendCacheManager.kt */
    /* loaded from: classes9.dex */
    public static final class a implements r0m.b<Void> {

        /* renamed from: a  reason: collision with root package name */
        public final int f12113a;
        public final aai b = null;
        public final vgi c;
        public final hw8 d;
        public final vjb e;

        public a(int i, vgi vgi, hw8 hw8, vjb vjb) {
            Intrinsics.checkNotNullParameter(vgi, "recommendCache");
            Intrinsics.checkNotNullParameter(hw8, "geoCacheService");
            Intrinsics.checkNotNullParameter(vjb, "labelSelector");
            this.f12113a = i;
            this.c = vgi;
            this.d = hw8;
            this.e = vjb;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.r0m.b
        public final Void a(r0m.c cVar) {
            MatrixCursor matrixCursor;
            MatrixCursor matrixCursor2;
            MatrixCursor matrixCursor3;
            MatrixCursor matrixCursor4;
            MatrixCursor matrixCursor5;
            MatrixCursor matrixCursor6;
            MatrixCursor matrixCursor7;
            MatrixCursor matrixCursor8;
            MatrixCursor matrixCursor9;
            if (!b(cVar)) {
                vgi vgi = this.c;
                aai aai = this.b;
                if (aai != null) {
                    hhi hhi = new hhi(vgi);
                    Intrinsics.checkNotNullParameter(hhi, "querySpec");
                    matrixCursor = hhi.a();
                } else {
                    matrixCursor = null;
                }
                yfa.a(matrixCursor);
                int i = this.f12113a;
                if ((i & 1) != 0 && !b(cVar)) {
                    if (aai != null) {
                        ghi ghi = new ghi(true, vgi);
                        Intrinsics.checkNotNullParameter(ghi, "querySpec");
                        matrixCursor6 = ghi.a();
                    } else {
                        matrixCursor6 = null;
                    }
                    yfa.a(matrixCursor6);
                    if (aai != null) {
                        ihi ihi = new ihi(true, vgi);
                        Intrinsics.checkNotNullParameter(ihi, "querySpec");
                        matrixCursor7 = ihi.a();
                    } else {
                        matrixCursor7 = null;
                    }
                    yfa.a(matrixCursor7);
                    if (aai != null) {
                        ehi ehi = new ehi(true, vgi);
                        Intrinsics.checkNotNullParameter(ehi, "querySpec");
                        matrixCursor8 = ehi.a();
                    } else {
                        matrixCursor8 = null;
                    }
                    yfa.a(matrixCursor8);
                    if (aai != null) {
                        ygi ygi = new ygi(true, vgi);
                        Intrinsics.checkNotNullParameter(ygi, "querySpec");
                        matrixCursor9 = ygi.a();
                    } else {
                        matrixCursor9 = null;
                    }
                    yfa.a(matrixCursor9);
                }
                if ((i & 16) != 0 && !b(cVar)) {
                    if (aai != null) {
                        chi chi = new chi(true, vgi, this.d);
                        Intrinsics.checkNotNullParameter(chi, "querySpec");
                        matrixCursor5 = chi.a();
                    } else {
                        matrixCursor5 = null;
                    }
                    yfa.a(matrixCursor5);
                }
                if ((i & 8) != 0 && !b(cVar)) {
                    if (aai != null) {
                        fhi fhi = new fhi(true, vgi);
                        Intrinsics.checkNotNullParameter(fhi, "querySpec");
                        matrixCursor4 = fhi.a();
                    } else {
                        matrixCursor4 = null;
                    }
                    yfa.a(matrixCursor4);
                }
                if ((i & 2) != 0 && !b(cVar)) {
                    if (aai != null) {
                        zgi zgi = new zgi(true, vgi, this.e);
                        Intrinsics.checkNotNullParameter(zgi, "querySpec");
                        matrixCursor3 = zgi.a();
                    } else {
                        matrixCursor3 = null;
                    }
                    yfa.a(matrixCursor3);
                }
                if ((i & 32) != 0 && !b(cVar)) {
                    if (aai != null) {
                        dhi dhi = new dhi(true, vgi);
                        Intrinsics.checkNotNullParameter(dhi, "querySpec");
                        matrixCursor2 = dhi.a();
                    } else {
                        matrixCursor2 = null;
                    }
                    yfa.a(matrixCursor2);
                }
            }
            return null;
        }

        public final boolean b(r0m.c cVar) {
            if (cVar != null) {
                return cVar.isCancelled();
            }
            return false;
        }
    }

    public xgi(Context context, hw8 hw8, vjb vjb) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hw8, "geoCacheService");
        Intrinsics.checkNotNullParameter(vjb, "labelSelector");
        this.f12112a = context;
        this.b = hw8;
        this.c = vjb;
    }
}
