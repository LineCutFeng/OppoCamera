package com.oplus.aiunit.eraser.data;

import com.oplus.aiunit.core.protocol.ValueType;
import com.oplus.aiunit.core.utils.AILog;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class ImplicitWaterMaskItem implements ValueType {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public String f1673a;
    public String b;
    public String c;
    public String d;
    public String e;

    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final ImplicitWaterMaskItem fromJson(String str) {
            if (str == null) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string = jSONObject.getString("input_text");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = jSONObject.getString("x");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = jSONObject.getString("y");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = jSONObject.getString("width");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String string5 = jSONObject.getString("height");
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                return new ImplicitWaterMaskItem(string, string2, string3, string4, string5);
            } catch (Exception e) {
                String message = e.getMessage();
                AILog.e("ImplicitWaterMaskItem", "fromJson err. " + str + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + message);
                return null;
            }
        }
    }

    public ImplicitWaterMaskItem(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "input_text");
        Intrinsics.checkNotNullParameter(str2, "x");
        Intrinsics.checkNotNullParameter(str3, "y");
        Intrinsics.checkNotNullParameter(str4, "width");
        Intrinsics.checkNotNullParameter(str5, "height");
        this.f1673a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public final String getHeight() {
        return this.e;
    }

    public final String getInput_text() {
        return this.f1673a;
    }

    public final String getWidth() {
        return this.d;
    }

    public final String getX() {
        return this.b;
    }

    public final String getY() {
        return this.c;
    }

    public final void setHeight(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.e = str;
    }

    public final void setInput_text(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f1673a = str;
    }

    public final void setWidth(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.d = str;
    }

    public final void setX(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.b = str;
    }

    public final void setY(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.c = str;
    }

    @Override // com.oplus.aiunit.core.protocol.ValueType
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("input_text", this.f1673a);
        jSONObject.put("x", this.b);
        jSONObject.put("y", this.c);
        jSONObject.put("width", this.d);
        jSONObject.put("height", this.e);
        return jSONObject;
    }

    public String toString() {
        try {
            String jSONObject = toJson().toString(0);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
            return jSONObject;
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }
}
