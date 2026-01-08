package com.oplus.aiunit.vision;

import android.database.Cursor;

/* compiled from: FaceCountMediaTypeConvert.kt */
/* loaded from: classes9.dex */
public final class hn7 extends iw4 {
    @Override // com.oplus.aiunit.vision.iw4
    /* renamed from: a */
    public final int[] convert(Cursor cursor) {
        int i;
        int i2;
        int i3 = 0;
        if (cursor == null || cursor.getCount() <= 0) {
            return new int[]{0, 0, 0};
        }
        int columnIndex = cursor.getColumnIndex("num_all_faces");
        int columnIndex2 = cursor.getColumnIndex("num_image_faces");
        int columnIndex3 = cursor.getColumnIndex("num_video_faces");
        if (cursor.moveToNext()) {
            i3 = cursor.getInt(columnIndex);
            i2 = cursor.getInt(columnIndex2);
            i = cursor.getInt(columnIndex3);
        } else {
            i = 0;
            i2 = 0;
        }
        return new int[]{i3, i2, i};
    }
}
