package com.oplus.aiunit.open.aiface.plugin;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.ydo;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class AIFaceGroupInfo {
    private String dstBitmapTag;
    private final Float dstHappyScore;
    private Bitmap dstImage;
    private AIFaceOcsBean dstOcsInfo;
    private final PointF[] dstPoints;
    private final Rect dstRect;
    private final int faceId;
    private final int fileHeight;
    private final int fileWidth;
    private final int id;
    private boolean isAutoEdit;
    private String srcBitmapTag;
    private final Float srcHappyScore;
    private Bitmap srcImage;
    private AIFaceOcsBean srcOcsInfo;
    private final PointF[] srcPoints;

    public AIFaceGroupInfo(int i, int i2, Bitmap bitmap, Rect rect, PointF[] pointFArr, Bitmap bitmap2, PointF[] pointFArr2, String str, String str2, boolean z, Float f, Float f2, AIFaceOcsBean aIFaceOcsBean, AIFaceOcsBean aIFaceOcsBean2, int i3, int i4) {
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
        this.dstOcsInfo = aIFaceOcsBean;
        this.srcOcsInfo = aIFaceOcsBean2;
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

    public final AIFaceOcsBean component13() {
        return this.dstOcsInfo;
    }

    public final AIFaceOcsBean component14() {
        return this.srcOcsInfo;
    }

    public final int component15() {
        return this.fileWidth;
    }

    public final int component16() {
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

    public final AIFaceGroupInfo copy(int i, int i2, Bitmap bitmap, Rect rect, PointF[] pointFArr, Bitmap bitmap2, PointF[] pointFArr2, String str, String str2, boolean z, Float f, Float f2, AIFaceOcsBean aIFaceOcsBean, AIFaceOcsBean aIFaceOcsBean2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(str, "dstBitmapTag");
        Intrinsics.checkNotNullParameter(str2, "srcBitmapTag");
        return new AIFaceGroupInfo(i, i2, bitmap, rect, pointFArr, bitmap2, pointFArr2, str, str2, z, f, f2, aIFaceOcsBean, aIFaceOcsBean2, i3, i4);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(AIFaceGroupInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.aiunit.open.aiface.plugin.AIFaceGroupInfo");
        AIFaceGroupInfo aIFaceGroupInfo = (AIFaceGroupInfo) obj;
        if (this.id != aIFaceGroupInfo.id || this.faceId != aIFaceGroupInfo.faceId || !Intrinsics.areEqual(this.dstImage, aIFaceGroupInfo.dstImage) || !Intrinsics.areEqual(this.dstRect, aIFaceGroupInfo.dstRect)) {
            return false;
        }
        PointF[] pointFArr = this.dstPoints;
        if (pointFArr != null) {
            PointF[] pointFArr2 = aIFaceGroupInfo.dstPoints;
            if (pointFArr2 == null || !Arrays.equals(pointFArr, pointFArr2)) {
                return false;
            }
        } else if (aIFaceGroupInfo.dstPoints != null) {
            return false;
        }
        if (!Intrinsics.areEqual(this.srcImage, aIFaceGroupInfo.srcImage)) {
            return false;
        }
        PointF[] pointFArr3 = this.srcPoints;
        if (pointFArr3 != null) {
            PointF[] pointFArr4 = aIFaceGroupInfo.srcPoints;
            if (pointFArr4 == null || !Arrays.equals(pointFArr3, pointFArr4)) {
                return false;
            }
        } else if (aIFaceGroupInfo.srcPoints != null) {
            return false;
        }
        if (Intrinsics.areEqual(this.dstBitmapTag, aIFaceGroupInfo.dstBitmapTag) && Intrinsics.areEqual(this.srcBitmapTag, aIFaceGroupInfo.srcBitmapTag) && this.isAutoEdit == aIFaceGroupInfo.isAutoEdit && Intrinsics.areEqual(this.dstOcsInfo, aIFaceGroupInfo.dstOcsInfo) && Intrinsics.areEqual(this.srcOcsInfo, aIFaceGroupInfo.srcOcsInfo)) {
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

    public final AIFaceOcsBean getDstOcsInfo() {
        return this.dstOcsInfo;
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

    public final AIFaceOcsBean getSrcOcsInfo() {
        return this.srcOcsInfo;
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
        int a2 = l65.a(this.id, this.faceId * 31, 31);
        Bitmap bitmap = this.dstImage;
        int i7 = 0;
        if (bitmap != null) {
            i = bitmap.hashCode();
        } else {
            i = 0;
        }
        int i8 = (a2 + i) * 31;
        Rect rect = this.dstRect;
        if (rect != null) {
            i2 = rect.hashCode();
        } else {
            i2 = 0;
        }
        int i9 = (i8 + i2) * 31;
        PointF[] pointFArr = this.dstPoints;
        if (pointFArr != null) {
            i3 = Arrays.hashCode(pointFArr);
        } else {
            i3 = 0;
        }
        int i10 = (i9 + i3) * 31;
        Bitmap bitmap2 = this.srcImage;
        if (bitmap2 != null) {
            i4 = bitmap2.hashCode();
        } else {
            i4 = 0;
        }
        int i11 = (i10 + i4) * 31;
        PointF[] pointFArr2 = this.srcPoints;
        if (pointFArr2 != null) {
            i5 = Arrays.hashCode(pointFArr2);
        } else {
            i5 = 0;
        }
        int a3 = rd5.a(this.isAutoEdit, nl.b(this.srcBitmapTag, nl.b(this.dstBitmapTag, (i11 + i5) * 31, 31), 31), 31);
        AIFaceOcsBean aIFaceOcsBean = this.dstOcsInfo;
        if (aIFaceOcsBean != null) {
            i6 = aIFaceOcsBean.hashCode();
        } else {
            i6 = 0;
        }
        int i12 = (a3 + i6) * 31;
        AIFaceOcsBean aIFaceOcsBean2 = this.srcOcsInfo;
        if (aIFaceOcsBean2 != null) {
            i7 = aIFaceOcsBean2.hashCode();
        }
        return i12 + i7;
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

    public final void setDstOcsInfo(AIFaceOcsBean aIFaceOcsBean) {
        this.dstOcsInfo = aIFaceOcsBean;
    }

    public final void setSrcBitmapTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.srcBitmapTag = str;
    }

    public final void setSrcImage(Bitmap bitmap) {
        this.srcImage = bitmap;
    }

    public final void setSrcOcsInfo(AIFaceOcsBean aIFaceOcsBean) {
        this.srcOcsInfo = aIFaceOcsBean;
    }

    public String toString() {
        int i = this.faceId;
        Bitmap bitmap = this.dstImage;
        Rect rect = this.dstRect;
        Bitmap bitmap2 = this.srcImage;
        String str = this.dstBitmapTag;
        String str2 = this.srcBitmapTag;
        boolean z = this.isAutoEdit;
        AIFaceOcsBean aIFaceOcsBean = this.dstOcsInfo;
        AIFaceOcsBean aIFaceOcsBean2 = this.srcOcsInfo;
        StringBuilder sb = new StringBuilder("AIFaceGroupInfo(groupId=");
        sb.append(i);
        sb.append(", dstImage=");
        sb.append(bitmap);
        sb.append(", dstRect=");
        sb.append(rect);
        sb.append(", srcImage=");
        sb.append(bitmap2);
        sb.append(", dstBitmapTag='");
        ydo.a(sb, str, "', srcBitmapTag='", str2, "', isAutoEdit=");
        sb.append(z);
        sb.append(", dstOcsInfo=");
        sb.append(aIFaceOcsBean);
        sb.append(", srcOcsInfo=");
        sb.append(aIFaceOcsBean2);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ AIFaceGroupInfo(int i, int i2, Bitmap bitmap, Rect rect, PointF[] pointFArr, Bitmap bitmap2, PointF[] pointFArr2, String str, String str2, boolean z, Float f, Float f2, AIFaceOcsBean aIFaceOcsBean, AIFaceOcsBean aIFaceOcsBean2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i5 & 4) != 0 ? null : bitmap, rect, (i5 & 16) != 0 ? null : pointFArr, (i5 & 32) != 0 ? null : bitmap2, (i5 & 64) != 0 ? null : pointFArr2, (i5 & 128) != 0 ? "" : str, (i5 & 256) != 0 ? "" : str2, (i5 & 512) != 0 ? false : z, (i5 & 1024) != 0 ? Float.valueOf(0.0f) : f, (i5 & 2048) != 0 ? Float.valueOf(0.0f) : f2, (i5 & 4096) != 0 ? null : aIFaceOcsBean, (i5 & 8192) != 0 ? null : aIFaceOcsBean2, (i5 & 16384) != 0 ? 0 : i3, (i5 & 32768) != 0 ? 0 : i4);
    }
}
