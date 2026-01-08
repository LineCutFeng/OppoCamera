package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import com.google.common.net.HttpHeaders;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: FaceBRData.kt */
@SuppressLint({HttpHeaders.RANGE})
@SourceDebugExtension({"SMAP\nFaceBRData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FaceBRData.kt\ncom/oplus/gallery/phoneclonepage/br/bean/FaceBRData\n+ 2 Cursor.kt\nandroidx/core/database/CursorKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,356:1\n34#2:357\n34#2:358\n13384#3,3:359\n*S KotlinDebug\n*F\n+ 1 FaceBRData.kt\ncom/oplus/gallery/phoneclonepage/br/bean/FaceBRData\n*L\n209#1:357\n241#1:358\n343#1:359,3\n*E\n"})
/* loaded from: classes9.dex */
public final class an7 extends pk1 {
    @SerializedName("rect_top")
    private Integer A;
    @SerializedName("rect_right")
    private Integer B;
    @SerializedName("rect_bottom")
    private Integer C;
    @SerializedName("best_score")
    private Float D;
    @SerializedName("is_chosen")
    private Integer E;
    @SerializedName("is_default_cover")
    private Integer F;
    @SerializedName("is_small_face")
    private Integer G;
    @SerializedName("is_single_face")
    private Integer H;
    @SerializedName("face_scan_date")
    private Long I;
    @SerializedName("group_date")
    private Long J;
    @SerializedName("is_manual")
    private Integer K;
    @SerializedName("manual_date")
    private Long L;
    @SerializedName("model_version")
    private Integer M;
    @SerializedName("is_group_on_cloud")
    private Integer N;
    @SerializedName("face_visible")
    private Integer O;
    @SerializedName("face_removable")
    private Integer P;
    @SerializedName("handle_state")
    private Integer Q;
    @SerializedName("face_landmark")
    private String R;
    @SerializedName("face_landmark_visible")
    private String S;
    @SerializedName("face_quality")
    private Integer T;
    @SerializedName("eye_open_width")
    private Float U;
    @SerializedName("face_pixel_mean")
    private Float V;
    @SerializedName("face_expression_score")
    private Float W;
    @SerializedName("expression_detail")
    private Integer X;
    @SerializedName("emotion")
    private Integer Y;
    @SerializedName("happy_score")
    private Float Z;
    @SerializedName("face_cover_score")
    private Float a0;
    @SerializedName("face_cover_expression")
    private Float b0;
    @SerializedName("custom_relation")
    private String d0;
    @SerializedName("group_name")
    private String l;
    @SerializedName("group_visible")
    private Integer m;
    @SerializedName("has_big_face")
    private Integer n;
    @SerializedName("feature")
    private String o;
    @SerializedName("score")
    private Float p;
    @SerializedName("yaw")
    private Float q;
    @SerializedName("pitch")
    private Float r;
    @SerializedName("roll")
    private Float s;
    @SerializedName("eye_dist")
    private Float t;
    @SerializedName("age")
    private Integer u;
    @SerializedName("sex")
    private Integer v;
    @SerializedName("race")
    private Integer w;
    @SerializedName("skin")
    private Integer x;
    @SerializedName("luminance")
    private Float y;
    @SerializedName("rect_left")
    private Integer z;
    @SerializedName("_data")
    private String d = "";
    @SerializedName("media_type")
    private Integer e = 0;
    @SerializedName("invalid")
    private Integer f = 0;
    @SerializedName("is_recycled")
    private Integer g = 0;
    @SerializedName("no_face")
    private Integer h = 0;
    @SerializedName("thumb_width")
    private Integer i = 0;
    @SerializedName("thumb_height")
    private Integer j = 0;
    @SerializedName("group_id")
    private Long k = 0L;
    @SerializedName("relation_type")
    private Integer c0 = 1;
    @SerializedName("is_hide")
    private Integer e0 = 0;

