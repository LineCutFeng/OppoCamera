package com.oplus.aiunit.eraser.data;

import android.graphics.Bitmap;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.nx9;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class SuperResolutionResult {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public int f1681a = -1;
    public int b = -1;
    public String c;
    public String d;
    public Bitmap e;

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final SuperResolutionResult fromJson(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "jsonStr");
            try {
                AILog.d("SuperResolutionResult", "jsonStr = " + str);
                JSONObject jSONObject = new JSONObject(str);
                int optInt = jSONObject.optInt("code", 0);
                int optInt2 = jSONObject.optInt("specificCode", -1);
                String optString = jSONObject.optString("message", "default");
                SuperResolutionResult superResolutionResult = new SuperResolutionResult();
                superResolutionResult.setCode(optInt);
                superResolutionResult.setSpecificCode(optInt2);
                superResolutionResult.setMsg(optString);
                superResolutionResult.setJsonStr(str);
                return superResolutionResult;
            } catch (Exception e) {
                String message = e.getMessage();
                AILog.e("SuperResolutionResult", "fromJson err. " + message);
                SuperResolutionResult superResolutionResult2 = new SuperResolutionResult();
                superResolutionResult2.setCode(i);
                int code = superResolutionResult2.getCode();
                superResolutionResult2.setMsg("SuperResolutionResult(code = " + code + ")");
                return superResolutionResult2;
            }
        }
    }

    @JvmStatic
    public static final SuperResolutionResult fromJson(int i, String str) {
        return Companion.fromJson(i, str);
    }

    public final Bitmap getBitmap() {
        return this.e;
    }

    public final int getCode() {
        return this.f1681a;
    }

    public final String getJsonStr() {
        return this.d;
    }

    public final String getMsg() {
        return this.c;
    }

    public final int getSpecificCode() {
        return this.b;
    }

    public final void setBitmap(Bitmap bitmap) {
        this.e = bitmap;
    }

    public final void setCode(int i) {
        this.f1681a = i;
    }

    public final void setJsonStr(String str) {
        this.d = str;
    }

    public final void setMsg(String str) {
        this.c = str;
    }

    public final void setSpecificCode(int i) {
        this.b = i;
    }

    public String toString() {
        String str = this.d;
        if (str == null) {
            return nx9.a("SuperResolutionResult(code = ", this.f1681a, ", specificCode = ", this.b, ")");
        }
        return str;
    }
}
