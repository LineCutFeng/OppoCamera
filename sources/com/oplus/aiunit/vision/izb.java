package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.x2b;
import com.oplus.aiunit.vision.y11;

/* compiled from: LockedPicHelper.java */
/* loaded from: classes9.dex */
public final class izb {

    /* renamed from: a  reason: collision with root package name */
    public static final String f5694a = y11.f.b();

    public static int a(String str, String[] strArr) {
        ld5.a aVar = new ld5.a();
        aVar.f6623a = 0;
        aVar.b = 17;
        aVar.f = str;
        aVar.g = strArr;
        int intValue = aVar.a().a().intValue();
        kg8.d("LockedPicHelper", "delete, delCount: " + intValue + ", selection: " + str);
        return intValue;
    }

    public static Uri b(ContentValues contentValues) {
        x2b.a aVar = new x2b.a();
        aVar.f6623a = 0;
        aVar.b = 17;
        aVar.f = new ut4(contentValues);
        Uri a2 = aVar.a().a();
        kg8.d("LockedPicHelper", "insert, values: " + contentValues + ", uri: " + a2);
        return a2;
    }

    public static boolean c(String str) {
        return f5694a.equals(str);
    }

    public static Cursor d(String[] strArr, String str, String[] strArr2, String str2) {
        ebi.a aVar = new ebi.a();
        int i = 0;
        aVar.f6623a = 0;
        aVar.b = 17;
        aVar.f = strArr;
        aVar.g = str;
        aVar.h = strArr2;
        aVar.k = str2;
        aVar.m = new e93();
        Cursor cursor = (Cursor) aVar.b().a();
        StringBuilder sb = new StringBuilder("query, count: ");
        if (cursor != null) {
            i = cursor.getCount();
        }
        sb.append(i);
        sb.append(", selection: ");
        sb.append(str);
        kg8.d("LockedPicHelper", sb.toString());
        return cursor;
    }

    public static int e(ContentValues contentValues, String str, String[] strArr) {
        h6n.a aVar = new h6n.a();
        aVar.f6623a = 0;
        aVar.b = 17;
        aVar.g = str;
        aVar.h = strArr;
        aVar.f = new ut4(contentValues);
        int intValue = aVar.a().a().intValue();
        kg8.d("LockedPicHelper", "update, updateCount: " + intValue + ", selection: " + str);
        return intValue;
    }
}
