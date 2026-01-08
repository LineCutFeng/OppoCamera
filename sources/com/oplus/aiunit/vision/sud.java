package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OcrPagesDBHelper.kt */
@SourceDebugExtension({"SMAP\nOcrPagesDBHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrPagesDBHelper.kt\ncom/oplus/gallery/business_lib/supertext/OcrPagesDBHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,403:1\n1549#2:404\n1620#2,3:405\n37#3,2:408\n*S KotlinDebug\n*F\n+ 1 OcrPagesDBHelper.kt\ncom/oplus/gallery/business_lib/supertext/OcrPagesDBHelper\n*L\n277#1:404\n277#1:405,3\n277#1:408,2\n*E\n"})
/* loaded from: classes8.dex */
public final class sud {

    /* renamed from: a  reason: collision with root package name */
    public static final sud f10084a = new sud();

    public static ArrayList a(Cursor cursor) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        int columnIndex = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
        int columnIndex2 = cursor.getColumnIndex("_data");
        int columnIndex3 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_MODIFIED);
        int columnIndex4 = cursor.getColumnIndex("datetaken");
        int columnIndex5 = cursor.getColumnIndex("invalid");
        int columnIndex6 = cursor.getColumnIndex("is_recycled");
        int columnIndex7 = cursor.getColumnIndex("model_version");
        int columnIndex8 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE);
        int columnIndex9 = cursor.getColumnIndex("orientation");
        int columnIndex10 = cursor.getColumnIndex("ext_tag_flags");
        int columnIndex11 = cursor.getColumnIndex("scan_state");
        while (cursor.moveToNext()) {
            kud kud = new kud();
            kud.b = (long) cursor.getInt(columnIndex);
            kud.f = cursor.getString(columnIndex2);
            kud.d = cursor.getLong(columnIndex3);
            kud.e = cursor.getLong(columnIndex4);
            boolean z2 = true;
            if (cursor.getInt(columnIndex5) == 1) {
                z = true;
            } else {
                z = false;
            }
            kud.g = z;
            if (cursor.getInt(columnIndex6) != 1) {
                z2 = false;
            }
            kud.h = z2;
            kud.r = cursor.getInt(columnIndex7);
            kud.k = (long) cursor.getInt(columnIndex8);
            kud.j = cursor.getInt(columnIndex9);
            kud.l = cursor.getLong(columnIndex10);
            kud.m = cursor.getInt(columnIndex11);
            arrayList.add(kud);
        }
        return arrayList;
    }

    @JvmStatic
    public static final void b(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "filePathList");
        if (arrayList.isEmpty()) {
            kg8.K("OcrPagesDBHelper", "bulkDeleteImageTextInfo, imageList is empty!", null);
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        new mud(arrayList).a();
        u7n.b(null, 15, 0);
        xn.c(currentTimeMillis, new StringBuilder("bulkDeleteImageTextInfo, cost time = "), "OcrPagesDBHelper", null);
    }

    public static String c() {
        String[] h0 = qwb.h0();
        StringBuilder sb = new StringBuilder();
        if (h0 != null) {
            int length = h0.length;
            boolean z = true;
            int i = 0;
            while (i < length) {
                String str = h0[i];
                if (!z) {
                    sb.append(",");
                }
                sb.append("local_media.");
                sb.append(str);
                i++;
                z = false;
            }
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return " SELECT " + sb2 + ",ocr_pages_v2.content AS ocrContent FROM local_media INNER JOIN ocr_pages_v2 ON local_media._data = ocr_pages_v2._data WHERE " + m65.m("local_media") + " AND is_trashed = 0  ORDER BY  CASE  WHEN (datetaken IS NOT NULL AND datetaken > 0 ) THEN datetaken ELSE date_modified * 1000 END DESC, local_media._id DESC";
    }
}
