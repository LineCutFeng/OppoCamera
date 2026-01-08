package com.oplus.aiunit.vision.result.picture;

import com.oplus.aiunit.core.protocol.ValueType;
import com.oplus.aiunit.vision.it1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ImplicitWaterMaskItem.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016R\u001a\u0010\u0007\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/ImplicitWaterMaskItem;", "Lcom/oplus/aiunit/core/protocol/ValueType;", "input_text", "", "x", "y", "width", "height", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getHeight", "()Ljava/lang/String;", "setHeight", "(Ljava/lang/String;)V", "getInput_text", "setInput_text", "getWidth", "setWidth", "getX", "setX", "getY", "setY", "toJson", "Lorg/json/JSONObject;", "toString", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ImplicitWaterMaskItem implements ValueType {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public String f9424a;
    public String b;
    public String c;
    public String d;
    public String e;

    /* compiled from: ImplicitWaterMaskItem.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/ImplicitWaterMaskItem$Companion;", "", "()V", "TAG", "", "fromJson", "Lcom/oplus/aiunit/vision/result/picture/ImplicitWaterMaskItem;", "jsonString", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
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
                StringBuilder sb = new StringBuilder("fromJson err. ");
                sb.append(str);
                sb.append(' ');
                it1.b(e, sb, "ImplicitWaterMaskItem");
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
        this.f9424a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
    }

    public final String getHeight() {
        return this.e;
    }

    public final String getInput_text() {
        return this.f9424a;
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
        this.f9424a = str;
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
        jSONObject.put("input_text", this.f9424a);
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
