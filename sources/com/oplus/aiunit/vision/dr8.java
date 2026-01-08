package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class dr8 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3384a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dr8(Object obj, int i) {
        this.f3384a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f3384a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                v3f v3f = (v3f) obj2;
                Void r4 = (Void) obj;
                Intrinsics.checkNotNullParameter(v3f, "$petCluster");
                v3f.getClass();
                ContentValues contentValues = new ContentValues();
                String str = v3f.b;
                if (str != null) {
                    contentValues.put("_data", str);
                }
                Integer num = v3f.c;
                if (num != null) {
                    wr3.f(num, contentValues, "media_type");
                }
                Boolean bool = v3f.d;
                if (bool != null) {
                    contentValues.put("invalid", Boolean.valueOf(bool.booleanValue()));
                }
                Boolean bool2 = v3f.e;
                if (bool2 != null) {
                    contentValues.put("is_recycled", Boolean.valueOf(bool2.booleanValue()));
                }
                Integer num2 = v3f.f;
                if (num2 != null) {
                    wr3.f(num2, contentValues, "thumb_width");
                }
                Integer num3 = v3f.g;
                if (num3 != null) {
                    wr3.f(num3, contentValues, "thumb_height");
                }
                Integer num4 = v3f.h;
                if (num4 != null) {
                    wr3.f(num4, contentValues, "group_id");
                }
                String str2 = v3f.i;
                if (str2 != null) {
                    contentValues.put("group_name", str2);
                }
                Integer num5 = v3f.j;
                if (num5 != null) {
                    wr3.f(num5, contentValues, "relation_type");
                }
                String str3 = v3f.k;
                if (str3 != null) {
                    contentValues.put("custom_relation", str3);
                }
                Boolean bool3 = v3f.l;
                if (bool3 != null) {
                    contentValues.put("is_hide", Boolean.valueOf(bool3.booleanValue()));
                }
                byte[] bArr = v3f.m;
                if (bArr != null) {
                    contentValues.put("feature", bArr);
                }
                Float f = v3f.n;
                if (f != null) {
                    contentValues.put("score", Float.valueOf(f.floatValue()));
                }
                Float f2 = v3f.o;
                if (f2 != null) {
                    contentValues.put("final_score", Float.valueOf(f2.floatValue()));
                }
                Integer num6 = v3f.p;
                if (num6 != null) {
                    wr3.f(num6, contentValues, "appear_mul");
                }
                Float f3 = v3f.q;
                if (f3 != null) {
                    contentValues.put("pet_cover_score", Float.valueOf(f3.floatValue()));
                }
                Float f4 = v3f.r;
                if (f4 != null) {
                    contentValues.put("pet_cover_weight", Float.valueOf(f4.floatValue()));
                }
                Integer num7 = v3f.s;
                if (num7 != null) {
                    wr3.f(num7, contentValues, "rect_left");
                }
                Integer num8 = v3f.t;
                if (num8 != null) {
                    wr3.f(num8, contentValues, "rect_top");
                }
                Integer num9 = v3f.u;
                if (num9 != null) {
                    wr3.f(num9, contentValues, "rect_right");
                }
                Integer num10 = v3f.v;
                if (num10 != null) {
                    wr3.f(num10, contentValues, "rect_bottom");
                }
                Boolean bool4 = v3f.w;
                if (bool4 != null) {
                    contentValues.put("is_default_cover", Boolean.valueOf(bool4.booleanValue()));
                }
                Boolean bool5 = v3f.x;
                if (bool5 != null) {
                    contentValues.put("is_chosen", Boolean.valueOf(bool5.booleanValue()));
                }
                Long l = v3f.y;
                if (l != null) {
                    contentValues.put("scan_date", Long.valueOf(l.longValue()));
                }
                Boolean bool6 = v3f.z;
                if (bool6 != null) {
                    contentValues.put("is_manual", Boolean.valueOf(bool6.booleanValue()));
                }
                Long l2 = v3f.A;
                if (l2 != null) {
                    contentValues.put("manual_date", Long.valueOf(l2.longValue()));
                }
                String str4 = v3f.B;
                if (str4 != null) {
                    contentValues.put("model_version", str4);
                }
                return contentValues;
            default:
                l3j l3j = (l3j) obj2;
                Void r42 = (Void) obj;
                k2j k2j = k2j.f6135a;
                Intrinsics.checkNotNullParameter(l3j, "$entity");
                k2j.f6135a.getClass();
                return k2j.a(l3j);
        }
    }
}
