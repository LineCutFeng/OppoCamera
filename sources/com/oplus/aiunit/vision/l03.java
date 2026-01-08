package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import com.google.common.net.HttpHeaders;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CaptionBRData.kt */
/* loaded from: classes9.dex */
public final class l03 extends pk1 {
    @SerializedName("local_media_table_id")
    private Long d = 0L;
    @SerializedName("_data")
    private String e;
    @SerializedName("datetaken")
    private Long f;
    @SerializedName("festival")
    private String g;
    @SerializedName("gps_key")
    private long h;
    @SerializedName("location")
    private String i;
    @SerializedName("poi_name")
    private String j;
    @SerializedName("invalid")
    private int k;
    @SerializedName("is_recycled")
    private int l;
    @SerializedName("scan_state")
    private Integer m;
    @SerializedName("caption_content0")
    private String n;
    @SerializedName("caption_content1")
    private String o;
    @SerializedName("caption_content2")
    private String p;
    @SerializedName("caption_content3")
    private String q;
    @SerializedName("embedding_content0")
    private String r;
    @SerializedName("embedding_content1")
    private String s;
    @SerializedName("embedding_content2")
    private String t;
    @SerializedName("embedding_content3")
    private String u;
    @SerializedName("caption_version")
    private String v;
    @SerializedName("embedding_version")
    private String w;

    @Override // com.oplus.aiunit.vision.pk1
    public final ContentValues a() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("local_media_table_id", this.d);
        contentValues.put("_data", this.e);
        contentValues.put("datetaken", this.f);
        contentValues.put("festival", this.g);
        contentValues.put("gps_key", Long.valueOf(this.h));
        contentValues.put("location", this.i);
        contentValues.put("poi_name", this.j);
        contentValues.put("invalid", Integer.valueOf(this.k));
        contentValues.put("is_recycled", Integer.valueOf(this.l));
        Integer num = this.m;
        if (num != null && num.intValue() == 1) {
            this.m = 2;
        }
        contentValues.put("scan_state", this.m);
        contentValues.put("caption_content0", this.n);
        contentValues.put("caption_content1", this.o);
        contentValues.put("caption_content2", this.p);
        contentValues.put("caption_content3", this.q);
        contentValues.put("embedding_content0", this.r);
        contentValues.put("embedding_content1", this.s);
        contentValues.put("embedding_content2", this.t);
        contentValues.put("embedding_content3", this.u);
        contentValues.put("caption_version", this.v);
        contentValues.put("embedding_version", this.w);
        return contentValues;
    }

    public final String d() {
        return this.e;
    }

    @SuppressLint({HttpHeaders.RANGE})
    public final void e(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.e = cursor.getString(cursor.getColumnIndex("_data"));
        this.f = Long.valueOf(cursor.getLong(cursor.getColumnIndex("datetaken")));
        this.g = cursor.getString(cursor.getColumnIndex("festival"));
        this.h = cursor.getLong(cursor.getColumnIndex("gps_key"));
        this.i = cursor.getString(cursor.getColumnIndex("location"));
        this.j = cursor.getString(cursor.getColumnIndex("poi_name"));
        this.k = cursor.getInt(cursor.getColumnIndex("invalid"));
        this.l = cursor.getInt(cursor.getColumnIndex("is_recycled"));
        this.m = k03.a(cursor, "scan_state");
        this.n = cursor.getString(cursor.getColumnIndex("caption_content0"));
        this.o = cursor.getString(cursor.getColumnIndex("caption_content1"));
        this.p = cursor.getString(cursor.getColumnIndex("caption_content2"));
        this.q = cursor.getString(cursor.getColumnIndex("caption_content3"));
        this.r = cursor.getString(cursor.getColumnIndex("embedding_content0"));
        this.s = cursor.getString(cursor.getColumnIndex("embedding_content1"));
        this.t = cursor.getString(cursor.getColumnIndex("embedding_content2"));
        this.u = cursor.getString(cursor.getColumnIndex("embedding_content3"));
        this.v = cursor.getString(cursor.getColumnIndex("caption_version"));
        this.w = cursor.getString(cursor.getColumnIndex("embedding_version"));
    }
}
