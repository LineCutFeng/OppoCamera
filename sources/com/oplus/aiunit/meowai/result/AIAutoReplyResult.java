package com.oplus.aiunit.meowai.result;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.baidu.mapauto.auth.net.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010 \n\u0002\b\u0013\u0018\u0000 12\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b/\u00100J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0010\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0004\"\u0004\b\u0014\u0010\u0015R$\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0004\"\u0004\b\u0019\u0010\u0015R$\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u0004\"\u0004\b\u001d\u0010\u0015R*\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010*\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0012\u001a\u0004\b(\u0010\u0004\"\u0004\b)\u0010\u0015R\"\u0010.\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0007\u001a\u0004\b,\u0010\t\"\u0004\b-\u0010\u000b¨\u00062"}, d2 = {"Lcom/oplus/aiunit/meowai/result/AIAutoReplyResult;", "", "", "toString", "()Ljava/lang/String;", "", a.b, "I", "getCode", "()I", "setCode", "(I)V", "code", "b", "getSpecificCode", "setSpecificCode", "specificCode", "c", "Ljava/lang/String;", "getRequest_id", "setRequest_id", "(Ljava/lang/String;)V", "request_id", "d", "getSession_id", "setSession_id", "session_id", "e", "getMsg", "setMsg", NotificationCompat.CATEGORY_MESSAGE, "", "f", "Ljava/util/List;", "getReplyList", "()Ljava/util/List;", "setReplyList", "(Ljava/util/List;)V", "replyList", "g", "getJsonStr", "setJsonStr", "jsonStr", "h", "getRefuseCode", "setRefuseCode", "refuseCode", "<init>", "()V", "Companion", "Detector_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes7.dex */
public final class AIAutoReplyResult {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public int f1714a = -1;
    public int b = -1;
    public String c;
    public String d;
    public String e;
    public List f;
    public String g;
    public int h;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/meowai/result/AIAutoReplyResult$Companion;", "", "", "jsonStr", "Lcom/oplus/aiunit/meowai/result/AIAutoReplyResult;", "fromJson", "(Ljava/lang/String;)Lcom/oplus/aiunit/meowai/result/AIAutoReplyResult;", "TAG", "Ljava/lang/String;", "Detector_release"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final AIAutoReplyResult fromJson(String str) {
            Exception e;
            int i;
            JSONObject jSONObject;
            Intrinsics.checkNotNullParameter(str, "jsonStr");
            int i2 = -1;
            if (str.length() != 0 && !str.equals("")) {
                try {
                    JSONObject jSONObject2 = new JSONObject(str);
                    i = jSONObject2.optInt("code", -1);
                    try {
                        i2 = jSONObject2.optInt("specificCode", -1);
                        String optString = jSONObject2.optString("request_id");
                        String optString2 = jSONObject2.optString("session_id");
                        String optString3 = jSONObject2.optString("message");
                        int optInt = jSONObject2.optInt("refuseCode");
                        JSONObject optJSONObject = jSONObject2.optJSONObject("data");
                        if (optJSONObject != null) {
                            jSONObject = optJSONObject.optJSONObject("data");
                        } else {
                            jSONObject = null;
                        }
                        ArrayList arrayList = new ArrayList();
                        if (jSONObject != null) {
                            Iterator<String> keys = jSONObject.keys();
                            while (keys.hasNext()) {
                                arrayList.add(jSONObject.optString(keys.next(), ""));
                            }
                        }
                        AIAutoReplyResult aIAutoReplyResult = new AIAutoReplyResult();
                        aIAutoReplyResult.setCode(i);
                        aIAutoReplyResult.setSpecificCode(i2);
                        aIAutoReplyResult.setMsg(optString3);
                        aIAutoReplyResult.setRequest_id(optString);
                        aIAutoReplyResult.setSession_id(optString2);
                        aIAutoReplyResult.setReplyList(arrayList);
                        aIAutoReplyResult.setRefuseCode(optInt);
                        aIAutoReplyResult.setJsonStr(str);
                        return aIAutoReplyResult;
                    } catch (Exception e2) {
                        e = e2;
                        Log.e("AIAutoReplyResult", "fromJson err. " + e.getMessage(), e);
                        AIAutoReplyResult aIAutoReplyResult2 = new AIAutoReplyResult();
                        aIAutoReplyResult2.setCode(i);
                        aIAutoReplyResult2.setSpecificCode(i2);
                        aIAutoReplyResult2.setMsg("AIAutoReplyResult(code = " + aIAutoReplyResult2.getCode() + ')');
                        return aIAutoReplyResult2;
                    }
                } catch (Exception e3) {
                    e = e3;
                    i = -1;
                }
            } else {
                AIAutoReplyResult aIAutoReplyResult3 = new AIAutoReplyResult();
                aIAutoReplyResult3.setCode(-1);
                aIAutoReplyResult3.setSpecificCode(-1);
                aIAutoReplyResult3.setMsg("AIAutoReplyResult(code = " + aIAutoReplyResult3.getCode() + ')');
                return aIAutoReplyResult3;
            }
        }
    }

    @JvmStatic
    public static final AIAutoReplyResult fromJson(String str) {
        return Companion.fromJson(str);
    }

    public final int getCode() {
        return this.f1714a;
    }

    public final String getJsonStr() {
        return this.g;
    }

    public final String getMsg() {
        return this.e;
    }

    public final int getRefuseCode() {
        return this.h;
    }

    public final List<String> getReplyList() {
        return this.f;
    }

    public final String getRequest_id() {
        return this.c;
    }

    public final String getSession_id() {
        return this.d;
    }

    public final int getSpecificCode() {
        return this.b;
    }

    public final void setCode(int i) {
        this.f1714a = i;
    }

    public final void setJsonStr(String str) {
        this.g = str;
    }

    public final void setMsg(String str) {
        this.e = str;
    }

    public final void setRefuseCode(int i) {
        this.h = i;
    }

    public final void setReplyList(List<String> list) {
        this.f = list;
    }

    public final void setRequest_id(String str) {
        this.c = str;
    }

    public final void setSession_id(String str) {
        this.d = str;
    }

    public final void setSpecificCode(int i) {
        this.b = i;
    }

    public String toString() {
        return "AIAutoReplyResult: code: " + this.f1714a + ", request_id: " + this.c + ", session_id: " + this.d + ", msg: " + this.e + ", replyList: " + this.f + ", refuseCode: " + this.h;
    }
}
