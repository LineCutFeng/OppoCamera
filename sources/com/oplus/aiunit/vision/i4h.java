package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import com.google.common.net.HttpHeaders;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PickedBRData.kt */
@SuppressLint({HttpHeaders.RANGE})
/* loaded from: classes9.dex */
public final class i4h extends pk1 {
    @SerializedName("_data")
    private String d;
    @SerializedName("quality_score")
    private Float e;
    @SerializedName("quality_version")
    private Integer f;
    @SerializedName("crop_rect")
    private String g;
    @SerializedName("crop_rect_version")
    private Integer h;

    @Override // com.oplus.aiunit.vision.pk1
    public final ContentValues a() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", this.d);
        contentValues.put("quality_score", this.e);
        contentValues.put("quality_version", this.f);
        contentValues.put("crop_rect", this.g);
        contentValues.put("crop_rect_version", this.h);
        return contentValues;
    }

    public final ContentValues d(HashMap hashMap) {
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(hashMap, "existMap");
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", this.d);
        i4h i4h = (i4h) hashMap.get(this.d);
        if (i4h != null) {
            Integer num = i4h.f;
            int i4 = 0;
            if (num != null) {
                i = num.intValue();
            } else {
                i = 0;
            }
            Integer num2 = this.f;
            if (num2 != null) {
                i2 = num2.intValue();
            } else {
                i2 = 0;
            }
            if (i < i2) {
                contentValues.put("quality_score", this.e);
                contentValues.put("quality_version", this.f);
            }
            Integer num3 = i4h.h;
            if (num3 != null) {
                i3 = num3.intValue();
            } else {
                i3 = 0;
            }
            Integer num4 = this.h;
            if (num4 != null) {
                i4 = num4.intValue();
            }
            if (i3 < i4) {
                contentValues.put("crop_rect", this.g);
                contentValues.put("crop_rect_version", this.h);
            }
        }
        return contentValues;
    }

    public final String e() {
        return this.d;
    }

    public final void f(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.d = cursor.getString(cursor.getColumnIndex("_data"));
        this.e = zm7.a(cursor, "quality_score");
        this.f = k03.a(cursor, "quality_version");
        this.g = cursor.getString(cursor.getColumnIndex("crop_rect"));
        this.h = k03.a(cursor, "crop_rect_version");
    }

    public final void g(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.d = cursor.getString(cursor.getColumnIndex("_data"));
        this.f = k03.a(cursor, "quality_version");
        this.h = k03.a(cursor, "crop_rect_version");
    }
}
