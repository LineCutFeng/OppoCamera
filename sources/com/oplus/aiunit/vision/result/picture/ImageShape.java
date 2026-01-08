package com.oplus.aiunit.vision.result.picture;

import com.oplus.aiunit.vision.kj1;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MattingResult.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/ImageShape;", "", "width", "", "height", "(II)V", "getHeight", "()I", "getWidth", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toJsonObject", "Lorg/json/JSONObject;", "toString", "", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class ImageShape {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final int f9423a;
    public final int b;

    /* compiled from: MattingResult.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/ImageShape$Companion;", "", "()V", "fromJsonObject", "Lcom/oplus/aiunit/vision/result/picture/ImageShape;", "jsonObj", "Lorg/json/JSONObject;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final ImageShape fromJsonObject(JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(jSONObject, "jsonObj");
            try {
                return new ImageShape(jSONObject.getInt("width"), jSONObject.getInt("height"));
            } catch (JSONException unused) {
                return null;
            }
        }
    }

    public ImageShape() {
        this(0, 0, 3, null);
    }

    public static /* synthetic */ ImageShape copy$default(ImageShape imageShape, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = imageShape.f9423a;
        }
        if ((i3 & 2) != 0) {
            i2 = imageShape.b;
        }
        return imageShape.copy(i, i2);
    }

    @JvmStatic
    public static final ImageShape fromJsonObject(JSONObject jSONObject) {
        return Companion.fromJsonObject(jSONObject);
    }

    public final int component1() {
        return this.f9423a;
    }

    public final int component2() {
        return this.b;
    }

    public final ImageShape copy(int i, int i2) {
        return new ImageShape(i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageShape)) {
            return false;
        }
        ImageShape imageShape = (ImageShape) obj;
        if (this.f9423a == imageShape.f9423a && this.b == imageShape.b) {
            return true;
        }
        return false;
    }

    public final int getHeight() {
        return this.b;
    }

    public final int getWidth() {
        return this.f9423a;
    }

    public int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f9423a) * 31);
    }

    public final JSONObject toJsonObject() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.f9423a);
            jSONObject.put("height", this.b);
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ImageShape(width=");
        sb.append(this.f9423a);
        sb.append(", height=");
        return kj1.a(sb, this.b, ')');
    }

    public ImageShape(int i, int i2) {
        this.f9423a = i;
        this.b = i2;
    }

    public /* synthetic */ ImageShape(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? -1 : i, (i3 & 2) != 0 ? -1 : i2);
    }
}
