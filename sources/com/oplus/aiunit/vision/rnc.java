package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import androidx.annotation.VisibleForTesting;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.goc;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MediaStoreRescanTask.kt */
/* loaded from: classes9.dex */
public final class rnc {

    /* renamed from: a  reason: collision with root package name */
    public final goc.a f9548a = new goc.a();

    @VisibleForTesting
    public static long a() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return r8j.e(context, null, "last_max_date_added_time", 0);
    }

    @VisibleForTesting
    public static enc b() {
        Object obj;
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            ebi.a aVar = new ebi.a();
            aVar.f6623a = 3;
            aVar.b = 0;
            aVar.f = new String[]{"count(_id)", "max(date_added)"};
            aVar.m = new e93();
            Cursor cursor = (Cursor) new ebi(aVar).a();
            if (cursor != null) {
                Intrinsics.checkNotNull(cursor);
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                if (cursor3.moveToNext()) {
                    int i = cursor3.getInt(0);
                    long j = cursor3.getLong(1);
                    kg8.e("MediaStoreRescanTask", "getMediaStoreAnchor count = " + i + ", maxDateAdded = " + goc.a(j), null);
                    enc enc = new enc(i, j);
                    CloseableKt.closeFinally(cursor2, null);
                    return enc;
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.o("MediaStoreRescanTask", "getMediaStoreAnchor, cursor = null", null);
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.o("MediaStoreRescanTask", "getMediaStoreAnchor failed.", r1);
        }
        return null;
    }

    public static void c() {
        enc b = b();
        if (b != null) {
            long j = b.b;
            if (j == 0) {
                j = System.currentTimeMillis() / ((long) 1000);
            }
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            r8j.k(context, null, "last_max_date_added_time", j);
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            int i = b.f3773a;
            r8j.j(context2, null, "last_media_count", i);
            kg8.e("MediaStoreRescanTask", "setAnchorInfo, count = " + i + ", maxDateAdd = " + goc.a(j), null);
        }
    }
}
