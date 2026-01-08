package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.graphics.PointF;
import android.graphics.Rect;
import java.util.ArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CvFaceInfo.kt */
/* loaded from: classes8.dex */
public class y15 {
    public int A;
    public int B;
    public boolean C;
    public float D;
    public long F;
    public long G;
    public float H;
    public float I;

    /* renamed from: a  reason: collision with root package name */
    public long f12357a;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public String i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public boolean p;
    public int q;
    public byte[] r;
    public boolean s;
    public long t;
    public PointF[] u;
    public byte[] v;
    public int w;
    public float x;
    public float y;
    public float z;
    public Rect b = new Rect();
    public Rect c = new Rect();
    public int E = -1;

    /* compiled from: CvFaceInfo.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        @JvmStatic
        public static ArrayList a(Cursor cursor) {
            ArrayList a2 = pf0.a(cursor, "cursor");
            int columnIndex = cursor.getColumnIndex("group_id");
            int columnIndex2 = cursor.getColumnIndex("best_score");
            int columnIndex3 = cursor.getColumnIndex("eye_dist");
            int columnIndex4 = cursor.getColumnIndex("_id");
            int columnIndex5 = cursor.getColumnIndex("pitch");
            int columnIndex6 = cursor.getColumnIndex("roll");
            int columnIndex7 = cursor.getColumnIndex("score");
            int columnIndex8 = cursor.getColumnIndex("yaw");
            int columnIndex9 = cursor.getColumnIndex("is_chosen");
            while (cursor.moveToNext()) {
                y15 y15 = new y15();
                y15.d = (int) cursor.getLong(columnIndex);
                y15.j = cursor.getFloat(columnIndex2);
                y15.o = cursor.getFloat(columnIndex3);
                y15.f12357a = cursor.getLong(columnIndex4);
                y15.m = cursor.getFloat(columnIndex5);
                y15.n = cursor.getFloat(columnIndex6);
                y15.k = cursor.getFloat(columnIndex7);
                y15.l = cursor.getFloat(columnIndex8);
                cursor.getFloat(columnIndex9);
                a2.add(y15);
            }
            return a2;
        }

        @JvmStatic
        public static ArrayList b(Cursor cursor) {
            boolean z;
            ArrayList a2 = pf0.a(cursor, "cursor");
            int columnIndex = cursor.getColumnIndex("_id");
            int columnIndex2 = cursor.getColumnIndex("group_id");
            int columnIndex3 = cursor.getColumnIndex("feature");
            int columnIndex4 = cursor.getColumnIndex("best_score");
            int columnIndex5 = cursor.getColumnIndex("is_single_face");
            int columnIndex6 = cursor.getColumnIndex("_data");
            int columnIndex7 = cursor.getColumnIndex("thumb_width");
            int columnIndex8 = cursor.getColumnIndex("thumb_height");
            int columnIndex9 = cursor.getColumnIndex("rect_left");
            int columnIndex10 = cursor.getColumnIndex("rect_top");
            int columnIndex11 = cursor.getColumnIndex("rect_right");
            int columnIndex12 = cursor.getColumnIndex("rect_bottom");
            int columnIndex13 = cursor.getColumnIndex("media_type");
            int columnIndex14 = cursor.getColumnIndex("age");
            while (cursor.moveToNext()) {
                y15 y15 = new y15();
                y15.f12357a = cursor.getLong(columnIndex);
                y15.d = (int) cursor.getLong(columnIndex2);
                y15.r = cursor.getBlob(columnIndex3);
                y15.j = cursor.getFloat(columnIndex4);
                if (cursor.getInt(columnIndex5) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                y15.s = z;
                y15.i = cursor.getString(columnIndex6);
                y15.g = cursor.getInt(columnIndex7);
                y15.h = cursor.getInt(columnIndex8);
                if (cursor.getInt(columnIndex13) == 1) {
                    y15.q = 1;
                } else if (cursor.getInt(columnIndex13) == 3) {
                    y15.q = 3;
                }
                Rect rect = new Rect();
                Intrinsics.checkNotNullParameter(rect, "<set-?>");
                y15.b = rect;
                rect.left = cursor.getInt(columnIndex9);
                y15.b.top = cursor.getInt(columnIndex10);
                y15.b.right = cursor.getInt(columnIndex11);
                y15.b.bottom = cursor.getInt(columnIndex12);
                y15.e = cursor.getInt(columnIndex14);
                a2.add(y15);
                a2 = a2;
                columnIndex = columnIndex;
                columnIndex2 = columnIndex2;
                columnIndex12 = columnIndex12;
                columnIndex11 = columnIndex11;
            }
            return a2;
        }

        @JvmStatic
        public static ArrayList c(Cursor cursor) {
            ArrayList a2 = pf0.a(cursor, "cursor");
            int columnIndex = cursor.getColumnIndex("_id");
            int columnIndex2 = cursor.getColumnIndex("thumb_width");
            int columnIndex3 = cursor.getColumnIndex("thumb_height");
            int columnIndex4 = cursor.getColumnIndex("rect_left");
            int columnIndex5 = cursor.getColumnIndex("rect_top");
            int columnIndex6 = cursor.getColumnIndex("rect_right");
            int columnIndex7 = cursor.getColumnIndex("rect_bottom");
            while (cursor.moveToNext()) {
                y15 y15 = new y15();
                y15.f12357a = cursor.getLong(columnIndex);
                y15.g = cursor.getInt(columnIndex2);
                y15.h = cursor.getInt(columnIndex3);
                Rect rect = new Rect();
                Intrinsics.checkNotNullParameter(rect, "<set-?>");
                y15.b = rect;
                rect.left = cursor.getInt(columnIndex4);
                y15.b.top = cursor.getInt(columnIndex5);
                y15.b.right = cursor.getInt(columnIndex6);
                y15.b.bottom = cursor.getInt(columnIndex7);
                a2.add(y15);
            }
            return a2;
        }

        @JvmStatic
        public static ArrayList d(Cursor cursor) {
            ArrayList a2 = pf0.a(cursor, "cursor");
            int columnIndex = cursor.getColumnIndex("merge_group_id");
            int columnIndex2 = cursor.getColumnIndex("score");
            int columnIndex3 = cursor.getColumnIndex("_id");
            int columnIndex4 = cursor.getColumnIndex("is_chosen");
            while (cursor.moveToNext()) {
                y15 y15 = new y15();
                y15.d = (int) cursor.getLong(columnIndex);
                y15.k = cursor.getFloat(columnIndex2);
                y15.f12357a = cursor.getLong(columnIndex3);
                cursor.getFloat(columnIndex4);
                a2.add(y15);
            }
            return a2;
        }

        @JvmStatic
        public static ArrayList e(Cursor cursor) {
            ArrayList a2 = pf0.a(cursor, "cursor");
            int columnIndex = cursor.getColumnIndex("group_id");
            int columnIndex2 = cursor.getColumnIndex("_id");
            int columnIndex3 = cursor.getColumnIndex("final_score");
            int columnIndex4 = cursor.getColumnIndex("is_chosen");
            while (cursor.moveToNext()) {
                y15 y15 = new y15();
                y15.d = (int) cursor.getLong(columnIndex);
                y15.f12357a = cursor.getLong(columnIndex2);
                y15.k = cursor.getFloat(columnIndex3);
                cursor.getFloat(columnIndex4);
                a2.add(y15);
            }
            return a2;
        }
    }
}
