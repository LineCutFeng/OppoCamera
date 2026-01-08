package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.HashSet;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ShortcutAlbumSetSortDataConvert.kt */
@SourceDebugExtension({"SMAP\nShortcutAlbumSetSortDataConvert.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortcutAlbumSetSortDataConvert.kt\ncom/oplus/gallery/business_lib/model/data/cachealbum/set/ShortcutAlbumSetSortDataConvert\n*L\n1#1,80:1\n62#1,11:81\n62#1,11:92\n62#1,11:103\n62#1,11:114\n62#1,11:125\n*S KotlinDebug\n*F\n+ 1 ShortcutAlbumSetSortDataConvert.kt\ncom/oplus/gallery/business_lib/model/data/cachealbum/set/ShortcutAlbumSetSortDataConvert\n*L\n42#1:81,11\n43#1:92,11\n44#1:103,11\n45#1:114,11\n46#1:125,11\n*E\n"})
/* loaded from: classes8.dex */
public final class ekk implements s7a<Cursor, HashSet<dkk>> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final HashSet<dkk> convert(Cursor cursor) {
        int i;
        String str;
        int i2;
        int i3;
        Cursor cursor2 = cursor;
        if (cursor2 != null && cursor2.getCount() > 0) {
            int columnIndex = cursor2.getColumnIndex("shortcut_album_id");
            int columnIndex2 = cursor2.getColumnIndex("shortcut_sort");
            int columnIndex3 = cursor2.getColumnIndex("shortcut_flags");
            int columnIndex4 = cursor2.getColumnIndex("shortcut_album_name");
            int columnIndex5 = cursor2.getColumnIndex("total_count");
            if (!(columnIndex == -1 || columnIndex2 == -1)) {
                HashSet<dkk> hashSet = new HashSet<>();
                while (cursor2.moveToNext()) {
                    int i4 = 0;
                    if (columnIndex != -1) {
                        i = cursor2.getInt(columnIndex);
                    } else {
                        i = 0;
                    }
                    int intValue = Integer.valueOf(i).intValue();
                    if (columnIndex4 == -1 || (str = cursor2.getString(columnIndex4)) == null) {
                        str = "";
                    }
                    if (columnIndex3 != -1) {
                        i2 = cursor2.getInt(columnIndex3);
                    } else {
                        i2 = 0;
                    }
                    int intValue2 = Integer.valueOf(i2).intValue();
                    if (columnIndex2 != -1) {
                        i3 = cursor2.getInt(columnIndex2);
                    } else {
                        i3 = 0;
                    }
                    int intValue3 = Integer.valueOf(i3).intValue();
                    if (columnIndex5 != -1) {
                        i4 = cursor2.getInt(columnIndex5);
                    }
                    hashSet.add(new dkk(intValue, intValue2, str, intValue3, Integer.valueOf(i4).intValue()));
                }
                return hashSet;
            }
        }
        return null;
    }
}
