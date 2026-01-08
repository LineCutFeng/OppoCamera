package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: StringListConverter.kt */
@SourceDebugExtension({"SMAP\nStringListConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringListConverter.kt\ncom/oplus/gallery/foundation/dbaccess/convert/StringListConverter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,33:1\n1#2:34\n*E\n"})
/* loaded from: classes9.dex */
public final class del implements s7a<Cursor, ArrayList<String>> {

    /* renamed from: a  reason: collision with root package name */
    public final String f3232a;

    public del(String str) {
        Intrinsics.checkNotNullParameter(str, "columnName");
        this.f3232a = str;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ArrayList<String> convert(Cursor cursor) {
        boolean z;
        Cursor cursor2 = cursor;
        ArrayList<String> arrayList = new ArrayList<>();
        if (cursor2 != null) {
            Integer valueOf = Integer.valueOf(cursor2.getColumnIndex(this.f3232a));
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
                    arrayList.add(cursor2.getString(intValue));
                }
            }
        }
        return arrayList;
    }
}
