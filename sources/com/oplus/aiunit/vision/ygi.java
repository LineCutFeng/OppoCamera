package com.oplus.aiunit.vision;

import android.database.MatrixCursor;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecommendFestivalQuery.kt */
/* loaded from: classes9.dex */
public final class ygi implements o9i {
    public static final String[] c = {amj.L, amj.P, amj.K, amj.S, amj.g0};

    /* renamed from: a  reason: collision with root package name */
    public final boolean f12552a;
    public final vgi b;

    public ygi(boolean z, vgi vgi) {
        Intrinsics.checkNotNullParameter(vgi, "recommendCache");
        this.f12552a = z;
        this.b = vgi;
    }

    @Override // com.oplus.aiunit.vision.o9i
    public final MatrixCursor a() {
        MatrixCursor matrixCursor;
        boolean z;
        try {
            qi8.d("RecommendFestivalQuery");
            boolean z2 = this.f12552a;
            vgi vgi = this.b;
            if (!z2) {
                MatrixCursor matrixCursor2 = vgi.c;
                if (matrixCursor2 != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    matrixCursor = vgi.a(matrixCursor2);
                    return matrixCursor;
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            ArrayList h = k25.h();
            if (bi8.d0()) {
                StringBuilder sb = new StringBuilder("[query] queryFestivalsFromLocalMedia costTime:");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                kg8.F("Search.RecommendFestivalQuery", sb.toString());
            }
            MatrixCursor matrixCursor3 = new MatrixCursor(c);
            if (h.isEmpty()) {
                kg8.e("Search.RecommendFestivalQuery", "[query] festivalEntries isEmpty!", null);
                return matrixCursor3;
            }
            Iterator it = h.iterator();
            while (it.hasNext()) {
                mt7 mt7 = (mt7) it.next();
                tw4 tw4 = mt7.f7324a;
                if (tw4 != null) {
                    matrixCursor3.addRow(new Object[]{mt7.c, Integer.valueOf(tw4.f5943a), Integer.valueOf(mt7.b), Integer.valueOf(tw4.c), Integer.valueOf(tw4.b)});
                }
            }
            vgi.c = vgi.b(matrixCursor3, vgi.c);
            matrixCursor3.moveToPosition(-1);
            if (bi8.d0()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("[query] costTime:");
                kg8 kg82 = kg8.f6299a;
                sb2.append(System.currentTimeMillis() - currentTimeMillis);
                kg8.F("Search.RecommendFestivalQuery", sb2.toString());
            }
            matrixCursor = matrixCursor3;
            return matrixCursor;
        } finally {
            qi8.g();
        }
    }
}
