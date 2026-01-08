package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.graphics.Rect;
import com.google.common.net.HttpHeaders;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageFeature.kt */
/* loaded from: classes8.dex */
public final class hta {

    /* renamed from: a  reason: collision with root package name */
    public String f5221a;
    public byte[] b;
    public zn7 c = new zn7(0);
    public int d;
    public int e;
    public boolean f;
    public float g;
    public float h;
    public xm7 i;

    @SuppressLint({HttpHeaders.RANGE})
    public final void a(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        zn7 zn7 = new zn7(0);
        this.c = zn7;
        zn7.h = cursor.getInt(cursor.getColumnIndex("_id"));
        this.f5221a = cursor.getString(cursor.getColumnIndex("_data"));
        this.d = cursor.getInt(cursor.getColumnIndex("thumb_width"));
        this.e = cursor.getInt(cursor.getColumnIndex("thumb_height"));
        this.c.i = cursor.getFloat(cursor.getColumnIndex("score"));
        this.c.j = cursor.getFloat(cursor.getColumnIndex("yaw"));
        this.c.k = cursor.getFloat(cursor.getColumnIndex("pitch"));
        Rect rect = new Rect(cursor.getInt(cursor.getColumnIndex("rect_left")), cursor.getInt(cursor.getColumnIndex("rect_top")), cursor.getInt(cursor.getColumnIndex("rect_right")), cursor.getInt(cursor.getColumnIndex("rect_bottom")));
        zn7 zn72 = this.c;
        zn72.getClass();
        Intrinsics.checkNotNullParameter(rect, "<set-?>");
        zn72.b = rect;
        this.g = cursor.getFloat(cursor.getColumnIndex("best_score"));
        this.h = cursor.getFloat(cursor.getColumnIndex("happy_score"));
    }
}
