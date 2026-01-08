package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class wr7 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11822a;

    public /* synthetic */ wr7(int i) {
        this.f11822a = i;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        boolean z = true;
        switch (this.f11822a) {
            case 0:
                Void r3 = (Void) obj;
                ContentValues contentValues = new ContentValues();
                contentValues.put("is_favorite", (Integer) 0);
                contentValues.put("operation_time", Long.valueOf(System.currentTimeMillis()));
                return contentValues;
            case 1:
                Void r32 = (Void) obj;
                mxm mxm = mxm.f7372a;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("is_default_cover", (Integer) 1);
                contentValues2.put("is_current_cover", (Integer) 1);
                return contentValues2;
            default:
                Cursor cursor = (Cursor) obj;
                String str = qr7.c;
                if (cursor == null || !cursor.moveToFirst()) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
