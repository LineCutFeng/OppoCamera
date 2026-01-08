package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.ArrayList;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LongListConverter.kt */
@SourceDebugExtension({"SMAP\nLongListConverter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongListConverter.kt\ncom/oplus/gallery/foundation/dbaccess/convert/LongListConverter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n1#2:40\n*E\n"})
/* loaded from: classes9.dex */
public final class v0c implements s7a<Cursor, ArrayList<Long>> {

    /* renamed from: a  reason: collision with root package name */
    public final String f11056a = null;

    /* renamed from: a */
    public final ArrayList<Long> convert(Cursor cursor) {
        boolean z;
        int i;
        ArrayList<Long> arrayList = new ArrayList<>();
        if (cursor != null) {
            boolean z2 = true;
            String str = this.f11056a;
            if (str == null || str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                i = 0;
            } else {
                i = cursor.getColumnIndex(str);
            }
            Integer valueOf = Integer.valueOf(i);
            if (valueOf.intValue() < 0) {
                z2 = false;
            }
            if (!z2) {
                valueOf = null;
            }
            if (valueOf != null) {
                int intValue = valueOf.intValue();
                while (cursor.moveToNext()) {
                    arrayList.add(Long.valueOf(cursor.getLong(intValue)));
                }
            }
        }
        return arrayList;
    }
}
