package com.oplus.aiunit.vision.result.picture;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MattingResult.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B3\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J7\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/oplus/aiunit/vision/result/picture/MattingResult;", "", "bitmap", "Landroid/graphics/Bitmap;", "boxInfo", "Lcom/oplus/aiunit/vision/result/picture/MattingBoxInfo;", "contourPointList", "Lcom/oplus/aiunit/vision/result/picture/ContourPointList;", "firstShape", "Lcom/oplus/aiunit/vision/result/picture/ImageShape;", "(Landroid/graphics/Bitmap;Lcom/oplus/aiunit/vision/result/picture/MattingBoxInfo;Lcom/oplus/aiunit/vision/result/picture/ContourPointList;Lcom/oplus/aiunit/vision/result/picture/ImageShape;)V", "getBitmap", "()Landroid/graphics/Bitmap;", "getBoxInfo", "()Lcom/oplus/aiunit/vision/result/picture/MattingBoxInfo;", "getContourPointList", "()Lcom/oplus/aiunit/vision/result/picture/ContourPointList;", "getFirstShape", "()Lcom/oplus/aiunit/vision/result/picture/ImageShape;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "aiunit.sdk.vision_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class MattingResult {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f9428a;
    public final MattingBoxInfo b;
    public final ContourPointList c;
    public final ImageShape d;

    public MattingResult() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ MattingResult copy$default(MattingResult mattingResult, Bitmap bitmap, MattingBoxInfo mattingBoxInfo, ContourPointList contourPointList, ImageShape imageShape, int i, Object obj) {
        if ((i & 1) != 0) {
            bitmap = mattingResult.f9428a;
        }
        if ((i & 2) != 0) {
            mattingBoxInfo = mattingResult.b;
        }
        if ((i & 4) != 0) {
            contourPointList = mattingResult.c;
        }
        if ((i & 8) != 0) {
            imageShape = mattingResult.d;
        }
        return mattingResult.copy(bitmap, mattingBoxInfo, contourPointList, imageShape);
    }

    public final Bitmap component1() {
        return this.f9428a;
    }

    public final MattingBoxInfo component2() {
        return this.b;
    }

    public final ContourPointList component3() {
        return this.c;
    }

    public final ImageShape component4() {
        return this.d;
    }

    public final MattingResult copy(Bitmap bitmap, MattingBoxInfo mattingBoxInfo, ContourPointList contourPointList, ImageShape imageShape) {
        Intrinsics.checkNotNullParameter(mattingBoxInfo, "boxInfo");
        return new MattingResult(bitmap, mattingBoxInfo, contourPointList, imageShape);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MattingResult)) {
            return false;
        }
        MattingResult mattingResult = (MattingResult) obj;
        if (Intrinsics.areEqual(this.f9428a, mattingResult.f9428a) && Intrinsics.areEqual(this.b, mattingResult.b) && Intrinsics.areEqual(this.c, mattingResult.c) && Intrinsics.areEqual(this.d, mattingResult.d)) {
            return true;
        }
        return false;
    }

    public final Bitmap getBitmap() {
        return this.f9428a;
    }

    public final MattingBoxInfo getBoxInfo() {
        return this.b;
    }

    public final ContourPointList getContourPointList() {
        return this.c;
    }

    public final ImageShape getFirstShape() {
        return this.d;
    }

    public int hashCode() {
        int i;
        int i2;
        Bitmap bitmap = this.f9428a;
        int i3 = 0;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int hashCode = (this.b.hashCode() + (i * 31)) * 31;
        ContourPointList contourPointList = this.c;
        if (contourPointList == null) {
            i2 = 0;
        } else {
            i2 = contourPointList.hashCode();
        }
        int i4 = (hashCode + i2) * 31;
        ImageShape imageShape = this.d;
        if (imageShape != null) {
            i3 = imageShape.hashCode();
        }
        return i4 + i3;
    }

    public String toString() {
        return "MattingResult(bitmap=" + this.f9428a + ", boxInfo=" + this.b + ", contourPointList=" + this.c + ", firstShape=" + this.d + ')';
    }

    public MattingResult(Bitmap bitmap, MattingBoxInfo mattingBoxInfo, ContourPointList contourPointList, ImageShape imageShape) {
        Intrinsics.checkNotNullParameter(mattingBoxInfo, "boxInfo");
        this.f9428a = bitmap;
        this.b = mattingBoxInfo;
        this.c = contourPointList;
        this.d = imageShape;
    }

    public /* synthetic */ MattingResult(Bitmap bitmap, MattingBoxInfo mattingBoxInfo, ContourPointList contourPointList, ImageShape imageShape, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bitmap, (i & 2) != 0 ? new MattingBoxInfo(0.0f, 0.0f, 0, 0, 15, null) : mattingBoxInfo, (i & 4) != 0 ? new ContourPointList(null, 1, null) : contourPointList, (i & 8) != 0 ? null : imageShape);
    }
}
