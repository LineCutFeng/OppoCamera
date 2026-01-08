package com.oplus.aiunit.vision;

import android.database.MatrixCursor;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecommendRecentlyAddedQuery.kt */
/* loaded from: classes9.dex */
public final class ghi implements o9i {
    public static final String[] c = {amj.L, amj.P, amj.O, amj.g0};

    /* renamed from: a  reason: collision with root package name */
    public final boolean f4589a;
    public final vgi b;

    public ghi(boolean z, vgi vgi) {
        Intrinsics.checkNotNullParameter(vgi, "recommendCache");
        this.f4589a = z;
        this.b = vgi;
    }

    @Override // com.oplus.aiunit.vision.o9i
    public final MatrixCursor a() {
        boolean z;
        boolean z2 = this.f4589a;
        vgi vgi = this.b;
        if (!z2) {
            MatrixCursor matrixCursor = vgi.g;
            if (matrixCursor != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return vgi.a(matrixCursor);
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        MatrixCursor matrixCursor2 = new MatrixCursor(c);
        long currentTimeMillis2 = System.currentTimeMillis();
        if (zt4.f13129a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        ArrayList i = k25.i();
        if (bi8.d0()) {
            n4c.a(currentTimeMillis2, new StringBuilder("[query] queryMediaIdEntryByRecentlyAdded costTime:"), "Search.RecommendRecentlyAddedQuery");
        }
        if (true ^ i.isEmpty()) {
            CollectionsKt.sort(i);
            Iterator it = i.iterator();
            while (it.hasNext()) {
                jlc jlc = (jlc) it.next();
                if (jlc != null) {
                    matrixCursor2.addRow(new Object[]{rfb.f9448a, Integer.valueOf(jlc.f5943a), Long.valueOf(jlc.d), Integer.valueOf(jlc.b)});
                }
            }
        }
        vgi.g = vgi.b(matrixCursor2, vgi.g);
        matrixCursor2.moveToPosition(-1);
        if (bi8.d0()) {
            n4c.a(currentTimeMillis, new StringBuilder("[query] costTime:"), "Search.RecommendRecentlyAddedQuery");
        }
        return matrixCursor2;
    }
}
