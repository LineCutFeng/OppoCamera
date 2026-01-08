package com.oplus.aiunit.vision.result.picture;

import android.graphics.RectF;
import com.oplus.aiunit.vision.kj1;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PredictResult.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB'\b\u0000\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\r\u001a\u00020\u000eH\u0016R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/PredictResult;", "", "mResultRectF", "Landroid/graphics/RectF;", "mImageWidth", "", "mImageHeight", "(Landroid/graphics/RectF;II)V", "getMImageHeight", "()I", "getMImageWidth", "getMResultRectF", "()Landroid/graphics/RectF;", "toString", "", "Companion", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class PredictResult {
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public final RectF f9431a;
    public final int b;
    public final int c;

    /* compiled from: PredictResult.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/PredictResult$Companion;", "", "()V", "fromJsonObject", "Lcom/oplus/aiunit/vision/result/picture/PredictResult;", "jsonObj", "Lorg/json/JSONObject;", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes7.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final PredictResult fromJsonObject(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            try {
                return new PredictResult(new RectF((float) jSONObject.optDouble("left"), (float) jSONObject.optDouble(GalleryOpenProvider.ALBUM_TAG_TOP), (float) jSONObject.optDouble("right"), (float) jSONObject.optDouble(GalleryOpenProvider.ALBUM_TAG_BOTTOM)), jSONObject.optInt("width"), jSONObject.optInt("height"));
            } catch (JSONException unused) {
                return null;
            }
        }
    }

    public PredictResult() {
        this(null, 0, 0, 7, null);
    }

    @JvmStatic
    public static final PredictResult fromJsonObject(JSONObject jSONObject) {
        return Companion.fromJsonObject(jSONObject);
    }

    public final int getMImageHeight() {
        return this.c;
    }

    public final int getMImageWidth() {
        return this.b;
    }

    public final RectF getMResultRectF() {
        return this.f9431a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PredictResult[rect:");
        sb.append(this.f9431a);
        sb.append(", width:");
        sb.append(this.b);
        sb.append(", height:");
        return kj1.a(sb, this.c, ']');
    }

    public PredictResult(RectF rectF, int i, int i2) {
        this.f9431a = rectF;
        this.b = i;
        this.c = i2;
    }

    public /* synthetic */ PredictResult(RectF rectF, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : rectF, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
    }
}
