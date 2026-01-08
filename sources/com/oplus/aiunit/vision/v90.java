package com.oplus.aiunit.vision;

import android.graphics.RectF;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: WatermarkInfo.kt */
/* loaded from: classes9.dex */
public final class v90 {

    /* renamed from: a  reason: collision with root package name */
    public final String f11146a;
    public final String b;
    public final JSONObject c;
    public final WatermarkMasterStyle d;
    public final RectF e;
    public final RectF f;
    public final RectF g;

    public v90(String str, String str2, JSONObject jSONObject, WatermarkMasterStyle watermarkMasterStyle, RectF rectF, RectF rectF2, RectF rectF3) {
        this.f11146a = str;
        this.b = str2;
        this.c = jSONObject;
        this.d = watermarkMasterStyle;
        this.e = rectF;
        this.f = rectF2;
        this.g = rectF3;
    }

    public static v90 a(v90 v90, RectF rectF, RectF rectF2, RectF rectF3, int i) {
        String str;
        String str2;
        JSONObject jSONObject;
        WatermarkMasterStyle watermarkMasterStyle = null;
        if ((i & 1) != 0) {
            str = v90.f11146a;
        } else {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = v90.b;
        } else {
            str2 = null;
        }
        if ((i & 4) != 0) {
            jSONObject = v90.c;
        } else {
            jSONObject = null;
        }
        if ((i & 8) != 0) {
            watermarkMasterStyle = v90.d;
        }
        if ((i & 16) != 0) {
            rectF = v90.e;
        }
        if ((i & 32) != 0) {
            rectF2 = v90.f;
        }
        if ((i & 64) != 0) {
            rectF3 = v90.g;
        }
        v90.getClass();
        return new v90(str, str2, jSONObject, watermarkMasterStyle, rectF, rectF2, rectF3);
    }

    public final WatermarkMasterStyle b() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v90)) {
            return false;
        }
        v90 v90 = (v90) obj;
        if (Intrinsics.areEqual(this.f11146a, v90.f11146a) && Intrinsics.areEqual(this.b, v90.b) && Intrinsics.areEqual(this.c, v90.c) && Intrinsics.areEqual(this.d, v90.d) && Intrinsics.areEqual(this.e, v90.e) && Intrinsics.areEqual(this.f, v90.f) && Intrinsics.areEqual(this.g, v90.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = 0;
        String str = this.f11146a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i8 = i * 31;
        String str2 = this.b;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int i9 = (i8 + i2) * 31;
        JSONObject jSONObject = this.c;
        if (jSONObject == null) {
            i3 = 0;
        } else {
            i3 = jSONObject.hashCode();
        }
        int i10 = (i9 + i3) * 31;
        WatermarkMasterStyle watermarkMasterStyle = this.d;
        if (watermarkMasterStyle == null) {
            i4 = 0;
        } else {
            i4 = watermarkMasterStyle.hashCode();
        }
        int i11 = (i10 + i4) * 31;
        RectF rectF = this.e;
        if (rectF == null) {
            i5 = 0;
        } else {
            i5 = rectF.hashCode();
        }
        int i12 = (i11 + i5) * 31;
        RectF rectF2 = this.f;
        if (rectF2 == null) {
            i6 = 0;
        } else {
            i6 = rectF2.hashCode();
        }
        int i13 = (i12 + i6) * 31;
        RectF rectF3 = this.g;
        if (rectF3 != null) {
            i7 = rectF3.hashCode();
        }
        return i13 + i7;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AiWatermarkMasterParams(pluginName=");
        sb.append(this.f11146a);
        sb.append(", styleId=");
        sb.append(this.b);
        sb.append(", styleJsonObject=");
        sb.append(this.c);
        sb.append(", watermarkMasterStyle=");
        sb.append(this.d);
        sb.append(", overlayDisplayRectF=");
        sb.append(this.e);
        sb.append(", imageDisplayRectF=");
        sb.append(this.f);
        sb.append(", videoDisplayRectF=");
        return ou8.a(sb, this.g, ')');
    }

    public /* synthetic */ v90(String str, JSONObject jSONObject, WatermarkMasterStyle watermarkMasterStyle, RectF rectF, RectF rectF2, RectF rectF3, int i) {
        this((String) null, (i & 2) != 0 ? null : str, jSONObject, watermarkMasterStyle, (i & 16) != 0 ? null : rectF, (i & 32) != 0 ? null : rectF2, (i & 64) != 0 ? null : rectF3);
    }
}
