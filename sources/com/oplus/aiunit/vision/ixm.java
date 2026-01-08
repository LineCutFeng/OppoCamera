package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class ixm implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5673a;

    public /* synthetic */ ixm(int i) {
        this.f5673a = i;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        boolean z = true;
        switch (this.f5673a) {
            case 0:
                Void r2 = (Void) obj;
                ContentValues contentValues = new ContentValues();
                contentValues.put("is_current_cover", (Integer) 1);
                return contentValues;
            default:
                Cursor cursor = (Cursor) obj;
                String str = kwb.c;
                if (cursor == null || !cursor.moveToFirst()) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
