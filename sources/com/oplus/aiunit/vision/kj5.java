package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DiffedPhotoItemViewData.kt */
@SourceDebugExtension({"SMAP\nDiffedPhotoItemViewData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiffedPhotoItemViewData.kt\ncom/oplus/gallery/photo_page/viewmodel/dataloading/DiffedPhotoItemViewDataKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1#2:69\n*E\n"})
/* loaded from: classes7.dex */
public final class kj5 {
    public static final boolean b(jj5 jj5) {
        boolean z;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(jj5, "<this>");
        PhotoItemViewData photoItemViewData = jj5.f5920a;
        if (photoItemViewData == null || (str2 = photoItemViewData.h) == null || !t0d.j(str2)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            PhotoItemViewData photoItemViewData2 = jj5.b;
            if (photoItemViewData2 != null) {
                str = photoItemViewData2.h;
            } else {
                str = null;
            }
            if (t0d.j(str)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean c(jj5 jj5) {
        boolean z;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(jj5, "<this>");
        PhotoItemViewData photoItemViewData = jj5.f5920a;
        if (photoItemViewData == null || (str2 = photoItemViewData.h) == null || !t0d.n(str2)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            PhotoItemViewData photoItemViewData2 = jj5.b;
            if (photoItemViewData2 != null) {
                str = photoItemViewData2.h;
            } else {
                str = null;
            }
            if (t0d.n(str)) {
                return true;
            }
        }
        return false;
    }

    public synchronized gho a(Context context) {
        pgo pgo;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        if (pgo.j == null) {
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            pgo.j = new pgo(applicationContext);
        }
        pgo pgo2 = pgo.j;
        Intrinsics.checkNotNull(pgo2);
        if (!pgo2.d()) {
            pgo pgo3 = pgo.j;
            Intrinsics.checkNotNull(pgo3);
            synchronized (pgo3) {
                z = pgo3.h;
            }
            if (z) {
                Context applicationContext2 = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                pgo pgo4 = new pgo(applicationContext2);
                pgo.j = pgo4;
                Intrinsics.checkNotNull(pgo4);
                pgo4.d();
            }
        }
        pgo = pgo.j;
        Intrinsics.checkNotNull(pgo);
        return new gho(pgo);
    }
}
