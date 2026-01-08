package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import com.google.common.net.HttpHeaders;
import com.google.gson.annotations.SerializedName;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.AppUseTimeEvent;
import com.oplus.deepthinker.sdk.app.awareness.capability.impl.NearFieldEvent;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MemorySetBRData.kt */
@SuppressLint({HttpHeaders.RANGE})
/* loaded from: classes9.dex */
public final class kwc extends pk1 {
    @SerializedName("group_id")
    private String h;
    @SerializedName("country")
    private String i;
    @SerializedName(NearFieldEvent.BUNDLE_KEY_CITY)
    private String j;
    @SerializedName("is_foreign")
    private String k;
    @SerializedName("theme")
    private String o;
    @SerializedName("music")
    private String p;
    @SerializedName("latitude")
    private Double q;
    @SerializedName("longitude")
    private Double r;
    @SerializedName("_id")
    private Long u;
    @SerializedName("name")
    private String d = "";
    @SerializedName("type")
    private Integer e = 0;
    @SerializedName("taken")
    private Long f = 0L;
    @SerializedName("is_deleted")
    private Integer g = 0;
    @SerializedName(AppUseTimeEvent.BUNDLE_KEY_START_TIME)
    private Long l = 0L;
    @SerializedName(AppUseTimeEvent.BUNDLE_KEY_END_TIME)
    private Long m = 0L;
    @SerializedName("cover_path")
    private String n = "";
    @SerializedName("name_type")
    private Integer s = 0;
    @SerializedName("is_notice")
    private Integer t = 0;

    @Override // com.oplus.aiunit.vision.pk1
    public final ContentValues a() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", this.d);
        contentValues.put("type", this.e);
        contentValues.put("taken", this.f);
        contentValues.put("is_deleted", this.g);
        contentValues.put("group_id", this.h);
        contentValues.put("country", this.i);
        contentValues.put(NearFieldEvent.BUNDLE_KEY_CITY, this.j);
        contentValues.put("is_foreign", this.k);
        contentValues.put(AppUseTimeEvent.BUNDLE_KEY_START_TIME, this.l);
        contentValues.put(AppUseTimeEvent.BUNDLE_KEY_END_TIME, this.m);
        contentValues.put("cover_path", this.n);
        contentValues.put("theme", this.o);
        contentValues.put("music", this.p);
        contentValues.put("latitude", this.q);
        contentValues.put("longitude", this.r);
        contentValues.put("name_type", this.s);
        contentValues.put("is_notice", this.t);
        return contentValues;
    }

    public final Long d() {
        return this.u;
    }

    public final Long e() {
        return this.f;
    }

    public final void f(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.u = Long.valueOf(cursor.getLong(cursor.getColumnIndex("_id")));
        this.d = cursor.getString(cursor.getColumnIndex("name"));
        this.e = k03.a(cursor, "type");
        this.f = Long.valueOf(cursor.getLong(cursor.getColumnIndex("taken")));
        this.g = k03.a(cursor, "is_deleted");
        this.h = cursor.getString(cursor.getColumnIndex("group_id"));
        this.i = cursor.getString(cursor.getColumnIndex("country"));
        this.j = cursor.getString(cursor.getColumnIndex(NearFieldEvent.BUNDLE_KEY_CITY));
        this.k = cursor.getString(cursor.getColumnIndex("is_foreign"));
        this.l = Long.valueOf(cursor.getLong(cursor.getColumnIndex(AppUseTimeEvent.BUNDLE_KEY_START_TIME)));
        this.m = Long.valueOf(cursor.getLong(cursor.getColumnIndex(AppUseTimeEvent.BUNDLE_KEY_END_TIME)));
        this.n = cursor.getString(cursor.getColumnIndex("cover_path"));
        this.o = cursor.getString(cursor.getColumnIndex("theme"));
        this.p = cursor.getString(cursor.getColumnIndex("music"));
        this.q = Double.valueOf(cursor.getDouble(cursor.getColumnIndex("latitude")));
        this.r = Double.valueOf(cursor.getDouble(cursor.getColumnIndex("longitude")));
        this.s = k03.a(cursor, "name_type");
        this.t = k03.a(cursor, "is_notice");
    }
}
