package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import com.google.common.net.HttpHeaders;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OcrBRData.kt */
@SuppressLint({HttpHeaders.RANGE})
/* loaded from: classes9.dex */
public final class atd extends pk1 {
    @SerializedName("_data")
    private String d = "";
    @SerializedName("invalid")
    private Integer e = 0;
    @SerializedName("is_recycled")
    private Integer f = 0;
    @SerializedName("content")
    private String g = "";
    @SerializedName("is_sync")
    private Integer h = 0;
    @SerializedName("model_version")
    private Integer i = 0;

    @Override // com.oplus.aiunit.vision.pk1
    public final ContentValues a() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", this.d);
        contentValues.put("invalid", this.e);
        contentValues.put("is_recycled", this.f);
        contentValues.put("content", this.g);
        contentValues.put("is_sync", this.h);
        contentValues.put("model_version", this.i);
        return contentValues;
    }

    public final String d() {
        return this.d;
    }

    public final void e(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.d = cursor.getString(cursor.getColumnIndex("_data"));
        this.e = k03.a(cursor, "invalid");
        this.f = k03.a(cursor, "is_recycled");
        this.g = cursor.getString(cursor.getColumnIndex("content"));
        this.h = k03.a(cursor, "is_sync");
        this.i = k03.a(cursor, "model_version");
    }
}
