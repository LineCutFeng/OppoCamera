package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaStoreDataHelper.kt */
/* loaded from: classes8.dex */
public final class hnc {
    public static qlc a(Context context, qlc qlc, Uri uri, fue fue) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(fue, "path");
        if (qlc == null || qlc.F() <= 0 || TextUtils.isEmpty(qlc.w())) {
            try {
                Cursor query = context.getContentResolver().query(uri, qwb.k0, null, null);
                Cursor cursor = query;
                if (cursor == null || cursor.getCount() <= 0 || !cursor.moveToNext()) {
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(query, null);
                } else {
                    qwb b = b(fue, cursor);
                    CloseableKt.closeFinally(query, null);
                    return b;
                }
            } catch (Exception e) {
                kg8.o("MediaStoreDataHelper", "getMediaItem", e);
            }
        }
        return qlc;
    }

    public static qwb b(fue fue, Cursor cursor) {
        qwb qwb;
        Uri uri = j45.f5743a;
        Intrinsics.checkNotNullParameter(fue, "path");
        MediaObject f = fue.f();
        qwb qwb2 = null;
        if (f instanceof qwb) {
            qwb = (qwb) f;
        } else {
            qwb = null;
        }
        if (qwb == null) {
            MediaObject g = j45.g(fue);
            if (g instanceof qwb) {
                qwb2 = (qwb) g;
            }
            qwb = qwb2;
        }
        if (qwb != null) {
            qwb.g = cursor.getInt(0);
            qwb.p = cursor.getString(1);
            qwb.o = cursor.getString(2);
            qwb.n = cursor.getLong(3);
            qwb.l = cursor.getLong(4);
            qwb.m = cursor.getLong(5);
            qwb.j = cursor.getString(6);
            qwb.q = cursor.getInt(7);
            qwb.r = cursor.getInt(8);
            qwb.k = cursor.getLong(9);
            qwb.x = cursor.getInt(10);
            qwb.y = cursor.getInt(11);
            qwb.j0 = 0;
        }
        return qwb;
    }
}
