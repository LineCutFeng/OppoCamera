package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import com.google.common.net.HttpHeaders;
import com.google.gson.annotations.SerializedName;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SeniorBRData.kt */
@SuppressLint({HttpHeaders.RANGE})
/* loaded from: classes9.dex */
public final class rwj extends pk1 {
    @SerializedName("_data")
    private String d;
    @SerializedName(GalleryOpenProvider.COLUMN_SENIOR_SCORE)
    private Float e;
    @SerializedName("similar_group_id")
    private Integer f;
    @SerializedName("version")
    private Integer g;
    @SerializedName("ssa_quality_score")
    private Float h;
    @SerializedName("ssa_quality_score_version")
    private Integer i;
    @SerializedName("senior_top_label_id")
    private Integer j;
    @SerializedName("senior_result")
    private Integer k;
    @SerializedName("senior_result_version")
    private String l;

    @Override // com.oplus.aiunit.vision.pk1
    public final ContentValues a() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", this.d);
        contentValues.put(GalleryOpenProvider.COLUMN_SENIOR_SCORE, this.e);
        contentValues.put("similar_group_id", this.f);
        contentValues.put("version", this.g);
        contentValues.put("ssa_quality_score", this.h);
        contentValues.put("ssa_quality_score_version", this.i);
        contentValues.put("senior_top_label_id", this.j);
        contentValues.put("senior_result", this.k);
        contentValues.put("senior_result_version", this.l);
        return contentValues;
    }

    public final String d() {
        return this.d;
    }

    public final void e(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.d = cursor.getString(cursor.getColumnIndex("_data"));
        this.e = zm7.a(cursor, GalleryOpenProvider.COLUMN_SENIOR_SCORE);
        this.f = k03.a(cursor, "similar_group_id");
        this.g = k03.a(cursor, "version");
        this.h = zm7.a(cursor, "ssa_quality_score");
        this.i = k03.a(cursor, "ssa_quality_score_version");
        this.j = k03.a(cursor, "senior_top_label_id");
        this.k = k03.a(cursor, "senior_result");
        this.l = cursor.getString(cursor.getColumnIndex("senior_result_version"));
    }
}
