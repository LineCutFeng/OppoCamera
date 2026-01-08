package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import com.google.common.net.HttpHeaders;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LabelBRData.kt */
@SuppressLint({HttpHeaders.RANGE})
/* loaded from: classes9.dex */
public final class hhb extends pk1 {
    @SerializedName("_data")
    private String d = "";
    @SerializedName("invalid")
    private Integer e = 0;
    @SerializedName("is_recycled")
    private Integer f = 0;
    @SerializedName("scene_id")
    private Integer g = 0;
    @SerializedName("score")
    private Float h = Float.valueOf(0.0f);
    @SerializedName("is_sync")
    private Integer i = 0;
    @SerializedName("media_type")
    private Integer j = 0;
    @SerializedName("is_manual")
    private Integer k = 0;

    @Override // com.oplus.aiunit.vision.pk1
    public final ContentValues a() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", this.d);
        contentValues.put("invalid", this.e);
        contentValues.put("is_recycled", this.f);
        contentValues.put("scene_id", this.g);
        contentValues.put("score", this.h);
        contentValues.put("is_sync", this.i);
        contentValues.put("media_type", this.j);
        contentValues.put("is_manual", this.k);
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
        this.g = k03.a(cursor, "scene_id");
        this.h = zm7.a(cursor, "score");
        this.i = k03.a(cursor, "is_sync");
        this.j = k03.a(cursor, "media_type");
        this.k = k03.a(cursor, "is_manual");
    }
}
