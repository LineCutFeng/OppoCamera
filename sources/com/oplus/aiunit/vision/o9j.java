package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SafeBoxDataHelper.kt */
/* loaded from: classes8.dex */
public final class o9j extends Lambda implements Function1<List<? extends Long>, List<? extends Long>> {
    final /* synthetic */ List<Integer> $galleryIds;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public o9j(List<Integer> list) {
        super(1);
        this.$galleryIds = list;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ List<? extends Long> invoke(List<? extends Long> list) {
        return invoke((List<Long>) list);
    }

    public final List<Long> invoke(List<Long> list) {
        Intrinsics.checkNotNullParameter(list, "batchCShotIds");
        l9j.f6673a.getClass();
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = new String[]{"_id"};
        aVar.g = m65.G(list.size(), "cshot_id");
        aVar.h = m65.C(list);
        aVar.m = new e93();
        Cursor cursor = (Cursor) aVar.b().a();
        if (cursor != null) {
            Cursor cursor2 = cursor;
            List<Integer> list2 = this.$galleryIds;
            try {
                Cursor cursor3 = cursor2;
                if (cursor3.getCount() > 0) {
                    int columnIndex = cursor3.getColumnIndex("_id");
                    kg8.b("SafeBoxDataHelper", 3, "retrieveMediaIdsFromCShotIds, cursor.count: " + cursor3.getCount());
                    while (cursor3.moveToNext()) {
                        int i = cursor3.getInt(columnIndex);
                        if (!list2.contains(Integer.valueOf(i))) {
                            list2.add(Integer.valueOf(i));
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
                th = null;
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
        return CollectionsKt.emptyList();
    }
}
