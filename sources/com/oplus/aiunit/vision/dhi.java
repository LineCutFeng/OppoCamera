package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.MatrixCursor;
import com.oplus.aiunit.vision.utc;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecommendMemoriesQuery.kt */
/* loaded from: classes9.dex */
public final class dhi implements o9i {
    public static final String[] c = {amj.L, amj.P, amj.M, amj.K, amj.N, amj.h0};

    /* renamed from: a  reason: collision with root package name */
    public final boolean f3277a;
    public final vgi b;

    public dhi(boolean z, vgi vgi) {
        Intrinsics.checkNotNullParameter(vgi, "recommendCache");
        this.f3277a = z;
        this.b = vgi;
    }

    @Override // com.oplus.aiunit.vision.o9i
    public final MatrixCursor a() {
        boolean z;
        boolean z2 = this.f3277a;
        vgi vgi = this.b;
        if (!z2) {
            MatrixCursor matrixCursor = vgi.h;
            if (matrixCursor != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return vgi.a(matrixCursor);
            }
        }
        qi8.d("RecommendMemoriesQuery");
        long currentTimeMillis = System.currentTimeMillis();
        MatrixCursor matrixCursor2 = new MatrixCursor(c);
        long currentTimeMillis2 = System.currentTimeMillis();
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        ArrayList<utc.b> i = utc.i(context);
        if (bi8.d0()) {
            StringBuilder sb = new StringBuilder("[query] loadAllMemoriesEntries costTime:");
            kg8 kg8 = kg8.f6299a;
            n4c.a(currentTimeMillis2, sb, "Search.RecommendMemoriesQuery");
        }
        Iterator<utc.b> it = i.iterator();
        while (it.hasNext()) {
            utc.b next = it.next();
            int i2 = next.f10973a;
            String str = next.b;
            Intrinsics.checkNotNullExpressionValue(str, "mMemoriesName");
            Integer valueOf = Integer.valueOf(next.h);
            Integer valueOf2 = Integer.valueOf(i2);
            Integer valueOf3 = Integer.valueOf(next.e);
            String str2 = next.d;
            Intrinsics.checkNotNullExpressionValue(str2, "mSubTitle");
            matrixCursor2.addRow(new Object[]{str, valueOf, valueOf2, valueOf3, str2, Integer.valueOf(i2)});
        }
        vgi.h = vgi.b(matrixCursor2, vgi.h);
        matrixCursor2.moveToPosition(-1);
        if (bi8.d0()) {
            StringBuilder sb2 = new StringBuilder("[query] costTime:");
            kg8 kg82 = kg8.f6299a;
            n4c.a(currentTimeMillis, sb2, "Search.RecommendMemoriesQuery");
        }
        qi8.g();
        return matrixCursor2;
    }
}
