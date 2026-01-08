package com.oplus.aiunit.vision.result.picture;

import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LabelResult.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B/\b\u0000\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\b\u0010\u0011\u001a\u00020\u0007H\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/LabelResult;", "", "id", "", "score", "", "label", "", "enLabel", "(IFLjava/lang/String;Ljava/lang/String;)V", "getEnLabel", "()Ljava/lang/String;", "getId", "()I", "getLabel", "getScore", "()F", "toString", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class LabelResult {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final int f9425a;
    public final float b;
    public final String c;
    public final String d;

    /* compiled from: LabelResult.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/LabelResult$Companion;", "", "()V", "fromJsonObject", "Lcom/oplus/aiunit/vision/result/picture/LabelResult;", "jsonObj", "Lorg/json/JSONObject;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final LabelResult fromJsonObject(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            try {
                String string = jSONObject.getString("label");
                String optString = jSONObject.optString("enLabel");
                Intrinsics.checkNotNull(string);
                Intrinsics.checkNotNull(optString);
                return new LabelResult(jSONObject.getInt("id"), (float) jSONObject.getDouble("score"), string, optString);
            } catch (JSONException unused) {
                return null;
            }
        }
    }

    public LabelResult() {
        this(0, 0.0f, null, null, 15, null);
    }

    @JvmStatic
    public static final LabelResult fromJsonObject(JSONObject jSONObject) {
        return Companion.fromJsonObject(jSONObject);
    }

    public final String getEnLabel() {
        return this.d;
    }

    public final int getId() {
        return this.f9425a;
    }

    public final String getLabel() {
        return this.c;
    }

    public final float getScore() {
        return this.b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LabelResult[id:");
        sb.append(this.f9425a);
        sb.append(", score:");
        sb.append(this.b);
        sb.append(", label:");
        sb.append(this.c);
        sb.append(", enLabel:");
        return q15.a(sb, this.d, ']');
    }

    public LabelResult(int i, float f, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "label");
        Intrinsics.checkNotNullParameter(str2, "enLabel");
        this.f9425a = i;
        this.b = f;
        this.c = str;
        this.d = str2;
    }

    public /* synthetic */ LabelResult(int i, float f, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? -1 : i, (i2 & 2) != 0 ? 0.0f : f, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2);
    }
}
