package com.oplus.aiunit.vision.result.scan;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.android.providers.downloads.Downloads;
import com.oplus.tbluniformeditor.plugins.aihd.engine.UploadParams;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: QBarScanResult.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b,\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0017\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0002\u0010\tB\u001f\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fB)\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\u000fB'\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\u0012B!\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0002\u0010\u0013B;\b\u0016\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\u0016J\u000e\u0010K\u001a\u00020L2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010M\u001a\u00020L2\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010N\u001a\u00020\u0007H\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR&\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001dX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010$\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010)\u001a\u00020\u001eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010.\u001a\u00020\u001fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u00102\u001a\u00020\u001eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010+\"\u0004\b4\u0010-R\u001a\u00105\u001a\u00020\u000bX.¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001a\u0010:\u001a\u00020\u0004X.¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010\u0005R\u001a\u0010>\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001a\u0010C\u001a\u00020\u0007X.¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001a\u0010H\u001a\u00020\u001eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010+\"\u0004\bJ\u0010-¨\u0006O"}, d2 = {"Lcom/oplus/aiunit/vision/result/scan/QBarScanResult;", "", "()V", "error", "Lcom/oplus/aiunit/vision/result/scan/BarcodeFormat;", "(Lcom/oplus/aiunit/vision/result/scan/BarcodeFormat;)V", "text", "", "barcodeFormat", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/result/scan/BarcodeFormat;)V", "rect", "Landroid/graphics/Rect;", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/result/scan/BarcodeFormat;Landroid/graphics/Rect;)V", "bitmap", "Landroid/graphics/Bitmap;", "(Landroid/graphics/Bitmap;Ljava/lang/String;Lcom/oplus/aiunit/vision/result/scan/BarcodeFormat;Landroid/graphics/Rect;)V", "score", "", "(Ljava/lang/String;Lcom/oplus/aiunit/vision/result/scan/BarcodeFormat;FLandroid/graphics/Rect;)V", "(Landroid/graphics/Bitmap;Ljava/lang/String;Lcom/oplus/aiunit/vision/result/scan/BarcodeFormat;)V", Downloads.Impl.COLUMN_APP_DATA, "Lcom/oplus/aiunit/vision/result/scan/ByteArrayEntity;", "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/result/scan/ByteArrayEntity;Ljava/lang/String;Lcom/oplus/aiunit/vision/result/scan/BarcodeFormat;FLandroid/graphics/Rect;)V", "byteArrayEntity", "getByteArrayEntity", "()Lcom/oplus/aiunit/vision/result/scan/ByteArrayEntity;", "setByteArrayEntity", "(Lcom/oplus/aiunit/vision/result/scan/ByteArrayEntity;)V", "currentState", "Lkotlin/Pair;", "", "", "getCurrentState", "()Lkotlin/Pair;", "setCurrentState", "(Lkotlin/Pair;)V", "decodeImg", "getDecodeImg", "()Landroid/graphics/Bitmap;", "setDecodeImg", "(Landroid/graphics/Bitmap;)V", "height", "getHeight", "()I", "setHeight", "(I)V", UploadParams.Request.IS_FROM_CAMERA, "()Z", "setFromCamera", "(Z)V", "mMaxZoomValue", "getMMaxZoomValue", "setMMaxZoomValue", "mRect", "getMRect", "()Landroid/graphics/Rect;", "setMRect", "(Landroid/graphics/Rect;)V", "mScanType", "getMScanType", "()Lcom/oplus/aiunit/vision/result/scan/BarcodeFormat;", "setMScanType", "mScore", "getMScore", "()F", "setMScore", "(F)V", "mShowResult", "getMShowResult", "()Ljava/lang/String;", "setMShowResult", "(Ljava/lang/String;)V", "width", "getWidth", "setWidth", "setRect", "", "setScore", "toString", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public class QBarScanResult {

    /* renamed from: a  reason: collision with root package name */
    public float f9434a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public Pair<Integer, Boolean> f = new Pair<>(0, Boolean.FALSE);
    public Bitmap g;
    public ByteArrayEntity h;
    public Rect mRect;
    public BarcodeFormat mScanType;
    public String mShowResult;

    public QBarScanResult() {
    }

    public final ByteArrayEntity getByteArrayEntity() {
        return this.h;
    }

    public final Pair<Integer, Boolean> getCurrentState() {
        return this.f;
    }

    public final Bitmap getDecodeImg() {
        return this.g;
    }

    public final int getHeight() {
        return this.d;
    }

    public final int getMMaxZoomValue() {
        return this.b;
    }

    public final Rect getMRect() {
        Rect rect = this.mRect;
        if (rect != null) {
            return rect;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRect");
        return null;
    }

    public final BarcodeFormat getMScanType() {
        BarcodeFormat barcodeFormat = this.mScanType;
        if (barcodeFormat != null) {
            return barcodeFormat;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mScanType");
        return null;
    }

    public final float getMScore() {
        return this.f9434a;
    }

    public final String getMShowResult() {
        String str = this.mShowResult;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mShowResult");
        return null;
    }

    public final int getWidth() {
        return this.c;
    }

    public final boolean isFromCamera() {
        return this.e;
    }

    public final void setByteArrayEntity(ByteArrayEntity byteArrayEntity) {
        this.h = byteArrayEntity;
    }

    public final void setCurrentState(Pair<Integer, Boolean> pair) {
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        this.f = pair;
    }

    public final void setDecodeImg(Bitmap bitmap) {
        this.g = bitmap;
    }

    public final void setFromCamera(boolean z) {
        this.e = z;
    }

    public final void setHeight(int i) {
        this.d = i;
    }

    public final void setMMaxZoomValue(int i) {
        this.b = i;
    }

    public final void setMRect(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "<set-?>");
        this.mRect = rect;
    }

    public final void setMScanType(BarcodeFormat barcodeFormat) {
        Intrinsics.checkNotNullParameter(barcodeFormat, "<set-?>");
        this.mScanType = barcodeFormat;
    }

    public final void setMScore(float f) {
        this.f9434a = f;
    }

    public final void setMShowResult(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mShowResult = str;
    }

    public final void setRect(Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        setMRect(rect);
    }

    public final void setScore(float f) {
        this.f9434a = f;
    }

    public final void setWidth(int i) {
        this.c = i;
    }

    public String toString() {
        Integer num;
        StringBuilder sb = new StringBuilder("QBarScanResult(text:");
        sb.append(getMShowResult());
        sb.append(", scanType:");
        sb.append(getMScanType());
        sb.append(", rect:");
        sb.append(getMRect().toShortString());
        sb.append(", byte: ");
        sb.append(this.h);
        sb.append(", bitmap: [");
        Bitmap bitmap = this.g;
        Integer num2 = null;
        if (bitmap != null) {
            num = Integer.valueOf(bitmap.getWidth());
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(", ");
        Bitmap bitmap2 = this.g;
        if (bitmap2 != null) {
            num2 = Integer.valueOf(bitmap2.getHeight());
        }
        sb.append(num2);
        sb.append("])");
        return sb.toString();
    }

    public QBarScanResult(BarcodeFormat barcodeFormat) {
        Intrinsics.checkNotNullParameter(barcodeFormat, "error");
        setMShowResult("");
        setMScanType(barcodeFormat);
        setMRect(new Rect(0, 0, 0, 0));
    }

    public QBarScanResult(String str, BarcodeFormat barcodeFormat) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(barcodeFormat, "barcodeFormat");
        setMShowResult(StringsKt.trim((CharSequence) str).toString());
        setMScanType(barcodeFormat);
    }

    public QBarScanResult(String str, BarcodeFormat barcodeFormat, Rect rect) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(barcodeFormat, "barcodeFormat");
        Intrinsics.checkNotNullParameter(rect, "rect");
        setMShowResult(StringsKt.trim((CharSequence) str).toString());
        setMScanType(barcodeFormat);
        setMRect(rect);
    }

    public QBarScanResult(Bitmap bitmap, String str, BarcodeFormat barcodeFormat, Rect rect) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(barcodeFormat, "barcodeFormat");
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.g = bitmap;
        setMShowResult(StringsKt.trim((CharSequence) str).toString());
        setMScanType(barcodeFormat);
        setMRect(rect);
    }

    public QBarScanResult(String str, BarcodeFormat barcodeFormat, float f, Rect rect) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(barcodeFormat, "barcodeFormat");
        Intrinsics.checkNotNullParameter(rect, "rect");
        setMShowResult(StringsKt.trim((CharSequence) str).toString());
        setMScanType(barcodeFormat);
        this.f9434a = f;
        setMRect(rect);
    }

    public QBarScanResult(Bitmap bitmap, String str, BarcodeFormat barcodeFormat) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(barcodeFormat, "barcodeFormat");
        this.g = bitmap;
        setMShowResult(StringsKt.trim((CharSequence) str).toString());
        setMScanType(barcodeFormat);
    }

    public QBarScanResult(Bitmap bitmap, ByteArrayEntity byteArrayEntity, String str, BarcodeFormat barcodeFormat, float f, Rect rect) {
        Intrinsics.checkNotNullParameter(str, "text");
        Intrinsics.checkNotNullParameter(barcodeFormat, "barcodeFormat");
        Intrinsics.checkNotNullParameter(rect, "rect");
        this.g = bitmap;
        this.h = byteArrayEntity;
        setMShowResult(StringsKt.trim((CharSequence) str).toString());
        setMScanType(barcodeFormat);
        this.f9434a = f;
        setMRect(rect);
    }
}
