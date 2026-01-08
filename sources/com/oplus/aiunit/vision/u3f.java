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

/* compiled from: PetBRData.kt */
@SuppressLint({HttpHeaders.RANGE})
@SourceDebugExtension({"SMAP\nPetBRData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PetBRData.kt\ncom/oplus/gallery/phoneclonepage/br/bean/PetBRData\n+ 2 Cursor.kt\nandroidx/core/database/CursorKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,225:1\n34#2:226\n13384#3,3:227\n*S KotlinDebug\n*F\n+ 1 PetBRData.kt\ncom/oplus/gallery/phoneclonepage/br/bean/PetBRData\n*L\n130#1:226\n211#1:227,3\n*E\n"})
/* loaded from: classes9.dex */
public final class u3f extends pk1 {
    @SerializedName("thumb_width")
    private Integer h;
    @SerializedName("group_name")
    private String k;
    @SerializedName("custom_relation")
    private String m;
    @SerializedName("feature")
    private String o;
    @SerializedName("score")
    private Float p;
    @SerializedName("final_score")
    private Float q;
    @SerializedName("pet_cover_score")
    private Float s;
    @SerializedName("pet_cover_weight")
    private Float t;
    @SerializedName("_data")
    private String d = "";
    @SerializedName("media_type")
    private Integer e = 0;
    @SerializedName("invalid")
    private Integer f = 0;
    @SerializedName("is_recycled")
    private Integer g = 0;
    @SerializedName("thumb_height")
    private Integer i = 0;
    @SerializedName("group_id")
    private Integer j = 0;
    @SerializedName("relation_type")
    private Integer l = 1;
    @SerializedName("is_hide")
    private Integer n = 0;
    @SerializedName("appear_mul")
    private Integer r = 0;
    @SerializedName("rect_left")
    private Integer u = 0;
    @SerializedName("rect_top")
    private Integer v = 0;
    @SerializedName("rect_right")
    private Integer w = 0;
    @SerializedName("rect_bottom")
    private Integer x = 0;
    @SerializedName("is_default_cover")
    private Integer y = 0;
    @SerializedName("is_chosen")
    private Integer z = 0;
    @SerializedName("scan_date")
    private Integer A = 0;
    @SerializedName("group_date")
    private Integer B = 0;
    @SerializedName("is_manual")
    private Integer C = 0;
    @SerializedName("manual_date")
    private Integer D = 0;
    @SerializedName("model_version")
    private Integer E = 0;

    public u3f() {
        Float valueOf = Float.valueOf(0.0f);
        this.p = valueOf;
        this.q = valueOf;
        this.s = valueOf;
        this.t = valueOf;
    }

    @Override // com.oplus.aiunit.vision.pk1
    public final ContentValues a() {
        Object obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("_data", this.d);
        contentValues.put("media_type", this.e);
        contentValues.put("invalid", this.f);
        contentValues.put("is_recycled", this.g);
        contentValues.put("thumb_width", this.h);
        contentValues.put("thumb_height", this.i);
        contentValues.put("group_id", this.j);
        contentValues.put("group_name", this.k);
        contentValues.put("relation_type", this.l);
        contentValues.put("custom_relation", this.m);
        contentValues.put("is_hide", this.n);
        contentValues.put("score", this.p);
        contentValues.put("final_score", this.q);
        contentValues.put("appear_mul", this.r);
        contentValues.put("pet_cover_score", this.s);
        contentValues.put("pet_cover_weight", this.t);
        contentValues.put("rect_left", this.u);
        contentValues.put("rect_top", this.v);
        contentValues.put("rect_right", this.w);
        contentValues.put("rect_bottom", this.x);
        contentValues.put("is_default_cover", this.y);
        contentValues.put("is_chosen", this.z);
        contentValues.put("scan_date", this.A);
        contentValues.put("group_date", this.B);
        contentValues.put("is_manual", this.C);
        contentValues.put("manual_date", this.D);
        String str = this.o;
        if (str != null) {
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
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 != null) {
                kg8.m("PetBRData", 3, r4, new t3f(str));
                bArr = null;
            }
            contentValues.put("feature", bArr);
            if (bArr != null) {
                contentValues.put("model_version", this.E);
            } else {
                contentValues.put("model_version", (Integer) 0);
                Unit unit = Unit.INSTANCE;
            }
        } else {
            contentValues.put("feature", str);
            contentValues.put("model_version", this.E);
            Unit unit2 = Unit.INSTANCE;
        }
        return contentValues;
    }

    public final String d() {
        return this.d;
    }

    public final Integer e() {
        return this.j;
    }

    public final void f(Cursor cursor) {
        byte[] bArr;
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        this.d = cursor.getString(cursor.getColumnIndex("_data"));
        this.e = k03.a(cursor, "media_type");
        this.f = k03.a(cursor, "invalid");
        this.g = k03.a(cursor, "is_recycled");
        this.h = k03.a(cursor, "thumb_width");
        this.i = k03.a(cursor, "thumb_height");
        this.j = k03.a(cursor, "group_id");
        this.k = cursor.getString(cursor.getColumnIndex("group_name"));
        this.l = k03.a(cursor, "relation_type");
        this.m = cursor.getString(cursor.getColumnIndex("custom_relation"));
        this.n = k03.a(cursor, "is_hide");
        int columnIndex = cursor.getColumnIndex("feature");
        String str = null;
        if (cursor.isNull(columnIndex)) {
            bArr = null;
        } else {
            bArr = cursor.getBlob(columnIndex);
        }
        if (bArr != null) {
            str = Arrays.toString(bArr);
            Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        }
        this.o = str;
        this.p = zm7.a(cursor, "score");
        this.q = zm7.a(cursor, "final_score");
        this.r = k03.a(cursor, "appear_mul");
        this.s = zm7.a(cursor, "pet_cover_score");
        this.t = zm7.a(cursor, "pet_cover_weight");
        this.u = k03.a(cursor, "rect_left");
        this.v = k03.a(cursor, "rect_top");
        this.w = k03.a(cursor, "rect_right");
        this.x = k03.a(cursor, "rect_bottom");
        this.y = k03.a(cursor, "is_default_cover");
        this.z = k03.a(cursor, "is_chosen");
        this.A = k03.a(cursor, "scan_date");
        this.B = k03.a(cursor, "group_date");
        this.C = k03.a(cursor, "is_manual");
        this.D = k03.a(cursor, "manual_date");
        this.E = k03.a(cursor, "model_version");
    }

    public final void g(Integer num) {
        this.j = num;
    }
}
