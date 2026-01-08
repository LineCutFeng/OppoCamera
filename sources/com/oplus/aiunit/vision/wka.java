package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import androidx.webkit.ProxyConfig;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ISceneSqlGenerator.kt */
/* loaded from: classes9.dex */
public final class wka implements lja {
    public static final String c(String str) {
        Intrinsics.checkNotNullParameter(str, "conditionColumn");
        t8j t8j = new t8j();
        t8j.a("(");
        t8j.i(ProxyConfig.MATCH_ALL_SCHEMES);
        t8j.b("album_count");
        t8j.k(dm0.j("bucket_id"));
        t8j.d("bucket_id");
        t8j.a(")");
        String t8j2 = t8j.toString();
        t8j t8j3 = new t8j();
        t8j3.a("(");
        t8j3.i("sum(" + str + ')');
        t8j3.b(t8j2);
        t8j3.a(")");
        t8j3.a(" AS  displayCount");
        return t8j3.toString();
    }

    @Override // com.oplus.aiunit.vision.lja
    public int a(int i, int i2, int i3, long j) {
        Context context = h79.b;
        String packageName = context.getPackageName();
        if (y65.c == null) {
            y65.c = new y65(context, packageName);
        }
        y65 y65 = y65.c;
        y65.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("appId", Long.valueOf(j));
        contentValues.put("dataType", Integer.valueOf(i));
        contentValues.put("uploadType", Integer.valueOf(i2));
        contentValues.put("insertSize", Integer.valueOf(i3));
        return y65.b.c(y65.f12426a.b, contentValues);
    }

    @Override // com.oplus.aiunit.vision.lja
    public void b(int i, int i2, long j) {
        Context context = h79.b;
        String packageName = context.getPackageName();
        if (y65.c == null) {
            y65.c = new y65(context, packageName);
        }
        y65 y65 = y65.c;
        y65.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("appId", Long.valueOf(j));
        contentValues.put("dataType", Integer.valueOf(i));
        contentValues.put("uploadType", Integer.valueOf(i2));
        y65.b.c(y65.f12426a.c, contentValues);
    }
}
