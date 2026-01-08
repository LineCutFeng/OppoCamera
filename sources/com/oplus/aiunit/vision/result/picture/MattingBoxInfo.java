package com.oplus.aiunit.vision.result.picture;

import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.ym4;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MattingResult.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001J\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001d"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/MattingBoxInfo;", "", "x", "", "y", "w", "", "h", "(FFII)V", "getH", "()I", "getW", "getX", "()F", "getY", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toJsonObject", "Lorg/json/JSONObject;", "toString", "", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class MattingBoxInfo {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final float f9426a;
    public final float b;
    public final int c;
    public final int d;

    /* compiled from: MattingResult.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/MattingBoxInfo$Companion;", "", "()V", "fromJsonObject", "Lcom/oplus/aiunit/vision/result/picture/MattingBoxInfo;", "jsonObj", "Lorg/json/JSONObject;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final MattingBoxInfo fromJsonObject(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            try {
                return new MattingBoxInfo((float) jSONObject.getDouble("x"), (float) jSONObject.getDouble("y"), jSONObject.getInt("w"), jSONObject.getInt("h"));
            } catch (JSONException unused) {
                return null;
            }
        }
    }

    public MattingBoxInfo() {
        this(0.0f, 0.0f, 0, 0, 15, null);
    }

    public static /* synthetic */ MattingBoxInfo copy$default(MattingBoxInfo mattingBoxInfo, float f, float f2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f = mattingBoxInfo.f9426a;
        }
        if ((i3 & 2) != 0) {
            f2 = mattingBoxInfo.b;
        }
        if ((i3 & 4) != 0) {
            i = mattingBoxInfo.c;
        }
        if ((i3 & 8) != 0) {
            i2 = mattingBoxInfo.d;
        }
        return mattingBoxInfo.copy(f, f2, i, i2);
    }

    @JvmStatic
    public static final MattingBoxInfo fromJsonObject(JSONObject jSONObject) {
        return Companion.fromJsonObject(jSONObject);
    }

    public final float component1() {
        return this.f9426a;
    }

    public final float component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final int component4() {
        return this.d;
    }

    public final MattingBoxInfo copy(float f, float f2, int i, int i2) {
        return new MattingBoxInfo(f, f2, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MattingBoxInfo)) {
            return false;
        }
        MattingBoxInfo mattingBoxInfo = (MattingBoxInfo) obj;
        if (Float.compare(this.f9426a, mattingBoxInfo.f9426a) == 0 && Float.compare(this.b, mattingBoxInfo.b) == 0 && this.c == mattingBoxInfo.c && this.d == mattingBoxInfo.d) {
            return true;
        }
        return false;
    }

    public final int getH() {
        return this.d;
    }

    public final int getW() {
        return this.c;
    }

    public final float getX() {
        return this.f9426a;
    }

    public final float getY() {
        return this.b;
    }

    public int hashCode() {
        return Integer.hashCode(this.d) + l65.a(this.c, ym4.a(this.b, Float.hashCode(this.f9426a) * 31, 31), 31);
    }

    public final JSONObject toJsonObject() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("x", Float.valueOf(this.f9426a));
            jSONObject.put("y", Float.valueOf(this.b));
            jSONObject.put("w", this.c);
            jSONObject.put("h", this.d);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MattingBoxInfo(x=");
        sb.append(this.f9426a);
        sb.append(", y=");
        sb.append(this.b);
        sb.append(", w=");
        sb.append(this.c);
        sb.append(", h=");
        return kj1.a(sb, this.d, ')');
    }

    public MattingBoxInfo(float f, float f2, int i, int i2) {
        this.f9426a = f;
        this.b = f2;
        this.c = i;
        this.d = i2;
    }

    public /* synthetic */ MattingBoxInfo(float f, float f2, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0.0f : f, (i3 & 2) != 0 ? 0.0f : f2, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }
}
