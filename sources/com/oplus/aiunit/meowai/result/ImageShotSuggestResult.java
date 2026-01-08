package com.oplus.aiunit.meowai.result;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.baidu.mapauto.auth.net.a;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0006\n\u0002\b\u000b\u0018\u0000 12\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b/\u00100J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0010\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0004\"\u0004\b\u001c\u0010\u001dR$\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u0004\"\u0004\b!\u0010\u001dR\"\u0010&\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0007\u001a\u0004\b$\u0010\t\"\u0004\b%\u0010\u000bR\"\u0010.\u001a\u00020'8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00062"}, d2 = {"Lcom/oplus/aiunit/meowai/result/ImageShotSuggestResult;", "", "", "toString", "()Ljava/lang/String;", "", a.b, "I", "getCode", "()I", "setCode", "(I)V", "code", "b", "getSpecificCode", "setSpecificCode", "specificCode", "Landroid/graphics/Bitmap;", "c", "Landroid/graphics/Bitmap;", "getImg", "()Landroid/graphics/Bitmap;", "setImg", "(Landroid/graphics/Bitmap;)V", "img", "d", "Ljava/lang/String;", "getMsg", "setMsg", "(Ljava/lang/String;)V", NotificationCompat.CATEGORY_MESSAGE, "e", "getJsonStr", "setJsonStr", "jsonStr", "f", "getRefuseCode", "setRefuseCode", "refuseCode", "", "g", "D", "getZoom", "()D", "setZoom", "(D)V", "zoom", "<init>", "()V", "Companion", "Detector_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes7.dex */
public final class ImageShotSuggestResult {
    public static final Companion Companion = new Companion(null);
    public Bitmap c;
    public String d;
    public String e;
    public int f;

    /* renamed from: a  reason: collision with root package name */
    public int f1724a = -1;
    public int b = -1;
    public double g = 1.0d;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/meowai/result/ImageShotSuggestResult$Companion;", "", "", "jsonStr", "Lcom/oplus/aiunit/meowai/result/ImageShotSuggestResult;", "fromJson", "(Ljava/lang/String;)Lcom/oplus/aiunit/meowai/result/ImageShotSuggestResult;", "TAG", "Ljava/lang/String;", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final ImageShotSuggestResult fromJson(String str) {
            Exception e;
            int i;
            int optInt;
            Double d;
            double d2;
            Intrinsics.checkNotNullParameter(str, "jsonStr");
            int i2 = -1;
            if (str.length() != 0 && !str.equals("")) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    i = jSONObject.optInt("code", -1);
                    try {
                        optInt = jSONObject.optInt("specificCode", -1);
                    } catch (Exception e2) {
                        e = e2;
                    }
                    try {
                        int optInt2 = jSONObject.optInt("refuseCode", -1);
                        String optString = jSONObject.optString("message");
                        JSONObject optJSONObject = jSONObject.optJSONObject("data");
                        if (optJSONObject != null) {
                            d = Double.valueOf(optJSONObject.optDouble("zoom"));
                        } else {
                            d = null;
                        }
                        ImageShotSuggestResult imageShotSuggestResult = new ImageShotSuggestResult();
                        imageShotSuggestResult.setCode(i);
                        imageShotSuggestResult.setSpecificCode(optInt);
                        imageShotSuggestResult.setMsg(optString);
                        if (d != null) {
                            d2 = d.doubleValue();
                        } else {
                            d2 = 1.0d;
                        }
                        imageShotSuggestResult.setZoom(d2);
                        imageShotSuggestResult.setJsonStr(str);
                        imageShotSuggestResult.setRefuseCode(optInt2);
                        return imageShotSuggestResult;
                    } catch (Exception e3) {
                        e = e3;
                        i2 = optInt;
                        Log.e("ImageSuggestionResult", "fromJson err. " + e.getMessage());
                        ImageShotSuggestResult imageShotSuggestResult2 = new ImageShotSuggestResult();
                        imageShotSuggestResult2.setCode(i);
                        imageShotSuggestResult2.setSpecificCode(i2);
                        imageShotSuggestResult2.setMsg("ImageSuggestionResult(code = " + imageShotSuggestResult2.getCode() + ')');
                        return imageShotSuggestResult2;
                    }
                } catch (Exception e4) {
                    e = e4;
                    i = -1;
                }
            } else {
                ImageShotSuggestResult imageShotSuggestResult3 = new ImageShotSuggestResult();
                imageShotSuggestResult3.setCode(-1);
                imageShotSuggestResult3.setSpecificCode(-1);
                imageShotSuggestResult3.setMsg("ImageSuggestionResult(code = " + imageShotSuggestResult3.getCode() + ')');
                return imageShotSuggestResult3;
            }
        }
    }

    @JvmStatic
    public static final ImageShotSuggestResult fromJson(String str) {
        return Companion.fromJson(str);
    }

    public final int getCode() {
        return this.f1724a;
    }

    public final Bitmap getImg() {
        return this.c;
    }

    public final String getJsonStr() {
        return this.e;
    }

    public final String getMsg() {
        return this.d;
    }

    public final int getRefuseCode() {
        return this.f;
    }

    public final int getSpecificCode() {
        return this.b;
    }

    public final double getZoom() {
        return this.g;
    }

    public final void setCode(int i) {
        this.f1724a = i;
    }

    public final void setImg(Bitmap bitmap) {
        this.c = bitmap;
    }

    public final void setJsonStr(String str) {
        this.e = str;
    }

    public final void setMsg(String str) {
        this.d = str;
    }

    public final void setRefuseCode(int i) {
        this.f = i;
    }

    public final void setSpecificCode(int i) {
        this.b = i;
    }

    public final void setZoom(double d) {
        this.g = d;
    }

    public String toString() {
        Integer num;
        Integer num2;
        Bitmap.Config config;
        StringBuilder sb = new StringBuilder("ImageSuggestionResult: code: ");
        sb.append(this.f1724a);
        sb.append(", specificCode: ");
        sb.append(this.b);
        sb.append(", zoom: ");
        sb.append(this.g);
        sb.append(", img = ");
        Bitmap bitmap = this.c;
        String str = null;
        if (bitmap != null) {
            num = Integer.valueOf(bitmap.getWidth());
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        Bitmap bitmap2 = this.c;
        if (bitmap2 != null) {
            num2 = Integer.valueOf(bitmap2.getHeight());
        } else {
            num2 = null;
        }
        sb.append(num2);
        sb.append(FileHighlighter.PARAMS_DIVIDER);
        Bitmap bitmap3 = this.c;
        if (!(bitmap3 == null || (config = bitmap3.getConfig()) == null)) {
            str = config.name();
        }
        sb.append(str);
        return sb.toString();
    }
}
