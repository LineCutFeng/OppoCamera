package com.oplus.aiunit.vision;

import android.content.ContentValues;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class ym4 implements s7a {
    public static int a(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public Object convert(Object obj) {
        Void r2 = (Void) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("invalid", (Integer) 0);
        return contentValues;
    }
}
