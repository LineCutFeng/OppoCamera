package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.ebi;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SeniorMediaDBOperation.kt */
/* loaded from: classes8.dex */
public final class xwj extends mz1<String> {
    public final /* synthetic */ List<String> d;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xwj(List list, ArrayList arrayList) {
        super(list, 999);
        this.d = arrayList;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.util.List<java.lang.String>] */
    @Override // com.oplus.aiunit.vision.mz1
    public final List<String> b(List<? extends String> list) {
        Intrinsics.checkNotNullParameter(list, "items");
        ebi.a aVar = new ebi.a();
        aVar.f6623a = 0;
        aVar.b = 24;
        aVar.f = new String[]{"_data"};
        aVar.g = m65.G(list.size(), "_data");
        aVar.h = m65.C(list);
        aVar.m = new e93();
        Cursor cursor = (Cursor) aVar.b().a();
        if (cursor != null) {
            Cursor cursor2 = cursor;
            List<String> list2 = this.d;
            try {
                Cursor cursor3 = cursor2;
                if (cursor3.getCount() > 0) {
                    int columnIndex = cursor3.getColumnIndex("_data");
                    while (cursor3.moveToNext()) {
                        String string = cursor3.getString(columnIndex);
                        Intrinsics.checkNotNull(string);
                        list2.add(string);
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
