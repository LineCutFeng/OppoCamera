package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import com.google.common.net.HttpHeaders;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TravelBRData.kt */
@SuppressLint({HttpHeaders.RANGE})
/* loaded from: classes9.dex */
public final class kwm extends pk1 {
    @SerializedName("travel_destination")
    private String i;
    @SerializedName("travel_id")
    private String l;
    @SerializedName("is_default_cover")
    private Integer n;
    @SerializedName("is_current_cover")
    private Integer o;
    @SerializedName("model_version")
    private String p;
    @SerializedName("_data")
    private String d = "";
    @SerializedName("media_type")
    private Integer e = 0;
    @SerializedName("invalid")
    private Integer f = 0;
    @SerializedName("is_trashed")
    private Integer g = 0;
    @SerializedName("order_type")
    private Integer h = 0;
    @SerializedName("travel_start_time")
    private Long j = 0L;
    @SerializedName("travel_end_time")
    private Long k = 0L;
    @SerializedName("score")
    private Float m = Float.valueOf(0.0f);

    @Override // com.oplus.aiunit.vision.pk1
    public final ContentValues a() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", this.d);
        contentValues.put("media_type", this.e);
        contentValues.put("invalid", this.f);
        contentValues.put("is_trashed", this.g);
        contentValues.put("order_type", this.h);
        contentValues.put("travel_destination", this.i);
        contentValues.put("travel_start_time", this.j);
        contentValues.put("travel_end_time", this.k);
        contentValues.put("travel_id", this.l);
        contentValues.put("score", this.m);
        contentValues.put("is_default_cover", this.n);
        contentValues.put("is_current_cover", this.o);
        contentValues.put("model_version", this.p);
        contentValues.put("score", this.m);
        return contentValues;
    }

    public final String d() {
        return this.d;
    }

    public final void e(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.d = cursor.getString(cursor.getColumnIndex("_data"));
        this.e = k03.a(cursor, "media_type");
        this.f = k03.a(cursor, "invalid");
        this.g = k03.a(cursor, "is_trashed");
        this.h = k03.a(cursor, "order_type");
        this.i = cursor.getString(cursor.getColumnIndex("travel_destination"));
        this.j = Long.valueOf(cursor.getLong(cursor.getColumnIndex("travel_start_time")));
        this.k = Long.valueOf(cursor.getLong(cursor.getColumnIndex("travel_end_time")));
        this.l = cursor.getString(cursor.getColumnIndex("travel_id"));
        this.m = zm7.a(cursor, "score");
        this.n = k03.a(cursor, "is_default_cover");
        this.o = k03.a(cursor, "is_current_cover");
        this.p = cursor.getString(cursor.getColumnIndex("model_version"));
    }
}
