package com.oplus.aiunit.vision;

import android.database.Cursor;

/* compiled from: CountMediaTypeConvert.kt */
/* loaded from: classes9.dex */
public class iw4 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f5653a = {"rank", "xmlResId", "className", "iconResId", "intentAction", "intentTargetPackage", "intentTargetClass"};
    public static final String[] b = {"rank", "title", "summaryOn", "summaryOff", "entries", "keywords", "screenTitle", "className", "iconResId", "intentAction", "intentTargetPackage", "intentTargetClass", "key", "user_id", "payload_type", "payload"};
    public static final String[] c = {"key"};

    /* renamed from: a */
    public int[] convert(Cursor cursor) {
        if (cursor == null || cursor.getCount() <= 0) {
            return new int[]{0, 0, 0};
        }
        int i = 0;
        int i2 = 0;
        while (cursor.moveToNext()) {
            int i3 = cursor.getInt(0);
            if (i3 == 1) {
                i = cursor.getInt(1);
            } else if (i3 == 3) {
                i2 = cursor.getInt(1);
            }
        }
        return new int[]{i + i2, i, i2};
    }
}