    @Override // com.oplus.aiunit.vision.pk1
    public final ContentValues a() {
        byte[] bArr;
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", this.d);
        contentValues.put("media_type", this.e);
        contentValues.put("invalid", this.f);
        contentValues.put("is_recycled", this.g);
        contentValues.put("no_face", this.h);
        contentValues.put("thumb_width", this.i);
        contentValues.put("thumb_height", this.j);
        contentValues.put("group_id", this.k);
        contentValues.put("group_name", this.l);
        contentValues.put("group_visible", this.m);
        contentValues.put("has_big_face", this.n);
        contentValues.put("score", this.p);
        contentValues.put("yaw", this.q);
        contentValues.put("pitch", this.r);
        contentValues.put("roll", this.s);
        contentValues.put("eye_dist", this.t);
        contentValues.put("age", this.u);
        contentValues.put("sex", this.v);
        contentValues.put("race", this.w);
        contentValues.put("skin", this.x);
        contentValues.put("luminance", this.y);
        contentValues.put("rect_left", this.z);
        contentValues.put("rect_top", this.A);
        contentValues.put("rect_right", this.B);
        contentValues.put("rect_bottom", this.C);
        contentValues.put("best_score", this.D);
        contentValues.put("is_chosen", this.E);
        contentValues.put("is_default_cover", this.F);
        contentValues.put("is_small_face", this.G);
        contentValues.put("is_single_face", this.H);
        contentValues.put("face_scan_date", this.I);
        contentValues.put("group_date", this.J);
        contentValues.put("is_manual", this.K);
        contentValues.put("manual_date", this.L);
        contentValues.put("is_group_on_cloud", this.N);
        contentValues.put("face_visible", this.O);
        contentValues.put("face_removable", this.P);
        contentValues.put("handle_state", this.Q);
        contentValues.put("face_landmark", this.R);
        String str = this.S;
        if (str != null) {
            bArr = d(str);
        } else {
            bArr = null;
        }
        contentValues.put("face_landmark_visible", bArr);
        contentValues.put("face_quality", this.T);
        contentValues.put("eye_open_width", this.U);
        contentValues.put("face_pixel_mean", this.V);
        contentValues.put("face_expression_score", this.W);
        contentValues.put("expression_detail", this.X);
        contentValues.put("happy_score", this.Z);
        contentValues.put("emotion", this.Y);
        contentValues.put("face_cover_score", this.a0);
        contentValues.put("face_cover_expression", this.b0);
        contentValues.put("relation_type", this.c0);
        contentValues.put("custom_relation", this.d0);
        contentValues.put("is_hide", this.e0);
        String str2 = this.o;
        if (str2 != null) {
            byte[] d = d(str2);
            contentValues.put("feature", d);
            if (d != null) {
                contentValues.put("model_version", this.M);
            } else {
                contentValues.put("model_version", (Integer) 0);
                Unit unit = Unit.INSTANCE;
            }
        } else {
            contentValues.put("feature", str2);
            contentValues.put("model_version", this.M);
            Unit unit2 = Unit.INSTANCE;
        }
        return contentValues;
    }

