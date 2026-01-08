package com.oplus.aiunit.vision;

import android.database.Cursor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class q6n implements s7a {
    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        boolean z;
        Cursor cursor = (Cursor) obj;
        boolean z2 = true;
        if (cursor == null || !cursor.moveToFirst()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return Boolean.FALSE;
        }
        if (cursor.getInt(0) != 1) {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }
}
