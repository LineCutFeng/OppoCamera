package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.dataloading.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.Flow;

/* compiled from: RsaUtil.java */
/* loaded from: classes.dex */
public class e7j {
    public static float a(float f) {
        if (f > 0.0f) {
            return f;
        }
        return -f;
    }

    public static final Flow b(j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        return (Flow) jVar.r().b.getValue();
    }

    public static final Flow c(j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        return (Flow) jVar.r().e.getValue();
    }

    public static final asf d(j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        ij5 value = jVar.e.getValue();
        if (value != null) {
            return value.b;
        }
        return null;
    }

    public static final String e(j jVar) {
        String str;
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        PhotoItemViewData f = f(jVar);
        if (f == null || (str = f.c) == null) {
            return "";
        }
        return str;
    }

    public static final PhotoItemViewData f(j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        jj5 value = jVar.f.getValue();
        if (value != null) {
            return value.b;
        }
        return null;
    }

    public static final int g(j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        PhotoItemViewData f = f(jVar);
        if (f != null) {
            return f.b;
        }
        return -1;
    }

    public static String h(String str) {
        return bse.d(str);
    }

    public static final v2h i(j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        lj5 value = jVar.g.getValue();
        if (value != null) {
            return value.c;
        }
        return null;
    }

    public static final int j(j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        v2h i = i(jVar);
        if (i != null) {
            return RangesKt.coerceAtLeast(i.f11076a.b, 0);
        }
        return 0;
    }
}
