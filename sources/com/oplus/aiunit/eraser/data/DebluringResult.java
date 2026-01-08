package com.oplus.aiunit.eraser.data;

import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.onb;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class DebluringResult {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f1669a;
    public int b = -1;
    public int c = -1;
    public String d;
    public String e;

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final DebluringResult fromJson(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "jsonStr");
            try {
                AILog.d("DebluringResult", "jsonStr = " + str);
                JSONObject jSONObject = new JSONObject(str);
                int optInt = jSONObject.optInt("code", -1);
                int optInt2 = jSONObject.optInt("specificCode", -1);
                String optString = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
                DebluringResult debluringResult = new DebluringResult();
                debluringResult.setCode(optInt);
                debluringResult.setSpecificCode(optInt2);
                debluringResult.setMsg(optString);
                debluringResult.setJsonStr(str);
                return debluringResult;
            } catch (Exception e) {
                String message = e.getMessage();
                AILog.e("DebluringResult", "fromJson err. " + message);
                DebluringResult debluringResult2 = new DebluringResult();
                debluringResult2.setCode(i);
                int code = debluringResult2.getCode();
                debluringResult2.setMsg("DebluringResult(code = " + code + ")");
                return debluringResult2;
            }
        }
    }

    @JvmStatic
    public static final DebluringResult fromJson(int i, String str) {
        return Companion.fromJson(i, str);
    }

    public final Bitmap getBitmap() {
        return this.f1669a;
    }

    public final int getCode() {
        return this.b;
    }

    public final String getJsonStr() {
        return this.e;
    }

    public final String getMsg() {
        return this.d;
    }

    public final int getSpecificCode() {
        return this.c;
    }

    public final void setBitmap(Bitmap bitmap) {
        this.f1669a = bitmap;
    }

    public final void setCode(int i) {
        this.b = i;
    }

    public final void setJsonStr(String str) {
        this.e = str;
    }

    public final void setMsg(String str) {
        this.d = str;
    }

    public final void setSpecificCode(int i) {
        this.c = i;
    }

    public String toString() {
        String str = this.e;
        if (str == null) {
            return onb.a("DebluringResult(code = ", this.b, ")");
        }
        return str;
    }
}
