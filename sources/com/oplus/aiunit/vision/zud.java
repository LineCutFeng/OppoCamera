package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.aiunit.vision.gfi;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OcrSearchResultAssembler.kt */
/* loaded from: classes9.dex */
public final class zud implements ukj {
    public static Cursor b(String str, String[] strArr) {
        boolean z;
        boolean z2 = true;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (strArr.length != 0) {
            z2 = false;
        }
        if (z2) {
            sb.append(" * ");
        } else {
            int length = strArr.length;
            for (int i = 0; i < length; i++) {
                sb.append(strArr[i]);
                if (i != length - 1) {
                    sb.append(",");
                }
            }
        }
        gfi.a aVar = new gfi.a();
        aVar.f6623a = 0;
        aVar.b = 20;
        aVar.h = new e93();
        aVar.f = " SELECT " + sb.toString() + " FROM ocr_pages_v2 INNER JOIN local_media ON local_media._data = ocr_pages_v2._data WHERE content MATCH '" + str + "' AND " + m65.q("local_media");
        aVar.g = null;
        gfi gfi = new gfi(aVar);
        try {
            Result.Companion companion = Result.Companion;
            return (Cursor) j35.b.d(gfi);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c = vp1.c(th);
            if (c != null) {
                kg8.o("Search.OcrSearchResultAssembler", "[matchOcrKeyword], failed to match!", c);
            }
            return null;
        }
    }

    @Override // com.oplus.aiunit.vision.ukj
    public final gsk a(gsk gsk, djj djj) {
        Object obj;
        Intrinsics.checkNotNullParameter(gsk, "singleQueryResult");
        Intrinsics.checkNotNullParameter(djj, "searchEntry");
        String str = gsk.f4730a;
        if (str == null) {
            return gsk;
        }
        long currentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        String[] strArr = {"_id", GalleryOpenProvider.COLUMN_MEDIA_ID, "datetaken", "ocr_pages_v2.invalid", "is_recycled"};
        try {
            Result.Companion companion = Result.Companion;
            Cursor b = b(str, strArr);
            Cursor cursor = b;
            if (cursor != null && cursor.getCount() > 0) {
                int columnIndex = cursor.getColumnIndex("_id");
                int columnIndex2 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_MEDIA_ID);
                int columnIndex3 = cursor.getColumnIndex("datetaken");
                int columnIndex4 = cursor.getColumnIndex("is_recycled");
                int columnIndex5 = cursor.getColumnIndex("invalid");
                while (cursor.moveToNext()) {
                    String string = cursor.getString(columnIndex);
                    String string2 = cursor.getString(columnIndex2);
                    String string3 = cursor.getString(columnIndex3);
                    int i = cursor.getInt(columnIndex4);
                    int i2 = cursor.getInt(columnIndex5);
                    if (i != 1 && m65.K(i2)) {
                        jlc jlc = new jlc();
                        Intrinsics.checkNotNull(string);
                        jlc.b = Integer.parseInt(string);
                        Intrinsics.checkNotNull(string2);
                        jlc.f5943a = Integer.parseInt(string2);
                        Intrinsics.checkNotNull(string3);
                        jlc.d = Long.parseLong(string3);
                        arrayList.add(jlc);
                    }
                    columnIndex = columnIndex;
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(b, null);
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.o("Search.OcrSearchResultAssembler", "queryMediaIdEntryFromOcrDB Exception:", r0);
        }
        if (!arrayList.isEmpty()) {
            gsk.d(1, str, arrayList);
        }
        StringBuilder sb = new StringBuilder("[build], costTime:");
        kg8 kg8 = kg8.f6299a;
        n4c.a(currentTimeMillis, sb, "Search.OcrSearchResultAssembler");
        return gsk;
    }
}
