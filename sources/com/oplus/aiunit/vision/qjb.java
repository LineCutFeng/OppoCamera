package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class qjb implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9023a;

    public /* synthetic */ qjb(int i) {
        this.f9023a = i;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        switch (this.f9023a) {
            case 0:
                Cursor cursor = (Cursor) obj;
                ArrayList arrayList = new ArrayList();
                while (true) {
                    if (!cursor.moveToNext()) {
                        return (ContentValues[]) arrayList.toArray(new ContentValues[0]);
                    }
                    ContentValues contentValues = new ContentValues();
                    for (int i = 0; i < cursor.getColumnCount(); i++) {
                        contentValues.put(cursor.getColumnName(i), cursor.getString(i));
                    }
                    arrayList.add(contentValues);
                }
            default:
                Cursor cursor2 = (Cursor) obj;
                ArrayList arrayList2 = new ArrayList();
                int columnIndex = cursor2.getColumnIndex("_data");
                int columnIndex2 = cursor2.getColumnIndex("invalid");
                while (cursor2.moveToNext()) {
                    String string = cursor2.getString(columnIndex);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    arrayList2.add(new cm5(string, cursor2.getInt(columnIndex2)));
                }
                return arrayList2;
        }
    }
}
