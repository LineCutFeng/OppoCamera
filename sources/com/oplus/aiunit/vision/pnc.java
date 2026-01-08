package com.oplus.aiunit.vision;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.oplus.aiunit.vision.bw7;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.gallery.standard_lib.file.utils.a;

/* compiled from: MediaStoreMoveFileHelper.java */
/* loaded from: classes9.dex */
public final class pnc {
    public static bw7 a(bri bri) {
        bw7.a aVar = new bw7.a();
        aVar.c = 2;
        aVar.f2553a = false;
        aVar.b = null;
        aVar.d = bri.b;
        return new bw7(aVar);
    }

    public static boolean b(bri bri) {
        String f = bri.f2484a.f();
        String a2 = bri.a();
        String q = a.q(f);
        String q2 = a.q(a2);
        if (TextUtils.isEmpty(q) || TextUtils.isEmpty(q2)) {
            return false;
        }
        return q.equals(q2);
    }

    public static bw7 c(Context context, bri bri, boolean z) {
        e8i e8i;
        kg8.e("MediaStoreMoveFileHelper", "[nonPrivateToPublicFileDir]", null);
        bld bld = new bld();
        Uri m = wnc.m(context, bri);
        tt7 tt7 = bri.f2484a;
        tt7 tt72 = bri.b;
        ContentValues contentValues = bri.e;
        Boolean bool = bri.c;
        boolean z2 = bri.f;
        boolean z3 = bri.g;
        if (z) {
            e8i = e8i.DOWNLOAD;
        } else {
            e8i = e8i.DOCUMENTS;
        }
        return bld.a(context, tt7, m, tt72, contentValues, bool, z2, z3, e8i);
    }

    public static bw7 d(Context context, bri bri) {
        Long asLong;
        if (!z7j.c()) {
            return a(bri);
        }
        tt7 tt7 = bri.f2484a;
        tt7 tt72 = bri.b;
        if (!pv7.y(tt7, tt72)) {
            return a(bri);
        }
        ContentValues contentValues = bri.e;
        if (!(contentValues == null || (asLong = contentValues.getAsLong(GalleryOpenProvider.COLUMN_ITEM_MODIFIED)) == null)) {
            tt72.y(asLong.longValue() * 1000);
        }
        String a2 = bri.a();
        Boolean bool = bri.c;
        Uri uri = null;
        Uri i = wnc.i(context, a2, null, bool.booleanValue());
        if (i == null || ContentUris.parseId(i) <= 0) {
            i = null;
        }
        Uri i2 = wnc.i(context, tt7.f(), null, bool.booleanValue());
        if (i2 != null) {
            try {
                context.getContentResolver().delete(i2, null, null);
            } catch (Exception e) {
                kg8.o("MediaStoreMoveFileHelper", "processMediaRecordDeleteFailed, e:", e);
            }
        }
        if (i == null) {
            Uri d = wnc.d(bri.a(), bool.booleanValue());
            if (d != null) {
                try {
                    uri = context.getContentResolver().insert(d, contentValues);
                } catch (Exception e2) {
                    kg8.o("MediaStoreMoveFileHelper", "processMediaRecordInsertFailed, e:", e2);
                }
            }
            i = uri;
        }
        if (!tt72.e() || i == null) {
            return a(bri);
        }
        bw7.a aVar = new bw7.a();
        aVar.c = 2;
        aVar.f2553a = true;
        aVar.b = i;
        aVar.d = tt72;
        return new bw7(aVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0141  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0152  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0154  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.oplus.aiunit.vision.bw7 e(android.content.Context r17, com.oplus.aiunit.vision.bri r18) {
        /*
        // Method dump skipped, instructions count: 841
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pnc.e(android.content.Context, com.oplus.aiunit.vision.bri):com.oplus.aiunit.vision.bw7");
    }
}
