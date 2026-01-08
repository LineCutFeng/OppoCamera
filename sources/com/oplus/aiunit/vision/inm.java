package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;

/* compiled from: TrackProviderHelper.java */
/* loaded from: classes11.dex */
public final class inm {

    /* renamed from: a  reason: collision with root package name */
    public int f5568a = 0;

    public inm(Context context) {
        try {
            context.getContentResolver();
        } catch (Exception e) {
            tmm.f10424a.c("TrackProviderHelper", e.toString(), null, new Object[0]);
        }
    }

    public final Uri a(int i, Uri uri, ContentValues contentValues) {
        try {
            if (i == 1) {
                this.f5568a = contentValues.getAsInteger("activity_started_count").intValue();
            } else if (i == 2) {
                long longValue = contentValues.getAsLong("appId").longValue();
                int intValue = contentValues.getAsInteger("dataType").intValue();
                int intValue2 = contentValues.getAsInteger("uploadType").intValue();
                int intValue3 = contentValues.getAsInteger("insertSize").intValue();
                int a2 = glm.d(longValue).e().f6319a.a(intValue, intValue2, intValue3, longValue);
                i0c i0c = tmm.f10424a;
                i0c.a("TrackProviderHelper", "TABLE_RECORD_COUNT insertPersistent: appId = " + longValue + "\t dataType = " + intValue + "\t uploadType = " + intValue2 + "\t insertSize = " + intValue3 + "\t recordCount = " + a2, null, new Object[0]);
                return uri.buildUpon().appendQueryParameter("recordCount", String.valueOf(a2)).build();
            } else if (i == 3) {
                long longValue2 = contentValues.getAsLong("appId").longValue();
                int intValue4 = contentValues.getAsInteger("dataType").intValue();
                int intValue5 = contentValues.getAsInteger("uploadType").intValue();
                i0c i0c2 = tmm.f10424a;
                i0c2.a("TrackProviderHelper", "TABLE_RESET_RECORD_COUNT_WITH_TYPE insertPersistent: appId = " + longValue2 + "\t dataType = " + intValue4 + "\t uploadType = " + intValue5, null, new Object[0]);
                glm.d(longValue2).e().f6319a.b(intValue4, intValue5, longValue2);
            }
        } catch (Exception e) {
            tmm.f10424a.c("TrackProviderHelper", e.toString(), null, new Object[0]);
        }
        return uri;
    }
}
