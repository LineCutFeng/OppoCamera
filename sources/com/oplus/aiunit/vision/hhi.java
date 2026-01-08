package com.oplus.aiunit.vision;

import android.database.MatrixCursor;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RecommendSuggestionCacheQuery.kt */
/* loaded from: classes9.dex */
public final class hhi implements o9i {
    public static final String[] b = {amj.R};

    /* renamed from: a  reason: collision with root package name */
    public final vgi f5080a;

    public hhi(vgi vgi) {
        Intrinsics.checkNotNullParameter(vgi, "recommendCache");
        this.f5080a = vgi;
    }

    @Override // com.oplus.aiunit.vision.o9i
    public final MatrixCursor a() {
        int i;
        MatrixCursor matrixCursor = new MatrixCursor(b);
        boolean z = true;
        Object[] objArr = new Object[1];
        if (this.f5080a.f11254a == null) {
            z = false;
        }
        if (z) {
            i = amj.t0;
        } else {
            Uri uri = amj.f1993a;
            i = 0;
        }
        objArr[0] = Integer.valueOf(i);
        matrixCursor.addRow(objArr);
        return matrixCursor;
    }
}
