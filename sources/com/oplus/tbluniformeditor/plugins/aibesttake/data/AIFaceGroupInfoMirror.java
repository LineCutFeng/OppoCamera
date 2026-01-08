package com.oplus.tbluniformeditor.plugins.aibesttake.data;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIFaceGroupInfoMirror.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b7\b\b\u0018\u00002\u00020\u0001B©\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0006\u0012\u0012\b\u0002\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003¢\u0006\u0002\u0010\u0018J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0012HÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010\u001eJ\u0010\u0010:\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010\u001eJ\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0018\u0010@\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010%J\u000b\u0010A\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0018\u0010B\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010%J\t\u0010C\u001a\u00020\u000fHÆ\u0003J\t\u0010D\u001a\u00020\u000fHÆ\u0003J¸\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\u0012\b\u0002\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010FJ\u0013\u0010G\u001a\u00020\u00122\b\u0010H\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010I\u001a\u00020\u0003HÖ\u0001J\t\u0010J\u001a\u00020\u000fHÖ\u0001R\u001e\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00148\u0006X\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n8\u0006X\u0004¢\u0006\n\n\u0002\u0010&\u001a\u0004\b$\u0010%R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0016\u0010\u0017\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0016\u0010\u0016\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010*R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010*R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010.\"\u0004\b/\u00100R\u001e\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u0010\u001cR\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0004¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b3\u0010\u001eR \u0010\f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010!\"\u0004\b5\u0010#R\"\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\n8\u0006X\u0004¢\u0006\n\n\u0002\u0010&\u001a\u0004\b6\u0010%¨\u0006K"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/aibesttake/data/AIFaceGroupInfoMirror;", "", "faceId", "", "id", "dstImage", "Landroid/graphics/Bitmap;", "dstRect", "Landroid/graphics/Rect;", "dstPoints", "", "Landroid/graphics/PointF;", "srcImage", "srcPoints", "dstBitmapTag", "", "srcBitmapTag", "isAutoEdit", "", "dstHappyScore", "", "srcHappyScore", "fileWidth", "fileHeight", "(IILandroid/graphics/Bitmap;Landroid/graphics/Rect;[Landroid/graphics/PointF;Landroid/graphics/Bitmap;[Landroid/graphics/PointF;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Float;Ljava/lang/Float;II)V", "getDstBitmapTag", "()Ljava/lang/String;", "setDstBitmapTag", "(Ljava/lang/String;)V", "getDstHappyScore", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getDstImage", "()Landroid/graphics/Bitmap;", "setDstImage", "(Landroid/graphics/Bitmap;)V", "getDstPoints", "()[Landroid/graphics/PointF;", "[Landroid/graphics/PointF;", "getDstRect", "()Landroid/graphics/Rect;", "getFaceId", "()I", "getFileHeight", "getFileWidth", "getId", "()Z", "setAutoEdit", "(Z)V", "getSrcBitmapTag", "setSrcBitmapTag", "getSrcHappyScore", "getSrcImage", "setSrcImage", "getSrcPoints", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IILandroid/graphics/Bitmap;Landroid/graphics/Rect;[Landroid/graphics/PointF;Landroid/graphics/Bitmap;[Landroid/graphics/PointF;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Float;Ljava/lang/Float;II)Lcom/oplus/tbluniformeditor/plugins/aibesttake/data/AIFaceGroupInfoMirror;", "equals", "other", "hashCode", "toString", "libaibesttakeplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes12.dex */
public final class AIFaceGroupInfoMirror {
    @SerializedName("dstBitmapTag")
    private String dstBitmapTag;
    @SerializedName("dstHappyScore")
    private final Float dstHappyScore;
    @SerializedName("dstImage")
    private Bitmap dstImage;
    @SerializedName("dstPoints")
    private final PointF[] dstPoints;
    @SerializedName("dstRect")
    private final Rect dstRect;
    @SerializedName("faceId")
    private final int faceId;
    @SerializedName("fileHeight")
    private final int fileHeight;
    @SerializedName("fileWidth")
    private final int fileWidth;
    @SerializedName("id")
    private final int id;
    @SerializedName("isAutoEdit")
    private boolean isAutoEdit;
    @SerializedName("srcBitmapTag")
    private String srcBitmapTag;
    @SerializedName("srcHappyScore")
    private final Float srcHappyScore;
    @SerializedName("srcImage")
    private Bitmap srcImage;
    @SerializedName("srcPoints")
    private final PointF[] srcPoints;

    public AIFaceGroupInfoMirror(int i, int i2, Bitmap bitmap, Rect rect, PointF[] pointFArr, Bitmap bitmap2, PointF[] pointFArr2, String str, String str2, boolean z, Float f, Float f2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(str, "dstBitmapTag");
        Intrinsics.checkNotNullParameter(str2, "srcBitmapTag");
        this.faceId = i;
        this.id = i2;
        this.dstImage = bitmap;
        this.dstRect = rect;
        this.dstPoints = pointFArr;
        this.srcImage = bitmap2;
        this.srcPoints = pointFArr2;
        this.dstBitmapTag = str;
        this.srcBitmapTag = str2;
        this.isAutoEdit = z;
        this.dstHappyScore = f;
        this.srcHappyScore = f2;
        this.fileWidth = i3;
        this.fileHeight = i4;
    }

    public final int component1() {
        return this.faceId;
    }

    public final boolean component10() {
        return this.isAutoEdit;
    }

    public final Float component11() {
        return this.dstHappyScore;
    }

    public final Float component12() {
        return this.srcHappyScore;
    }

    public final int component13() {
        return this.fileWidth;
    }

    public final int component14() {
        return this.fileHeight;
    }

    public final int component2() {
        return this.id;
    }

    public final Bitmap component3() {
        return this.dstImage;
    }

    public final Rect component4() {
        return this.dstRect;
    }

    public final PointF[] component5() {
        return this.dstPoints;
    }

    public final Bitmap component6() {
        return this.srcImage;
    }

    public final PointF[] component7() {
        return this.srcPoints;
    }

    public final String component8() {
        return this.dstBitmapTag;
    }

    public final String component9() {
        return this.srcBitmapTag;
    }

    public final AIFaceGroupInfoMirror copy(int i, int i2, Bitmap bitmap, Rect rect, PointF[] pointFArr, Bitmap bitmap2, PointF[] pointFArr2, String str, String str2, boolean z, Float f, Float f2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(str, "dstBitmapTag");
        Intrinsics.checkNotNullParameter(str2, "srcBitmapTag");
        return new AIFaceGroupInfoMirror(i, i2, bitmap, rect, pointFArr, bitmap2, pointFArr2, str, str2, z, f, f2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIFaceGroupInfoMirror)) {
            return false;
        }
        AIFaceGroupInfoMirror aIFaceGroupInfoMirror = (AIFaceGroupInfoMirror) obj;
        if (this.faceId == aIFaceGroupInfoMirror.faceId && this.id == aIFaceGroupInfoMirror.id && Intrinsics.areEqual(this.dstImage, aIFaceGroupInfoMirror.dstImage) && Intrinsics.areEqual(this.dstRect, aIFaceGroupInfoMirror.dstRect) && Intrinsics.areEqual(this.dstPoints, aIFaceGroupInfoMirror.dstPoints) && Intrinsics.areEqual(this.srcImage, aIFaceGroupInfoMirror.srcImage) && Intrinsics.areEqual(this.srcPoints, aIFaceGroupInfoMirror.srcPoints) && Intrinsics.areEqual(this.dstBitmapTag, aIFaceGroupInfoMirror.dstBitmapTag) && Intrinsics.areEqual(this.srcBitmapTag, aIFaceGroupInfoMirror.srcBitmapTag) && this.isAutoEdit == aIFaceGroupInfoMirror.isAutoEdit && Intrinsics.areEqual((Object) this.dstHappyScore, (Object) aIFaceGroupInfoMirror.dstHappyScore) && Intrinsics.areEqual((Object) this.srcHappyScore, (Object) aIFaceGroupInfoMirror.srcHappyScore) && this.fileWidth == aIFaceGroupInfoMirror.fileWidth && this.fileHeight == aIFaceGroupInfoMirror.fileHeight) {
            return true;
        }
        return false;
    }

    public final String getDstBitmapTag() {
        return this.dstBitmapTag;
    }

    public final Float getDstHappyScore() {
        return this.dstHappyScore;
    }

    public final Bitmap getDstImage() {
        return this.dstImage;
    }

    public final PointF[] getDstPoints() {
        return this.dstPoints;
    }

    public final Rect getDstRect() {
        return this.dstRect;
    }

    public final int getFaceId() {
        return this.faceId;
    }

    public final int getFileHeight() {
        return this.fileHeight;
    }

    public final int getFileWidth() {
        return this.fileWidth;
    }

    public final int getId() {
        return this.id;
    }

    public final String getSrcBitmapTag() {
        return this.srcBitmapTag;
    }

    public final Float getSrcHappyScore() {
        return this.srcHappyScore;
    }

    public final Bitmap getSrcImage() {
        return this.srcImage;
    }

    public final PointF[] getSrcPoints() {
        return this.srcPoints;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int a2 = l65.a(this.id, Integer.hashCode(this.faceId) * 31, 31);
        Bitmap bitmap = this.dstImage;
        int i7 = 0;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int i8 = (a2 + i) * 31;
        Rect rect = this.dstRect;
        if (rect == null) {
            i2 = 0;
        } else {
            i2 = rect.hashCode();
        }
        int i9 = (i8 + i2) * 31;
        PointF[] pointFArr = this.dstPoints;
        if (pointFArr == null) {
            i3 = 0;
        } else {
            i3 = Arrays.hashCode(pointFArr);
        }
        int i10 = (i9 + i3) * 31;
        Bitmap bitmap2 = this.srcImage;
        if (bitmap2 == null) {
            i4 = 0;
        } else {
            i4 = bitmap2.hashCode();
        }
        int i11 = (i10 + i4) * 31;
        PointF[] pointFArr2 = this.srcPoints;
        if (pointFArr2 == null) {
            i5 = 0;
        } else {
            i5 = Arrays.hashCode(pointFArr2);
        }
        int b = nl.b(this.srcBitmapTag, nl.b(this.dstBitmapTag, (i11 + i5) * 31, 31), 31);
        boolean z = this.isAutoEdit;
        if (z) {
            z = true;
        }
        int i12 = z ? 1 : 0;
        int i13 = z ? 1 : 0;
        int i14 = z ? 1 : 0;
        int i15 = (b + i12) * 31;
        Float f = this.dstHappyScore;
        if (f == null) {
            i6 = 0;
        } else {
            i6 = f.hashCode();
        }
        int i16 = (i15 + i6) * 31;
        Float f2 = this.srcHappyScore;
        if (f2 != null) {
            i7 = f2.hashCode();
        }
        return Integer.hashCode(this.fileHeight) + l65.a(this.fileWidth, (i16 + i7) * 31, 31);
    }

    public final boolean isAutoEdit() {
        return this.isAutoEdit;
    }

    public final void setAutoEdit(boolean z) {
        this.isAutoEdit = z;
    }

    public final void setDstBitmapTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dstBitmapTag = str;
    }

    public final void setDstImage(Bitmap bitmap) {
        this.dstImage = bitmap;
    }

    public final void setSrcBitmapTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.srcBitmapTag = str;
    }

    public final void setSrcImage(Bitmap bitmap) {
        this.srcImage = bitmap;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AIFaceGroupInfoMirror(faceId=");
        sb.append(this.faceId);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", dstImage=");
        sb.append(this.dstImage);
        sb.append(", dstRect=");
        sb.append(this.dstRect);
        sb.append(", dstPoints=");
        sb.append(Arrays.toString(this.dstPoints));
        sb.append(", srcImage=");
        sb.append(this.srcImage);
        sb.append(", srcPoints=");
        sb.append(Arrays.toString(this.srcPoints));
        sb.append(", dstBitmapTag=");
        sb.append(this.dstBitmapTag);
        sb.append(", srcBitmapTag=");
        sb.append(this.srcBitmapTag);
        sb.append(", isAutoEdit=");
        sb.append(this.isAutoEdit);
        sb.append(", dstHappyScore=");
        sb.append(this.dstHappyScore);
        sb.append(", srcHappyScore=");
        sb.append(this.srcHappyScore);
        sb.append(", fileWidth=");
        sb.append(this.fileWidth);
        sb.append(", fileHeight=");
        return kj1.a(sb, this.fileHeight, ')');
    }

    public /* synthetic */ AIFaceGroupInfoMirror(int i, int i2, Bitmap bitmap, Rect rect, PointF[] pointFArr, Bitmap bitmap2, PointF[] pointFArr2, String str, String str2, boolean z, Float f, Float f2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i5 & 4) != 0 ? null : bitmap, rect, (i5 & 16) != 0 ? null : pointFArr, (i5 & 32) != 0 ? null : bitmap2, (i5 & 64) != 0 ? null : pointFArr2, (i5 & 128) != 0 ? "" : str, (i5 & 256) != 0 ? "" : str2, (i5 & 512) != 0 ? false : z, (i5 & 1024) != 0 ? Float.valueOf(0.0f) : f, (i5 & 2048) != 0 ? Float.valueOf(0.0f) : f2, (i5 & 4096) != 0 ? 0 : i3, (i5 & 8192) != 0 ? 0 : i4);
    }
}
