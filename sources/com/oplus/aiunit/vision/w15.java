package com.oplus.aiunit.vision;

import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import com.baidu.platform.comapi.map.MapController;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CvFaceCluster.kt */
/* loaded from: classes8.dex */
public final class w15 extends y15 {
    public String J;
    public boolean K;
    public boolean L;
    public boolean M;
    public long N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public qlc T;
    public Bitmap U;
    public int V = -1;
    public int W = -1;
    public int X = -1;
    public int Y;
    public boolean Z;
    public boolean a0;
    public hta b0;

    /* compiled from: CvFaceCluster.kt */
    /* loaded from: classes8.dex */
    public static final class a {
        @JvmStatic
        public static boolean a(int i, int i2, int i3, Rect rect, Rect rect2, int i4) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            float f;
            Intrinsics.checkNotNullParameter(rect, "oldRect");
            Intrinsics.checkNotNullParameter(rect2, "newRect");
            float min = (float) Math.min((double) (((float) i3) / ((float) i)), (double) (((float) i4) / ((float) i2)));
            Rect rect3 = new Rect(rect);
            Rect rect4 = new Rect(rect2);
            if (rect3.width() == 0 || rect3.height() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (rect4.width() == 0 || rect4.height() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z || !z2) {
                if (z || z2) {
                    return false;
                }
                oya.k(rect3, min);
                int min2 = (int) (Math.min((double) rect3.right, (double) rect4.right) - Math.max((double) rect3.left, (double) rect4.left));
                int min3 = (int) (Math.min((double) rect3.bottom, (double) rect4.bottom) - Math.max((double) rect3.top, (double) rect4.top));
                if (min2 <= 0 || min3 <= 0) {
                    return false;
                }
                int i5 = rect3.left;
                int i6 = rect4.left;
                if (i5 > i6 || rect3.top > rect4.top || rect3.right < rect4.right || rect3.bottom < rect4.bottom) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (i6 > i5 || rect4.top > rect3.top || rect4.right < rect3.right || rect4.bottom < rect3.bottom) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (z3 || z4) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                int width = rect3.width();
                int height = rect3.height();
                int width2 = rect4.width();
                int height2 = rect4.height();
                if (z5) {
                    double d = (double) width;
                    double d2 = (double) width2;
                    float min4 = ((float) Math.min(d, d2)) / ((float) Math.max(d, d2));
                    double d3 = (double) height;
                    double d4 = (double) height2;
                    f = (float) Math.min((double) min4, (double) (((float) Math.min(d3, d4)) / ((float) Math.max(d3, d4))));
                } else {
                    float f2 = (float) (min2 * min3);
                    f = f2 / ((((float) (width * height)) + ((float) (width2 * height2))) - f2);
                }
                if (f < 0.7f) {
                    return false;
                }
            }
            return true;
        }
    }

