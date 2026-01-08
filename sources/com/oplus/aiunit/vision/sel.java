package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import com.google.common.net.HttpHeaders;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBRData.kt */
@SuppressLint({HttpHeaders.RANGE})
/* loaded from: classes9.dex */
public final class sel extends pk1 {
    @SerializedName("_data")
    private String d = "";
    @SerializedName("media_type")
    private Integer e = 0;
    @SerializedName("is_study")
    private Integer f = 0;
    @SerializedName("invalid")
    private Integer g = 0;
    @SerializedName("is_recycled")
    private Integer h = 0;
    @SerializedName("is_manual")
    private Integer i = 0;
    @SerializedName("scan_date")
    private Long j = 0L;
    @SerializedName("model_version")
    private String k = "";

    @Override // com.oplus.aiunit.vision.pk1
    public final ContentValues a() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", this.d);
        contentValues.put("media_type", this.e);
        contentValues.put("is_study", this.f);
        contentValues.put("invalid", this.g);
        contentValues.put("is_recycled", this.h);
        contentValues.put("is_manual", this.i);
        contentValues.put("scan_date", this.j);
        contentValues.put("model_version", this.k);
        return contentValues;
    }

    public final String d() {
        return this.d;
    }

    public final void e(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.d = cursor.getString(cursor.getColumnIndex("_data"));
        this.e = k03.a(cursor, "media_type");
        this.f = k03.a(cursor, "is_study");
        this.g = k03.a(cursor, "invalid");
        this.h = k03.a(cursor, "is_recycled");
        this.i = k03.a(cursor, "is_manual");
        this.j = Long.valueOf(cursor.getLong(cursor.getColumnIndex("scan_date")));
        this.k = cursor.getString(cursor.getColumnIndex("model_version"));
    }
}
