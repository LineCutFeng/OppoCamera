package com.oplus.aiunit.vision.result.picture;

import com.oplus.aiunit.vision.kj1;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MattingResult.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/ContourPoint;", "", "x", "", "y", "(II)V", "getX", "()I", "getY", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toJsonObject", "Lorg/json/JSONObject;", "toString", "", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ContourPoint {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final int f9419a;
    public final int b;

    /* compiled from: MattingResult.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/ContourPoint$Companion;", "", "()V", "fromJsonObject", "Lcom/oplus/aiunit/vision/result/picture/ContourPoint;", "jsonObj", "Lorg/json/JSONObject;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final ContourPoint fromJsonObject(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "jsonObj");
            try {
                return new ContourPoint(jSONObject.getInt("x"), jSONObject.getInt("y"));
            } catch (JSONException unused) {
                return null;
            }
        }
    }

    public ContourPoint(int i, int i2) {
        this.f9419a = i;
        this.b = i2;
    }

    public static /* synthetic */ ContourPoint copy$default(ContourPoint contourPoint, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = contourPoint.f9419a;
        }
        if ((i3 & 2) != 0) {
            i2 = contourPoint.b;
        }
        return contourPoint.copy(i, i2);
    }

    @JvmStatic
    public static final ContourPoint fromJsonObject(JSONObject jSONObject) {
        return Companion.fromJsonObject(jSONObject);
    }

    public final int component1() {
        return this.f9419a;
    }

    public final int component2() {
        return this.b;
    }

    public final ContourPoint copy(int i, int i2) {
        return new ContourPoint(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContourPoint)) {
            return false;
        }
        ContourPoint contourPoint = (ContourPoint) obj;
        if (this.f9419a == contourPoint.f9419a && this.b == contourPoint.b) {
            return true;
        }
        return false;
    }

    public final int getX() {
        return this.f9419a;
    }

    public final int getY() {
        return this.b;
    }

    public int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f9419a) * 31);
    }

    public final JSONObject toJsonObject() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("x", this.f9419a);
            jSONObject.put("y", this.b);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ContourPoint(x=");
        sb.append(this.f9419a);
        sb.append(", y=");
        return kj1.a(sb, this.b, ')');
    }
}
