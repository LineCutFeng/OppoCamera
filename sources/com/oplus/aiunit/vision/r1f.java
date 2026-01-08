package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import com.google.common.net.HttpHeaders;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PersonPetGroupBRData.kt */
@SuppressLint({HttpHeaders.RANGE})
/* loaded from: classes9.dex */
public final class r1f extends pk1 {
    @SerializedName("merge_group_create_date")
    private Integer h;
    @SerializedName("merge_group_name")
    private String j;
    @SerializedName("merge_group_id")
    private Integer k;
    @SerializedName("person_group_ids")
    private String l;
    @SerializedName("pet_group_ids")
    private String m;
    @SerializedName("score")
    private Float n;
    @SerializedName("is_default_cover")
    private Integer o;
    @SerializedName("is_chosen")
    private Integer p;
    @SerializedName("is_disband")
    private Integer q;
    @SerializedName("thumb_width")
    private Integer r;
    @SerializedName("thumb_height")
    private Integer s;
    @SerializedName("rect_left")
    private Integer t;
    @SerializedName("rect_top")
    private Integer u;
    @SerializedName("rect_right")
    private Integer v;
    @SerializedName("rect_bottom")
    private Integer w;
    @SerializedName("_data")
    private String d = "";
    @SerializedName("media_type")
    private Integer e = 0;
    @SerializedName("invalid")
    private Integer f = 0;
    @SerializedName("is_recycled")
    private Integer g = 0;
    @SerializedName("merge_group_create_type")
    private Integer i = 0;

    @Override // com.oplus.aiunit.vision.pk1
    public final ContentValues a() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", this.d);
        contentValues.put("media_type", this.e);
        contentValues.put("invalid", this.f);
        contentValues.put("is_recycled", this.g);
        contentValues.put("merge_group_create_date", this.h);
        contentValues.put("merge_group_create_type", this.i);
        contentValues.put("merge_group_name", this.j);
        contentValues.put("merge_group_id", this.k);
        contentValues.put("person_group_ids", this.l);
        contentValues.put("pet_group_ids", this.m);
        contentValues.put("score", this.n);
        contentValues.put("is_default_cover", this.o);
        contentValues.put("is_chosen", this.p);
        contentValues.put("is_disband", this.q);
        contentValues.put("thumb_width", this.r);
        contentValues.put("thumb_height", this.s);
        contentValues.put("rect_left", this.t);
        contentValues.put("rect_top", this.u);
        contentValues.put("rect_right", this.v);
        contentValues.put("rect_bottom", this.w);
        return contentValues;
    }

    public final String d() {
        return this.d;
    }

    public final Integer e() {
        return this.k;
    }

    public final String f() {
        return this.l;
    }

    public final String g() {
        return this.m;
    }

    public final void h(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.d = cursor.getString(cursor.getColumnIndex("_data"));
        this.e = k03.a(cursor, "media_type");
        this.f = k03.a(cursor, "invalid");
        this.g = k03.a(cursor, "is_recycled");
        this.h = k03.a(cursor, "merge_group_create_date");
        this.i = k03.a(cursor, "merge_group_create_type");
        this.j = cursor.getString(cursor.getColumnIndex("merge_group_name"));
        this.k = k03.a(cursor, "merge_group_id");
        this.l = cursor.getString(cursor.getColumnIndex("person_group_ids"));
        this.m = cursor.getString(cursor.getColumnIndex("pet_group_ids"));
        this.n = zm7.a(cursor, "score");
        this.o = k03.a(cursor, "is_default_cover");
        this.p = k03.a(cursor, "is_chosen");
        this.q = k03.a(cursor, "is_disband");
        this.r = k03.a(cursor, "thumb_width");
        this.s = k03.a(cursor, "thumb_height");
        this.t = k03.a(cursor, "rect_left");
        this.u = k03.a(cursor, "rect_top");
        this.v = k03.a(cursor, "rect_right");
        this.w = k03.a(cursor, "rect_bottom");
    }

    public final void i(Integer num) {
        this.k = num;
    }

    public final void j(String str) {
        this.l = str;
    }

    public final void k(String str) {
        this.m = str;
    }
}
