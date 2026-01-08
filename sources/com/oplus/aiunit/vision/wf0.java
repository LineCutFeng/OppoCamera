package com.oplus.aiunit.vision;

import android.database.Cursor;
import java.util.ArrayList;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AlbumGroupSortEntryConvert.kt */
@SourceDebugExtension({"SMAP\nAlbumGroupSortEntryConvert.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumGroupSortEntryConvert.kt\ncom/oplus/gallery/business_lib/model/data/cachealbum/set/AlbumGroupSortEntryConvert\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
/* loaded from: classes8.dex */
public final class wf0 implements s7a<Cursor, ArrayList<kg0>> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.s7a
    public final ArrayList<kg0> convert(Cursor cursor) {
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        int i;
        Cursor cursor2 = cursor;
        ArrayList<kg0> arrayList = new ArrayList<>();
        if (cursor2 != null && cursor2.getCount() > 0) {
            int columnIndex = cursor2.getColumnIndex("group_id");
            int columnIndex2 = cursor2.getColumnIndex("group_name");
            int columnIndex3 = cursor2.getColumnIndex("group_sort");
            int columnIndex4 = cursor2.getColumnIndex("group_display");
            while (cursor2.moveToNext()) {
                Integer valueOf = Integer.valueOf(columnIndex);
                int i2 = 1;
                boolean z4 = false;
                if (valueOf.intValue() != -1) {
                    z = true;
                } else {
                    z = false;
                }
                Integer num = null;
                if (!z) {
                    valueOf = null;
                }
                if (valueOf != null) {
                    valueOf.intValue();
                    int i3 = cursor2.getInt(columnIndex);
                    Integer valueOf2 = Integer.valueOf(columnIndex2);
                    if (valueOf2.intValue() != -1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        valueOf2 = null;
                    }
                    if (valueOf2 != null) {
                        valueOf2.intValue();
                        str = cursor2.getString(columnIndex2);
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        str = "";
                    }
                    Integer valueOf3 = Integer.valueOf(columnIndex3);
                    if (valueOf3.intValue() != -1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        valueOf3 = null;
                    }
                    if (valueOf3 != null) {
                        valueOf3.intValue();
                        i = cursor2.getInt(columnIndex3);
                    } else {
                        i = 0;
                    }
                    Integer valueOf4 = Integer.valueOf(columnIndex4);
                    if (valueOf4.intValue() != -1) {
                        z4 = true;
                    }
                    if (z4) {
                        num = valueOf4;
                    }
                    if (num != null) {
                        num.intValue();
                        i2 = cursor2.getInt(columnIndex4);
                    }
                    arrayList.add(new kg0(-1, "", new bg0(i3, str, i, i2)));
                }
            }
        }
        return arrayList;
    }
}
