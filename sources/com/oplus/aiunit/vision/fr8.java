package com.oplus.aiunit.vision;

import android.content.ContentValues;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class fr8 implements s7a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4252a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fr8(Object obj, int i) {
        this.f4252a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.s7a
    public final Object convert(Object obj) {
        int i = this.f4252a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                v3f v3f = (v3f) obj2;
                Void r4 = (Void) obj;
                Intrinsics.checkNotNullParameter(v3f, "$petCluster");
                v3f.getClass();
                ContentValues contentValues = new ContentValues();
                byte[] bArr = v3f.m;
                if (bArr != null) {
                    contentValues.put("feature", bArr);
                }
                Float f = v3f.n;
                if (f != null) {
                    contentValues.put("score", Float.valueOf(f.floatValue()));
                }
                Integer num = v3f.p;
                if (num != null) {
                    wr3.f(num, contentValues, "appear_mul");
                }
                Float f2 = v3f.q;
                if (f2 != null) {
                    contentValues.put("pet_cover_score", Float.valueOf(f2.floatValue()));
                }
                Float f3 = v3f.r;
                if (f3 != null) {
                    contentValues.put("pet_cover_weight", Float.valueOf(f3.floatValue()));
                }
                Integer num2 = v3f.s;
                if (num2 != null) {
                    wr3.f(num2, contentValues, "rect_left");
                }
                Integer num3 = v3f.t;
                if (num3 != null) {
                    wr3.f(num3, contentValues, "rect_top");
                }
                Integer num4 = v3f.u;
                if (num4 != null) {
                    wr3.f(num4, contentValues, "rect_right");
                }
                Integer num5 = v3f.v;
                if (num5 != null) {
                    wr3.f(num5, contentValues, "rect_bottom");
                }
                Long l = v3f.y;
                if (l != null) {
                    contentValues.put("scan_date", Long.valueOf(l.longValue()));
                }
                String str = v3f.B;
                if (str != null) {
                    contentValues.put("model_version", str);
                }
                return contentValues;
            default:
                p2j p2j = (p2j) obj2;
                Void r42 = (Void) obj;
                n2j n2j = n2j.f7416a;
                Intrinsics.checkNotNullParameter(p2j, "$entity");
                n2j.f7416a.getClass();
                return n2j.a(p2j);
        }
    }
}
