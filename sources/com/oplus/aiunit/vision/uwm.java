package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.axm;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TravelCoverInfo.kt */
/* loaded from: classes8.dex */
public final class uwm extends cq1 {
    public long o;
    public List<axm.b> p;
    public float q;
    public String r = "";
    public boolean s;

    /* compiled from: TravelCoverInfo.kt */
    @SourceDebugExtension({"SMAP\nTravelCoverInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelCoverInfo.kt\ncom/oplus/gallery/business_lib/model/data/travel/utils/TravelCoverInfo$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a {
        public static ArrayList a(Cursor cursor) {
            int i;
            Object obj;
            Cursor cursor2 = cursor;
            Intrinsics.checkNotNullParameter(cursor2, "cursor");
            if (cursor.getCount() == 0) {
                return new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            int columnIndex = cursor2.getColumnIndex("_id");
            int columnIndex2 = cursor2.getColumnIndex("_data");
            int columnIndex3 = cursor2.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
            int columnIndex4 = cursor2.getColumnIndex("media_type");
            int columnIndex5 = cursor2.getColumnIndex("travel_table_id");
            int columnIndex6 = cursor2.getColumnIndex("rect_left");
            int columnIndex7 = cursor2.getColumnIndex("rect_top");
            int columnIndex8 = cursor2.getColumnIndex("rect_right");
            int columnIndex9 = cursor2.getColumnIndex("rect_bottom");
            int columnIndex10 = cursor2.getColumnIndex("eye_open_width");
            int columnIndex11 = cursor2.getColumnIndex("yaw");
            int columnIndex12 = cursor2.getColumnIndex("pitch");
            int columnIndex13 = cursor2.getColumnIndex("roll");
            while (cursor.moveToNext()) {
                uwm uwm = new uwm();
                uwm.f2950a = cursor2.getLong(columnIndex);
                uwm.f = cursor2.getString(columnIndex2);
                uwm.b = cursor2.getLong(columnIndex3);
                uwm.c = cursor2.getInt(columnIndex4);
                uwm.o = cursor2.getLong(columnIndex5);
                if (!cursor2.isNull(columnIndex6)) {
                    columnIndex12 = columnIndex12;
                    columnIndex13 = columnIndex13;
                    axm.b bVar = new axm.b(cursor2.getInt(columnIndex6), cursor2.getInt(columnIndex7), cursor2.getInt(columnIndex8), cursor2.getInt(columnIndex9), cursor2.getFloat(columnIndex10), cursor2.getFloat(columnIndex11), cursor2.getFloat(columnIndex12), cursor2.getFloat(columnIndex13));
                    i = columnIndex;
                    if (uwm.p == null) {
                        uwm.p = new ArrayList();
                    }
                    List<axm.b> list = uwm.p;
                    if (list != null) {
                        list.add(bVar);
                    }
                } else {
                    columnIndex12 = columnIndex12;
                    columnIndex13 = columnIndex13;
                    i = columnIndex;
                }
                if (arrayList.contains(uwm)) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (Intrinsics.areEqual((uwm) obj, uwm)) {
                            break;
                        }
                        it = it;
                    }
                    uwm uwm2 = (uwm) obj;
                    if (uwm2 != null) {
                        List<axm.b> list2 = uwm2.p;
                        if (list2 == null) {
                            uwm2.p = uwm.p;
                        } else {
                            List<axm.b> list3 = uwm.p;
                            if (list3 != null) {
                                list2.addAll(list3);
                            }
                        }
                    }
                } else {
                    arrayList.add(uwm);
                }
                cursor2 = cursor;
                columnIndex = i;
            }
            kg8.c("TravelCoverInfo", 3, new twm(arrayList));
            return arrayList;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || uwm.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual(this.f, ((uwm) obj).f);
    }

    public final int hashCode() {
        return this.f.hashCode();
    }
}
