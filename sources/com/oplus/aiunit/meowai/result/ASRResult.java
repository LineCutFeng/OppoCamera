package com.oplus.aiunit.meowai.result;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.baidu.mapauto.auth.net.a;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0017\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\"\u0010#R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\r\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\bR$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0019\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R$\u0010\u001d\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R$\u0010!\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0010\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/meowai/result/ASRResult;", "", "", a.b, "I", "getCode", "()I", "setCode", "(I)V", "code", "b", "getSpecificCode", "setSpecificCode", "specificCode", "", "c", "Ljava/lang/String;", "getJsonStr", "()Ljava/lang/String;", "setJsonStr", "(Ljava/lang/String;)V", "jsonStr", "d", "getSourceText", "setSourceText", "sourceText", "e", "getTranslateText", "setTranslateText", "translateText", "f", "getMsg", "setMsg", NotificationCompat.CATEGORY_MESSAGE, "<init>", "()V", "Companion", "Detector_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes7.dex */
public final class ASRResult {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public int f1717a = -1;
    public int b = -1;
    public String c;
    public String d;
    public String e;
    public String f;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/meowai/result/ASRResult$Companion;", "", "", "jsonStr", "Lcom/oplus/aiunit/meowai/result/ASRResult;", "fromJson", "(Ljava/lang/String;)Lcom/oplus/aiunit/meowai/result/ASRResult;", "TAG", "Ljava/lang/String;", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final ASRResult fromJson(String str) {
            int i;
            int i2;
            Exception e;
            JSONObject jSONObject;
            String str2;
            Intrinsics.checkNotNullParameter(str, "jsonStr");
            int i3 = -1;
            if (str.length() != 0 && !str.equals("")) {
                try {
                    jSONObject = new JSONObject(str);
                    i = jSONObject.optInt("code", -1);
                } catch (Exception e2) {
                    e = e2;
                    i2 = -1;
                }
                try {
                    i3 = jSONObject.optInt("specificCode", -1);
                    if (i == 0) {
                        String optString = jSONObject.optString("message");
                        JSONObject optJSONObject = jSONObject.optJSONObject("data");
                        String str3 = null;
                        if (optJSONObject != null) {
                            str2 = optJSONObject.optString("source_text");
                        } else {
                            str2 = null;
                        }
                        if (optJSONObject != null) {
                            str3 = optJSONObject.optString("translate_text");
                        }
                        ASRResult aSRResult = new ASRResult();
                        aSRResult.setCode(i);
                        aSRResult.setSpecificCode(i3);
                        aSRResult.setJsonStr(str);
                        aSRResult.setSourceText(str2);
                        aSRResult.setTranslateText(str3);
                        aSRResult.setMsg(optString);
                        return aSRResult;
                    }
                } catch (Exception e3) {
                    e = e3;
                    i2 = i3;
                    i3 = i;
                    Log.e("ASRResult", "fromJson err. " + e.getMessage(), e);
                    i = i3;
                    i3 = i2;
                    ASRResult aSRResult2 = new ASRResult();
                    aSRResult2.setCode(i);
                    aSRResult2.setSpecificCode(i3);
                    aSRResult2.setMsg("PicFixResult(code = " + aSRResult2.getCode() + ')');
                    return aSRResult2;
                }
                ASRResult aSRResult2 = new ASRResult();
                aSRResult2.setCode(i);
                aSRResult2.setSpecificCode(i3);
                aSRResult2.setMsg("PicFixResult(code = " + aSRResult2.getCode() + ')');
                return aSRResult2;
            }
            ASRResult aSRResult3 = new ASRResult();
            aSRResult3.setCode(-1);
            aSRResult3.setSpecificCode(-1);
            aSRResult3.setMsg("PicFixResult(code = " + aSRResult3.getCode() + ')');
            return aSRResult3;
        }
    }

    @JvmStatic
    public static final ASRResult fromJson(String str) {
        return Companion.fromJson(str);
    }

    public final int getCode() {
        return this.f1717a;
    }

    public final String getJsonStr() {
        return this.c;
    }

    public final String getMsg() {
        return this.f;
    }

    public final String getSourceText() {
        return this.d;
    }

    public final int getSpecificCode() {
        return this.b;
    }

    public final String getTranslateText() {
        return this.e;
    }

    public final void setCode(int i) {
        this.f1717a = i;
    }

    public final void setJsonStr(String str) {
        this.c = str;
    }

    public final void setMsg(String str) {
        this.f = str;
    }

    public final void setSourceText(String str) {
        this.d = str;
    }

    public final void setSpecificCode(int i) {
        this.b = i;
    }

    public final void setTranslateText(String str) {
        this.e = str;
    }
}
