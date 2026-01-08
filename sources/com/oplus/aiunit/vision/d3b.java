package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IntListConverter.kt */
@SourceDebugExtension({"SMAP\nIntListConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntListConverter.kt\ncom/oplus/gallery/foundation/dbaccess/convert/IntListConverter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n1#2:35\n*E\n"})
/* loaded from: classes9.dex */
public final class d3b implements s7a<Cursor, ArrayList<Integer>> {

    /* renamed from: a  reason: collision with root package name */
    public final String f3102a;

    public d3b(String str) {
        Intrinsics.checkNotNullParameter(str, "columnName");
        this.f3102a = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ArrayList<Integer> convert(Cursor cursor) {
        boolean z;
        Cursor cursor2 = cursor;
        ArrayList<Integer> arrayList = new ArrayList<>();
        if (cursor2 != null) {
            Integer valueOf = Integer.valueOf(cursor2.getColumnIndex(this.f3102a));
            if (valueOf.intValue() >= 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                valueOf = null;
            }
            if (valueOf != null) {
                int intValue = valueOf.intValue();
                while (cursor2.moveToNext()) {
                    arrayList.add(Integer.valueOf(cursor2.getInt(intValue)));
                }
            }
        }
        return arrayList;
    }
}
