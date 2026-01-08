package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import com.google.common.net.HttpHeaders;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MemorySetMapBRData.kt */
@SuppressLint({HttpHeaders.RANGE})
/* loaded from: classes9.dex */
public final class mwc extends pk1 {
    @SerializedName("_data")
    private String d = "";
    @SerializedName("invalid")
    private Integer e = 0;
    @SerializedName("is_recycled")
    private Integer f = 0;
    @SerializedName("set_id")
    private Integer g = 0;
    @SerializedName("is_big_cover")
    private Integer h = 0;
    @SerializedName("is_cover")
    private Integer i = 0;
    @SerializedName("in_video")
    private Integer j = 0;
    @SerializedName("tag_id")
    private Integer k = 0;

    @Override // com.oplus.aiunit.vision.pk1
    public final ContentValues a() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", this.d);
        contentValues.put("invalid", this.e);
        contentValues.put("is_recycled", this.f);
        contentValues.put("set_id", this.g);
        contentValues.put("is_big_cover", this.h);
        contentValues.put("is_cover", this.i);
        contentValues.put("in_video", this.j);
        contentValues.put("tag_id", this.k);
        return contentValues;
    }

    public final String d() {
        return this.d;
    }

    public final Integer e() {
        return this.g;
    }

    public final void f(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.d = cursor.getString(cursor.getColumnIndex("_data"));
        this.e = k03.a(cursor, "invalid");
        this.f = k03.a(cursor, "is_recycled");
        this.g = k03.a(cursor, "set_id");
        this.h = k03.a(cursor, "is_big_cover");
        this.i = k03.a(cursor, "is_cover");
        this.j = k03.a(cursor, "in_video");
        this.k = k03.a(cursor, "tag_id");
    }

    public final void g(Integer num) {
        this.g = num;
    }
}
