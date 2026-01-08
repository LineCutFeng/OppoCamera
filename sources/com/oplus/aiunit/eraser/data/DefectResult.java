package com.oplus.aiunit.eraser.data;

import android.graphics.Bitmap;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.bl2;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class DefectResult {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f1670a;
    public int b = -1;
    public int c = -1;
    public int d = -1;
    public int e = -1;
    public String f;

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final DefectResult fromJson(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "jsonStr");
            try {
                AILog.d("DefectResult", "jsonStr = " + str);
                JSONObject jSONObject = new JSONObject(str);
                int optInt = jSONObject.optInt("isReflectionFlag", -1);
                int optInt2 = jSONObject.optInt("isBlurFlag", -1);
                int optInt3 = jSONObject.optInt("isPasserbyFlag", -1);
                int optInt4 = jSONObject.optInt("isRelightFlag", -1);
                AILog.d("DefectResult", "isReLightFlag = " + optInt4);
                DefectResult defectResult = new DefectResult();
                defectResult.setReflectionFlag(optInt);
                defectResult.setBlurFlag(optInt2);
                defectResult.setPasserbyFlag(optInt3);
                defectResult.setReLightFlag(optInt4);
                defectResult.setJsonStr(str);
                return defectResult;
            } catch (Exception e) {
                String message = e.getMessage();
                AILog.e("DefectResult", "fromJson err. " + message);
                return new DefectResult();
            }
        }
    }

    @JvmStatic
    public static final DefectResult fromJson(int i, String str) {
        return Companion.fromJson(i, str);
    }

    public final Bitmap getBitmap() {
        return this.f1670a;
    }

    public final String getJsonStr() {
        return this.f;
    }

    public final int isBlurFlag() {
        return this.c;
    }

    public final int isPasserbyFlag() {
        return this.d;
    }

    public final int isReLightFlag() {
        return this.e;
    }

    public final int isReflectionFlag() {
        return this.b;
    }

    public final void setBitmap(Bitmap bitmap) {
        this.f1670a = bitmap;
    }

    public final void setBlurFlag(int i) {
        this.c = i;
    }

    public final void setJsonStr(String str) {
        this.f = str;
    }

    public final void setPasserbyFlag(int i) {
        this.d = i;
    }

    public final void setReLightFlag(int i) {
        this.e = i;
    }

    public final void setReflectionFlag(int i) {
        this.b = i;
    }

    public String toString() {
        String str = this.f;
        if (str != null) {
            return str;
        }
        int i = this.c;
        int i2 = this.b;
        int i3 = this.d;
        int i4 = this.e;
        StringBuilder a2 = bl2.a("DefectResult(isBlurFlag = ", i, " isReflectionFlag = ", i2, " isPasserbyFlag = ");
        a2.append(i3);
        a2.append(" isReLightFlag = ");
        a2.append(i4);
        a2.append(")");
        return a2.toString();
    }
}
