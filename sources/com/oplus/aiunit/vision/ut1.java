package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.h6n;
import com.oplus.aiunit.vision.ld5;
import com.oplus.aiunit.vision.tg2;
import java.util.ArrayList;

/* compiled from: BaseProviderUtils.java */
/* loaded from: classes8.dex */
public class ut1 {
    public static int a(int i, ContentValues[] contentValuesArr) {
        tg2.a aVar = new tg2.a();
        aVar.f6623a = 0;
        aVar.b = i;
        aVar.f = new tt1(contentValuesArr, 0);
        return new tg2(aVar).a().intValue();
    }

    public static int b(String str, int i, int i2, String[] strArr) {
        ld5.a aVar = new ld5.a();
        aVar.f6623a = i;
        aVar.b = i2;
        aVar.f = str;
        aVar.g = strArr;
        return aVar.a().a().intValue();
    }

    public static StringBuilder c(int i, String str) {
        StringBuilder sb = new StringBuilder();
        if (i != 0 && !TextUtils.isEmpty(str)) {
            sb.append(str);
            sb.append(" IN (");
            for (int i2 = 0; i2 < i; i2++) {
                sb.append("?,");
            }
            if (sb.lastIndexOf(",") == sb.length() - 1) {
                sb.deleteCharAt(sb.length() - 1);
            }
            sb.append(")");
        }
        return sb;
    }

    public static StringBuilder d(ArrayList arrayList) {
        StringBuilder sb = new StringBuilder();
        if (arrayList != null && !arrayList.isEmpty()) {
            sb.append("(");
            for (int i = 0; i < arrayList.size(); i++) {
                sb.append(arrayList.get(i));
                sb.append(",");
            }
            if (sb.lastIndexOf(",") == sb.length() - 1) {
                sb.deleteCharAt(sb.length() - 1);
            }
            sb.append(")");
        }
        return sb;
    }

    public static Cursor e(int i, int i2, String[] strArr, String str, String[] strArr2, String str2) {
        ebi.a aVar = new ebi.a();
        aVar.f6623a = i;
        aVar.b = i2;
        aVar.f = strArr;
        aVar.g = str;
        aVar.h = strArr2;
        aVar.k = str2;
        aVar.l = null;
        aVar.m = new e93();
        return (Cursor) aVar.b().a();
    }

    public static int f(int i, int i2, ContentValues contentValues, String str, String[] strArr) {
        h6n.a aVar = new h6n.a();
        aVar.f6623a = i;
        aVar.b = i2;
        aVar.g = str;
        aVar.h = strArr;
        aVar.f = new ut4(contentValues);
        return aVar.a().a().intValue();
    }
}
