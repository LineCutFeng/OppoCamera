package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SeniorSelectDBOperation.kt */
/* loaded from: classes9.dex */
public final class nxj extends mz1<String> {
    public final /* synthetic */ List<String> d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Map<String, Float> f;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nxj(int i, HashMap hashMap, ArrayList arrayList) {
        super(arrayList, 999);
        this.d = arrayList;
        this.e = i;
        this.f = hashMap;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<java.lang.String>] */
    @Override // com.oplus.aiunit.vision.mz1
    public final List<String> b(List<? extends String> list) {
        Intrinsics.checkNotNullParameter(list, "items");
        StringBuilder sb = new StringBuilder("ssa_quality_score IS NOT NULL AND ");
        List<String> list2 = this.d;
        sb.append(m65.G(list2.size(), "_data"));
        String sb2 = sb.toString();
        String[] C = m65.C(list2);
        int i = this.e;
        if (i >= 0) {
            sb2 = eq.a(sb2, " AND ssa_quality_score_version >= ?");
            C = (String[]) Arrays.copyOf(C, C.length + 1);
            C[C.length - 1] = String.valueOf(i);
        }
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 24;
        aVar.f = new String[]{"_data", "ssa_quality_score"};
        aVar.g = sb2;
        aVar.h = C;
        aVar.m = new e93();
        Cursor cursor = (Cursor) aVar.b().a();
        if (cursor != null) {
            Cursor cursor2 = cursor;
            Map<String, Float> map = this.f;
            try {
                Cursor cursor3 = cursor2;
                if (cursor3.getCount() > 0) {
                    int columnIndex = cursor3.getColumnIndex("_data");
                    int columnIndex2 = cursor3.getColumnIndex("ssa_quality_score");
                    while (cursor3.moveToNext()) {
                        String string = cursor3.getString(columnIndex);
                        float f = cursor3.getFloat(columnIndex2);
                        if (!map.containsKey(string)) {
                            Float valueOf = Float.valueOf(f);
                            Intrinsics.checkNotNull(string);
                            map.put(string, valueOf);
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
