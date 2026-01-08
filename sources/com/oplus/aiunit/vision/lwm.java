package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;

/* compiled from: TravelCountMediaTypeConvert.kt */
/* loaded from: classes9.dex */
public final class lwm extends iw4 {
    @Override // com.oplus.aiunit.vision.iw4
    /* renamed from: a */
    public final int[] convert(Cursor cursor) {
        int i;
        int i2;
        int i3 = 0;
        if (cursor == null || cursor.getCount() <= 0) {
            return new int[]{0, 0, 0};
        }
        int columnIndex = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_COUNT);
        int columnIndex2 = cursor.getColumnIndex("image_count");
        int columnIndex3 = cursor.getColumnIndex("video_count");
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