    public final byte[] d(String str) {
        Object obj;
        List list = StringsKt__StringsKt.split$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, "[", "", false, 4, (Object) null), "]", "", false, 4, (Object) null), new String[]{", "}, false, 0, 6, (Object) null);
        int size = list.size();
        byte[] bArr = new byte[size];
        try {
            Result.Companion companion = Result.Companion;
            int i = 0;
            int i2 = 0;
            while (i < size) {
                byte b = bArr[i];
                bArr[i2] = (byte) Integer.parseInt((String) list.get(i2));
                i++;
                i2++;
            }
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r7 = Result.m102exceptionOrNullimpl(obj);
        if (r7 == null) {
            return bArr;
        }
        kg8.o("FaceBRData", "arrayStringToByteArray, parse fail, feature String is " + str + ", ", r7);
        return null;
    }

    public final String e() {
        return this.d;
    }

    public final Long f() {
        return this.k;
    }

    public final void g(Cursor cursor) {
        byte[] bArr;
        String str;
        byte[] bArr2;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.d = cursor.getString(cursor.getColumnIndex("_data"));
        this.e = k03.a(cursor, "media_type");
        this.f = k03.a(cursor, "invalid");
        this.g = k03.a(cursor, "is_recycled");
        this.h = k03.a(cursor, "no_face");
        this.i = k03.a(cursor, "thumb_width");
        this.j = k03.a(cursor, "thumb_height");
        this.k = Long.valueOf(cursor.getLong(cursor.getColumnIndex("group_id")));
        this.l = cursor.getString(cursor.getColumnIndex("group_name"));
        this.m = k03.a(cursor, "group_visible");
        this.n = k03.a(cursor, "has_big_face");
        int columnIndex = cursor.getColumnIndex("feature");
        String str2 = null;
        if (cursor.isNull(columnIndex)) {
            bArr = null;
        } else {
            bArr = cursor.getBlob(columnIndex);
        }
        if (bArr != null) {
            str = Arrays.toString(bArr);
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        } else {
            str = null;
        }
        this.o = str;
        this.p = zm7.a(cursor, "score");
        this.q = zm7.a(cursor, "yaw");
        this.r = zm7.a(cursor, "pitch");
        this.s = zm7.a(cursor, "roll");
        this.t = zm7.a(cursor, "eye_dist");
        this.u = k03.a(cursor, "age");
        this.v = k03.a(cursor, "sex");
        this.w = k03.a(cursor, "race");
        this.x = k03.a(cursor, "skin");
        this.y = zm7.a(cursor, "luminance");
        this.z = k03.a(cursor, "rect_left");
        this.A = k03.a(cursor, "rect_top");
        this.B = k03.a(cursor, "rect_right");
        this.C = k03.a(cursor, "rect_bottom");
        this.D = zm7.a(cursor, "best_score");
        this.E = k03.a(cursor, "is_chosen");
        this.F = k03.a(cursor, "is_default_cover");
        this.G = k03.a(cursor, "is_small_face");
        this.H = k03.a(cursor, "is_single_face");
        this.I = Long.valueOf(cursor.getLong(cursor.getColumnIndex("face_scan_date")));
        this.J = Long.valueOf(cursor.getLong(cursor.getColumnIndex("group_date")));
        this.K = k03.a(cursor, "is_manual");
        this.L = Long.valueOf(cursor.getLong(cursor.getColumnIndex("manual_date")));
        this.M = k03.a(cursor, "model_version");
        this.N = k03.a(cursor, "is_group_on_cloud");
        this.O = k03.a(cursor, "face_visible");
        this.P = k03.a(cursor, "face_removable");
        this.Q = k03.a(cursor, "handle_state");
        this.R = cursor.getString(cursor.getColumnIndex("face_landmark"));
        int columnIndex2 = cursor.getColumnIndex("face_landmark_visible");
        if (cursor.isNull(columnIndex2)) {
            bArr2 = null;
        } else {
            bArr2 = cursor.getBlob(columnIndex2);
        }
        if (bArr2 != null) {
            str2 = Arrays.toString(bArr2);
            Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        }
        this.S = str2;
        this.T = k03.a(cursor, "face_quality");
        this.U = zm7.a(cursor, "eye_open_width");
        this.V = zm7.a(cursor, "face_pixel_mean");
        this.W = zm7.a(cursor, "face_expression_score");
        this.X = k03.a(cursor, "expression_detail");
        this.Z = zm7.a(cursor, "happy_score");
        this.Y = k03.a(cursor, "emotion");
        this.a0 = zm7.a(cursor, "face_cover_score");
        this.b0 = zm7.a(cursor, "face_cover_expression");
        this.c0 = k03.a(cursor, "relation_type");
        this.d0 = cursor.getString(cursor.getColumnIndex("custom_relation"));
        this.e0 = k03.a(cursor, "is_hide");
    }

    public final void h(Long l) {
        this.k = l;
    }
}
