package com.oplus.aiunit.vision;

import android.content.ContentValues;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class x8d implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12010a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x8d(Object obj, int i) {
        this.f12010a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f12010a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                Void r4 = (Void) obj;
                ContentValues contentValues = new ContentValues();
                contentValues.put("card_case_type", (Integer) ((Map.Entry) obj2).getValue());
                return contentValues;
            default:
                w15 w15 = (w15) obj2;
                Void r42 = (Void) obj;
                Intrinsics.checkNotNullParameter(w15, "cluster");
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("_data", w15.J);
                contentValues2.put("no_face", Boolean.valueOf(w15.K));
                Boolean bool = Boolean.FALSE;
                contentValues2.put("invalid", bool);
                contentValues2.put("is_recycled", bool);
                contentValues2.put("thumb_width", Integer.valueOf(w15.g));
                contentValues2.put("thumb_height", Integer.valueOf(w15.h));
                contentValues2.put("model_version", Integer.valueOf(w15.S));
                contentValues2.put("group_visible", Integer.valueOf(w15.f));
                int i2 = w15.q;
                if (i2 == 1) {
                    contentValues2.put("media_type", (Integer) 1);
                } else if (i2 == 3) {
                    contentValues2.put("media_type", (Integer) 3);
                }
                contentValues2.put("group_id", Integer.valueOf(w15.d));
                contentValues2.put("is_group_on_cloud", Boolean.valueOf(w15.L));
                contentValues2.put("is_manual", Boolean.valueOf(w15.M));
                contentValues2.put("manual_date", Long.valueOf(w15.N));
                if (!w15.K) {
                    contentValues2.put("feature", w15.r);
                    contentValues2.put("best_score", Float.valueOf(w15.j));
                    contentValues2.put("score", Float.valueOf(w15.k));
                    contentValues2.put("yaw", Float.valueOf(w15.l));
                    contentValues2.put("pitch", Float.valueOf(w15.m));
                    contentValues2.put("roll", Float.valueOf(w15.n));
                    contentValues2.put("eye_dist", Float.valueOf(w15.o));
                    contentValues2.put("rect_left", Integer.valueOf(w15.O));
                    contentValues2.put("rect_top", Integer.valueOf(w15.P));
                    contentValues2.put("rect_right", Integer.valueOf(w15.Q));
                    contentValues2.put("rect_bottom", Integer.valueOf(w15.R));
                    contentValues2.put("is_small_face", Boolean.valueOf(w15.p));
                    contentValues2.put("is_single_face", Boolean.valueOf(w15.s));
                    contentValues2.put("face_scan_date", Long.valueOf(w15.t));
                    contentValues2.put("luminance", Float.valueOf(0.0f));
                    contentValues2.put("face_visible", Boolean.valueOf(w15.Z));
                    contentValues2.put("face_removable", Boolean.valueOf(w15.a0));
                    contentValues2.put("face_landmark", ydb.h(w15.u));
                    contentValues2.put("face_landmark_visible", w15.v);
                    contentValues2.put("face_quality", Integer.valueOf(w15.w));
                    contentValues2.put("eye_open_width", Float.valueOf(w15.x));
                    contentValues2.put("face_pixel_mean", Float.valueOf(w15.y));
                    contentValues2.put("face_expression_score", Float.valueOf(w15.z));
                    contentValues2.put("expression_detail", Integer.valueOf(w15.A));
                    contentValues2.put("emotion", Integer.valueOf(w15.B));
                    contentValues2.put("happy_score", Float.valueOf(w15.D));
                    contentValues2.put("face_cover_score", Float.valueOf(w15.H));
                    contentValues2.put("face_cover_expression", Float.valueOf(w15.I));
                }
                int i3 = w15.e;
                if (i3 > -1) {
                    contentValues2.put("age", Integer.valueOf(i3));
                    contentValues2.put("sex", Integer.valueOf(w15.V));
                    contentValues2.put("race", Integer.valueOf(w15.W));
                    contentValues2.put("skin", Integer.valueOf(w15.X));
                }
                contentValues2.put("handle_state", Integer.valueOf(w15.Y));
                return contentValues2;
        }
    }
}
