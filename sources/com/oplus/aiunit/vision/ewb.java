package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: LocalMediaDataHelper.kt */
/* loaded from: classes8.dex */
public final class ewb extends Lambda implements Function1<List<? extends String>, List<? extends String>> {
    final /* synthetic */ Map<Integer, qlc> $mediaItemsMap;
    final /* synthetic */ Map<Integer, fue> $queryPathsMap;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ewb(Map<Integer, fue> map, Map<Integer, qlc> map2) {
        super(1);
        this.$queryPathsMap = map;
        this.$mediaItemsMap = map2;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ List<? extends String> invoke(List<? extends String> list) {
        return invoke((List<String>) list);
    }

    /* JADX INFO: finally extract failed */
    public final List<String> invoke(List<String> list) {
        Unit unit;
        Intrinsics.checkNotNullParameter(list, "it");
        String[] h0 = qwb.h0();
        Intrinsics.checkNotNullExpressionValue(h0, "getProjection(...)");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.f = h0;
        aVar.g = m65.G(list.size(), "_id");
        aVar.h = (String[]) list.toArray(new String[0]);
        aVar.m = new e93();
        Cursor cursor = (Cursor) qci.a(aVar);
        if (cursor != null) {
            Cursor cursor2 = cursor;
            Map<Integer, fue> map = this.$queryPathsMap;
            Map<Integer, qlc> map2 = this.$mediaItemsMap;
            try {
                Cursor cursor3 = cursor2;
                while (cursor3.moveToNext()) {
                    int i = cursor3.getInt(RangesKt.coerceAtLeast(cursor3.getColumnIndex("_id"), 0));
                    qwb j0 = qwb.j0(map.get(Integer.valueOf(i)), cursor3);
                    if (j0.g0()) {
                        map2.put(Integer.valueOf(i), j0);
                    } else {
                        kg8.o("LocalMediaDataHelper", "[collectMediaItemsByBatch] checkMediaType fail after loadOrUpdateItem", null);
                        map2.put(Integer.valueOf(i), null);
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor2, null);
                unit = Unit.INSTANCE;
            } finally {
                try {
                    throw th;
                } catch (Throwable th) {
                }
            }
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.o("LocalMediaDataHelper", "[collectMediaItemsByBatch] cursor is null !", null);
        }
        return CollectionsKt.emptyList();
    }
}
