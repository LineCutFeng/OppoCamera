package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ResponseFilterUtil.kt */
/* loaded from: classes7.dex */
public final class uyi {

    /* compiled from: ResponseFilterUtil.kt */
    /* loaded from: classes7.dex */
    public static final class a extends Lambda implements Function1<xt0, Boolean> {
        final /* synthetic */ List<Integer> $ids;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List<Integer> list) {
            super(1);
            this.$ids = list;
        }

        public final Boolean invoke(xt0 xt0) {
            Intrinsics.checkNotNullParameter(xt0, "it");
            return Boolean.valueOf(!this.$ids.contains(Integer.valueOf(xt0.f12256a)));
        }
    }

    @JvmStatic
    public static final void a(ev1<? extends xt0, ? extends dv1> ev1, String str) {
        Cursor cursor;
        Object obj;
        Intrinsics.checkNotNullParameter(ev1, "response");
        Intrinsics.checkNotNullParameter(str, "filterSql");
        long currentTimeMillis = System.currentTimeMillis();
        if (ev1.e == null) {
            yzb.h("ResponseFilterUtil", "[filterBySql] SqliteAbility should not be null.");
            return;
        }
        yzb.a("ResponseFilterUtil", "[filterBySql] filterSql: " + str);
        pma pma = ev1.e;
        Boolean bool = null;
        if (pma != null) {
            cursor = pma.a(str);
        } else {
            cursor = null;
        }
        try {
            Result.Companion companion = Result.Companion;
            if (cursor != null) {
                Cursor cursor2 = cursor;
                Cursor cursor3 = cursor2;
                int columnIndex = cursor.getColumnIndex("_id");
                ArrayList arrayList = new ArrayList();
                while (cursor.moveToNext()) {
                    arrayList.add(Integer.valueOf(cursor.getInt(columnIndex)));
                }
                Boolean valueOf = Boolean.valueOf(ev1.d.removeIf(new tyi(new a(arrayList), 0)));
                CloseableKt.closeFinally(cursor2, null);
                bool = valueOf;
            }
            obj = Result.m99constructorimpl(bool);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r9 = Result.m102exceptionOrNullimpl(obj);
        if (r9 != null) {
            yzb.c("ResponseFilterUtil", "[filterBySql] failed.", r9);
        }
        yzb.a("ResponseFilterUtil", "[filterBySql] " + str + ", " + yzb.f(currentTimeMillis));
    }
}
