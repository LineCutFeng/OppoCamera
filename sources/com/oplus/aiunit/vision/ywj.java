package com.oplus.aiunit.vision;

import android.database.Cursor;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SeniorMediaInfo.kt */
/* loaded from: classes8.dex */
public final class ywj {
    public static final a k = new a();

    /* renamed from: a  reason: collision with root package name */
    public String f12752a;
    public int b;
    public Float c;
    public float d;
    public int e;
    public int f;
    public int g;
    public Integer h;
    public String i;
    public int j;

    /* compiled from: SeniorMediaInfo.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        @JvmStatic
        public static ArrayList a(Cursor cursor) {
            Unit unit;
            Unit unit2;
            ArrayList a2 = pf0.a(cursor, "cursor");
            int columnIndex = cursor.getColumnIndex("_id");
            int columnIndex2 = cursor.getColumnIndex("_data");
            int columnIndex3 = cursor.getColumnIndex(GalleryOpenProvider.COLUMN_SENIOR_SCORE);
            int columnIndex4 = cursor.getColumnIndex("similar_group_id");
            int columnIndex5 = cursor.getColumnIndex("version");
            int columnIndex6 = cursor.getColumnIndex("ssa_quality_score");
            int columnIndex7 = cursor.getColumnIndex("senior_top_label_id");
            int columnIndex8 = cursor.getColumnIndex("ssa_quality_score_version");
            int columnIndex9 = cursor.getColumnIndex("senior_result");
            int columnIndex10 = cursor.getColumnIndex("senior_result_version");
            while (cursor.moveToNext()) {
                ywj ywj = new ywj(null, 0, null, 0.0f, 0, 0, 0, null, null, AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES);
                ywj.j = cursor.getInt(columnIndex);
                ywj.f12752a = v61.b(cursor, columnIndex2, "getString(...)", "<set-?>");
                String string = cursor.getString(columnIndex3);
                if (string != null) {
                    ywj.c = Float.valueOf(Float.parseFloat(string));
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    ywj.c = null;
                }
                ywj.g = cursor.getInt(columnIndex4);
                ywj.b = cursor.getInt(columnIndex5);
                ywj.d = cursor.getFloat(columnIndex6);
                ywj.f = cursor.getInt(columnIndex7);
                ywj.e = cursor.getInt(columnIndex8);
                String string2 = cursor.getString(columnIndex9);
                if (string2 != null) {
                    ywj.h = Integer.valueOf(Integer.parseInt(string2));
                    unit2 = Unit.INSTANCE;
                } else {
                    unit2 = null;
                }
                if (unit2 == null) {
                    ywj.h = null;
                }
                ywj.i = cursor.getString(columnIndex10);
                a2.add(ywj);
            }
            return a2;
        }
    }

    public ywj() {
        this(null, 0, null, 0.0f, 0, 0, 0, null, null, AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ywj)) {
            return false;
        }
        ywj ywj = (ywj) obj;
        if (Intrinsics.areEqual(this.f12752a, ywj.f12752a) && this.b == ywj.b && Intrinsics.areEqual((Object) this.c, (Object) ywj.c) && Float.compare(this.d, ywj.d) == 0 && this.e == ywj.e && this.f == ywj.f && this.g == ywj.g && Intrinsics.areEqual(this.h, ywj.h) && Intrinsics.areEqual(this.i, ywj.i) && this.j == ywj.j) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int a2 = l65.a(this.b, this.f12752a.hashCode() * 31, 31);
        Float f = this.c;
        int i3 = 0;
        if (f == null) {
            i = 0;
        } else {
            i = f.hashCode();
        }
        int a3 = l65.a(this.g, l65.a(this.f, l65.a(this.e, ym4.a(this.d, (a2 + i) * 31, 31), 31), 31), 31);
        Integer num = this.h;
        if (num == null) {
            i2 = 0;
        } else {
            i2 = num.hashCode();
        }
        int i4 = (a3 + i2) * 31;
        String str = this.i;
        if (str != null) {
            i3 = str.hashCode();
        }
        return Integer.hashCode(this.j) + ((i4 + i3) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SeniorMediaInfo: path = ");
        xr4.c(que.b, this.f12752a, sb, ", iqaQualityScore = ");
        sb.append(this.c);
        sb.append(", similarGroupId = ");
        sb.append(this.g);
        sb.append(",version = ");
        sb.append(this.b);
        sb.append(", ssaQualityScore = ");
        sb.append(this.d);
        sb.append(", ssaQualityScoreVersion = ");
        sb.append(this.e);
        sb.append(",topLabelId = ");
        sb.append(this.f);
        sb.append(", seniorResult = ");
        sb.append(this.h);
        sb.append(", seniorResultVersion = ");
        sb.append(this.i);
        return sb.toString();
    }

    public ywj(String str, int i, Float f, float f2, int i2, int i3, int i4, Integer num, String str2, int i5) {
        str = (i5 & 1) != 0 ? "" : str;
        int i6 = -1;
        i = (i5 & 2) != 0 ? -1 : i;
        f = (i5 & 4) != 0 ? Float.valueOf(-1.0f) : f;
        f2 = (i5 & 8) != 0 ? -1.0f : f2;
        i2 = (i5 & 16) != 0 ? -1 : i2;
        i3 = (i5 & 32) != 0 ? -1 : i3;
        i4 = (i5 & 64) != 0 ? -1 : i4;
        num = (i5 & 128) != 0 ? 0 : num;
        str2 = (i5 & 256) != 0 ? "" : str2;
        i6 = (i5 & 512) == 0 ? 0 : i6;
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.f12752a = str;
        this.b = i;
        this.c = f;
        this.d = f2;
        this.e = i2;
        this.f = i3;
        this.g = i4;
        this.h = num;
        this.i = str2;
        this.j = i6;
    }
}
