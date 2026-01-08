package com.oplus.aiunit.eraser.data;

import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.aiunit.vision.bl2;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class InpaintingResult {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f1674a;
    public int b = -1;
    public int c = -1;
    public String d;

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final InpaintingResult fromJson(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "jsonStr");
            AILog.d("InpaintingResult", "jsonStr = " + str);
            try {
                JSONObject jSONObject = new JSONObject(str);
                int optInt = jSONObject.optInt("code", -1);
                int optInt2 = jSONObject.optInt("specificCode", -1);
                String optString = jSONObject.optString(NotificationCompat.CATEGORY_MESSAGE);
                InpaintingResult inpaintingResult = new InpaintingResult();
                inpaintingResult.setCode(optInt);
                inpaintingResult.setMsg(optString);
                inpaintingResult.setSpecificCode(optInt2);
                return inpaintingResult;
            } catch (Exception e) {
                String message = e.getMessage();
                AILog.e("InpaintingResult", "fromJson err. " + message);
                InpaintingResult inpaintingResult2 = new InpaintingResult();
                inpaintingResult2.setCode(i);
                inpaintingResult2.setMsg("InpaintingResult(code = " + i + ")");
                return inpaintingResult2;
            }
        }
    }

    @JvmStatic
    public static final InpaintingResult fromJson(int i, String str) {
        return Companion.fromJson(i, str);
    }

    public final int getCode() {
        return this.c;
    }

    public final Bitmap getImg() {
        return this.f1674a;
    }

    public final String getMsg() {
        return this.d;
    }

    public final int getSpecificCode() {
        return this.b;
    }

    public final void setCode(int i) {
        this.c = i;
    }

    public final void setImg(Bitmap bitmap) {
        this.f1674a = bitmap;
    }

    public final void setMsg(String str) {
        this.d = str;
    }

    public final void setSpecificCode(int i) {
        this.b = i;
    }

    public String toString() {
        Integer num;
        Integer num2;
        int i = this.c;
        int i2 = this.b;
        String str = this.d;
        Bitmap bitmap = this.f1674a;
        Bitmap.Config config = null;
        if (bitmap != null) {
            num = Integer.valueOf(bitmap.getWidth());
        } else {
            num = null;
        }
        Bitmap bitmap2 = this.f1674a;
        if (bitmap2 != null) {
            num2 = Integer.valueOf(bitmap2.getHeight());
        } else {
            num2 = null;
        }
        Bitmap bitmap3 = this.f1674a;
        if (bitmap3 != null) {
            config = bitmap3.getConfig();
        }
        StringBuilder a2 = bl2.a("{code = ", i, " , specificCode = ", i2, " , msg = ");
        a2.append(str);
        a2.append(", img = ");
        a2.append(num);
        a2.append(", ");
        a2.append(num2);
        a2.append(", ");
        a2.append(config);
        return a2.toString();
    }
}
