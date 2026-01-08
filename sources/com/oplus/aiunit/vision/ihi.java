package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.MatrixCursor;
import com.oplus.gallery.framework.datatmp.R$string;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecommendYearQuery.kt */
/* loaded from: classes9.dex */
public final class ihi implements o9i {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f5504a;
    public final vgi b;

    public ihi(boolean z, vgi vgi) {
        Intrinsics.checkNotNullParameter(vgi, "recommendCache");
        this.f5504a = z;
        this.b = vgi;
    }

    public static boolean c(long j, MatrixCursor matrixCursor) {
        if (matrixCursor.getCount() <= 0) {
            yfa.a(matrixCursor);
            return false;
        } else if (!bi8.d0()) {
            return true;
        } else {
            StringBuilder sb = new StringBuilder("[isCursorHaveData] costTime:");
            kg8 kg8 = kg8.f6299a;
            n4c.a(j, sb, "Search.RecommendYearQuery");
            return true;
        }
    }

    @Override // com.oplus.aiunit.vision.o9i
    public final MatrixCursor a() {
        boolean z;
        if (!this.f5504a) {
            MatrixCursor matrixCursor = this.b.f11254a;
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
        int i = Calendar.getInstance().get(1);
        int i2 = i - 1;
        int i3 = i - 2;
        String str = rfb.f9448a;
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String string = context.getResources().getString(R$string.model_search_recommend_keyword_last_year);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        MatrixCursor b = b(i2, string);
        if (c(currentTimeMillis, b)) {
            return b;
        }
        Context context2 = zt4.f13129a;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context2 = null;
        }
        String string2 = context2.getResources().getString(R$string.model_search_recommend_keyword_previous_year);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        MatrixCursor b2 = b(i3, string2);
        if (c(currentTimeMillis, b2)) {
            return b2;
        }
        Context context3 = zt4.f13129a;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        String string3 = context3.getResources().getString(R$string.model_search_recommend_keyword_this_year);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        MatrixCursor b3 = b(i, string3);
        if (c(currentTimeMillis, b3)) {
            return b3;
        }
        return null;
    }

    public final MatrixCursor b(int i, String str) {
        try {
            qi8.d("RecommendYearQuery");
            MatrixCursor matrixCursor = new MatrixCursor(ygi.c);
            long currentTimeMillis = System.currentTimeMillis();
            tw4 g = k25.g(i);
            if (bi8.d0()) {
                StringBuilder sb = new StringBuilder("[getRecommendYearCursor] costTime:");
                kg8 kg8 = kg8.f6299a;
                sb.append(System.currentTimeMillis() - currentTimeMillis);
                kg8.F("Search.RecommendYearQuery", sb.toString());
            }
            if (g.h > 0) {
                matrixCursor.addRow(new Object[]{str, Integer.valueOf(g.f5943a), Integer.valueOf(g.h), Integer.valueOf(g.c), Integer.valueOf(g.b)});
                vgi vgi = this.b;
                vgi.f11254a = vgi.b(matrixCursor, vgi.f11254a);
                matrixCursor.moveToPosition(-1);
            }
            return matrixCursor;
        } finally {
            qi8.g();
        }
    }
}