    @JvmStatic
    public static final ArrayList<w15> a(Cursor cursor) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z3;
        boolean z4;
        boolean z5;
        ArrayList<w15> a2 = pf0.a(cursor, "cursor");
        int columnIndex = cursor.getColumnIndex("_id");
        int columnIndex2 = cursor.getColumnIndex("_data");
        int columnIndex3 = cursor.getColumnIndex("no_face");
        int columnIndex4 = cursor.getColumnIndex("age");
        int columnIndex5 = cursor.getColumnIndex("sex");
        int columnIndex6 = cursor.getColumnIndex("race");
        int columnIndex7 = cursor.getColumnIndex("skin");
        int columnIndex8 = cursor.getColumnIndex("thumb_width");
        int columnIndex9 = cursor.getColumnIndex("thumb_height");
        int columnIndex10 = cursor.getColumnIndex("group_id");
        int columnIndex11 = cursor.getColumnIndex("group_name");
        int columnIndex12 = cursor.getColumnIndex("group_visible");
        int columnIndex13 = cursor.getColumnIndex("is_group_on_cloud");
        int columnIndex14 = cursor.getColumnIndex("is_manual");
        ArrayList<w15> arrayList = a2;
        int columnIndex15 = cursor.getColumnIndex("manual_date");
        int i5 = columnIndex7;
        int columnIndex16 = cursor.getColumnIndex("rect_left");
        int i6 = columnIndex6;
        int columnIndex17 = cursor.getColumnIndex("rect_top");
        int i7 = columnIndex5;
        int columnIndex18 = cursor.getColumnIndex("rect_right");
        int i8 = columnIndex4;
        int columnIndex19 = cursor.getColumnIndex("rect_bottom");
        int columnIndex20 = cursor.getColumnIndex("is_chosen");
        int columnIndex21 = cursor.getColumnIndex("feature");
        int columnIndex22 = cursor.getColumnIndex("best_score");
        int columnIndex23 = cursor.getColumnIndex("score");
        int columnIndex24 = cursor.getColumnIndex("yaw");
        int columnIndex25 = cursor.getColumnIndex("pitch");
        int columnIndex26 = cursor.getColumnIndex("roll");
        int columnIndex27 = cursor.getColumnIndex("eye_dist");
        int columnIndex28 = cursor.getColumnIndex("is_small_face");
        int columnIndex29 = cursor.getColumnIndex("is_single_face");
        int columnIndex30 = cursor.getColumnIndex("face_removable");
        int columnIndex31 = cursor.getColumnIndex("face_visible");
        int columnIndex32 = cursor.getColumnIndex("face_landmark");
        int columnIndex33 = cursor.getColumnIndex("face_landmark_visible");
        int columnIndex34 = cursor.getColumnIndex("face_quality");
        int columnIndex35 = cursor.getColumnIndex("eye_open_width");
        int columnIndex36 = cursor.getColumnIndex("face_pixel_mean");
        int columnIndex37 = cursor.getColumnIndex("face_expression_score");
        int columnIndex38 = cursor.getColumnIndex("expression_detail");
        int columnIndex39 = cursor.getColumnIndex("happy_score");
        int columnIndex40 = cursor.getColumnIndex("emotion");
        int columnIndex41 = cursor.getColumnIndex("model_version");
        int columnIndex42 = cursor.getColumnIndex("face_cover_score");
        int columnIndex43 = cursor.getColumnIndex("face_cover_expression");
        while (cursor.moveToNext()) {
            w15 w15 = new w15();
            w15.f12357a = (long) cursor.getInt(columnIndex);
            w15.J = cursor.getString(columnIndex2);
            w15.i = cursor.getString(columnIndex2);
            boolean z6 = true;
            if (cursor.getInt(columnIndex3) == 1) {
                z = true;
            } else {
                z = false;
            }
            w15.K = z;
            w15.g = cursor.getInt(columnIndex8);
            w15.h = cursor.getInt(columnIndex9);
            w15.d = cursor.getInt(columnIndex10);
            cursor.getString(columnIndex11);
            w15.f = cursor.getInt(columnIndex12);
            if (cursor.getInt(columnIndex13) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            w15.L = z2;
            if (cursor.getInt(columnIndex14) != 1) {
                z6 = false;
            }
            w15.M = z6;
            w15.N = cursor.getLong(columnIndex15);
            w15.O = cursor.getInt(columnIndex16);
            w15.P = cursor.getInt(columnIndex17);
            w15.Q = cursor.getInt(columnIndex18);
            w15.R = cursor.getInt(columnIndex19);
            cursor.getInt(columnIndex20);
            w15.e = cursor.getInt(i8);
            w15.V = cursor.getInt(i7);
            w15.W = cursor.getInt(i6);
            w15.X = cursor.getInt(i5);
            Rect rect = new Rect(w15.O, w15.P, w15.Q, w15.R);
            Intrinsics.checkNotNullParameter(rect, "<set-?>");
            w15.b = rect;
            if (!w15.K) {
                w15.r = cursor.getBlob(columnIndex21);
                w15.j = cursor.getFloat(columnIndex22);
                w15.k = cursor.getFloat(columnIndex23);
                i2 = columnIndex24;
                w15.l = cursor.getFloat(i2);
                i = columnIndex25;
                w15.m = cursor.getFloat(i);
                w15.n = cursor.getFloat(columnIndex26);
                w15.o = cursor.getFloat(columnIndex27);
                boolean z7 = true;
                if (cursor.getInt(columnIndex28) == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                w15.p = z3;
                columnIndex23 = columnIndex23;
                if (cursor.getInt(columnIndex29) == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                w15.s = z4;
                columnIndex29 = columnIndex29;
                if (cursor.getInt(columnIndex30) == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                w15.a0 = z5;
                columnIndex30 = columnIndex30;
                if (cursor.getInt(columnIndex31) != 1) {
                    z7 = false;
                }
                w15.Z = z7;
                w15.u = (PointF[]) ydb.c(cursor.getString(columnIndex32), PointF[].class);
                w15.v = cursor.getBlob(columnIndex33);
                i3 = columnIndex34;
                w15.w = cursor.getInt(i3);
                columnIndex31 = columnIndex31;
                w15.x = cursor.getFloat(columnIndex35);
                w15.y = cursor.getFloat(columnIndex36);
                w15.z = cursor.getFloat(columnIndex37);
                w15.A = cursor.getInt(columnIndex38);
                w15.D = cursor.getFloat(columnIndex39);
                w15.B = cursor.getInt(columnIndex40);
                w15.S = cursor.getInt(columnIndex41);
                w15.H = cursor.getFloat(columnIndex42);
                i4 = columnIndex43;
                w15.I = cursor.getFloat(i4);
            } else {
                i2 = columnIndex24;
                i = columnIndex25;
                i3 = columnIndex34;
                i4 = columnIndex43;
            }
            arrayList.add(w15);
            columnIndex43 = i4;
            arrayList = arrayList;
            columnIndex34 = i3;
            columnIndex24 = i2;
            columnIndex25 = i;
            columnIndex18 = columnIndex18;
            columnIndex = columnIndex;
            columnIndex19 = columnIndex19;
            columnIndex15 = columnIndex15;
            columnIndex2 = columnIndex2;
            columnIndex3 = columnIndex3;
            columnIndex17 = columnIndex17;
            columnIndex20 = columnIndex20;
            i8 = i8;
            i7 = i7;
            i6 = i6;
            i5 = i5;
        }
        return arrayList;
    }

    public final void b(xm7 xm7) {
        int i;
        if (xm7 != null) {
            this.e = xm7.f12184a;
            if (xm7.b == 1) {
                i = 1;
            } else {
                i = 0;
            }
            this.V = i;
            ArrayList arrayList = new ArrayList();
            arrayList.add(0, 0);
            arrayList.add(1, 0);
            arrayList.add(2, 0);
            arrayList.add(3, 0);
            this.W = arrayList.indexOf(Collections.max(arrayList));
            this.X = 0;
            this.Y = 1;
            this.w = xm7.d;
            this.z = xm7.e;
            this.A = xm7.f;
            this.B = xm7.h;
            this.D = xm7.g;
            this.H = xm7.i;
            this.I = xm7.j;
        }
    }

    public final void c(hta hta) {
        int i;
        int i2;
        int i3;
        int i4;
        float f;
        boolean z;
        Intrinsics.checkNotNullParameter(hta, "face");
        this.r = hta.b;
        zn7 zn7 = hta.c;
        this.k = zn7.i;
        this.l = zn7.j;
        this.m = zn7.k;
        this.n = zn7.l;
        this.o = zn7.m;
        Rect rect = zn7.c;
        if (rect != null) {
            i = rect.left;
        } else {
            i = zn7.b.left;
        }
        this.O = i;
        if (rect != null) {
            i2 = rect.top;
        } else {
            i2 = zn7.b.top;
        }
        this.P = i2;
        if (rect != null) {
            i3 = rect.right;
        } else {
            i3 = zn7.b.right;
        }
        this.Q = i3;
        if (rect != null) {
            i4 = rect.bottom;
        } else {
            i4 = zn7.b.bottom;
        }
        this.R = i4;
        if (rect == null) {
            rect = zn7.b;
        }
        Intrinsics.checkNotNullParameter(rect, "<set-?>");
        this.b = rect;
        Rect rect2 = hta.c.b;
        Intrinsics.checkNotNullParameter(rect2, "<set-?>");
        this.c = rect2;
        int i5 = hta.d;
        this.g = i5;
        int i6 = hta.e;
        this.h = i6;
        float f2 = ((float) ((this.R - this.P) * (this.Q - this.O))) / ((float) (i5 * i6));
        if (hta.f) {
            f = 0.05f;
        } else {
            f = 0.0f;
        }
        if (f2 < f) {
            z = true;
        } else {
            z = false;
        }
        this.p = z;
        this.Z = true;
        this.a0 = false;
        zn7 zn72 = hta.c;
        this.u = zn72.g;
        this.v = zn72.f;
        this.x = zn72.x;
        this.y = zn72.y;
    }

    public final void d(int i, qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
        qlc.F();
        qlc.q();
        qlc.p();
        this.J = qlc.w();
        this.i = qlc.w();
        this.K = false;
        this.S = i;
        this.q = qlc.G();
    }
}
