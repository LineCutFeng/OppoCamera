package com.oplus.aiunit.open.aipets.plugin;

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
public final class AIPetsGroupInfo {
    private String dstBitmapTag;
    private final Float dstHappyScore;
    private Bitmap dstImage;
    private AIPetsOcsBean dstOcsInfo;
    private final PointF[] dstPoints;
    private final Rect dstRect;
    private final int faceId;
    private final int id;
    private boolean isAutoEdit;
    private String srcBitmapTag;
    private final Float srcHappyScore;
    private Bitmap srcImage;
    private AIPetsOcsBean srcOcsInfo;
    private final PointF[] srcPoints;

    public AIPetsGroupInfo(int i, int i2, Bitmap bitmap, Rect rect, PointF[] pointFArr, Bitmap bitmap2, PointF[] pointFArr2, String str, String str2, boolean z, Float f, Float f2, AIPetsOcsBean aIPetsOcsBean, AIPetsOcsBean aIPetsOcsBean2) {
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
        this.dstOcsInfo = aIPetsOcsBean;
        this.srcOcsInfo = aIPetsOcsBean2;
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

    public final AIPetsOcsBean component13() {
        return this.dstOcsInfo;
    }

    public final AIPetsOcsBean component14() {
        return this.srcOcsInfo;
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

    public final AIPetsGroupInfo copy(int i, int i2, Bitmap bitmap, Rect rect, PointF[] pointFArr, Bitmap bitmap2, PointF[] pointFArr2, String str, String str2, boolean z, Float f, Float f2, AIPetsOcsBean aIPetsOcsBean, AIPetsOcsBean aIPetsOcsBean2) {
        Intrinsics.checkNotNullParameter(str, "dstBitmapTag");
        Intrinsics.checkNotNullParameter(str2, "srcBitmapTag");
        return new AIPetsGroupInfo(i, i2, bitmap, rect, pointFArr, bitmap2, pointFArr2, str, str2, z, f, f2, aIPetsOcsBean, aIPetsOcsBean2);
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
        if (!Intrinsics.areEqual(AIPetsGroupInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.aiunit.open.aipets.plugin.AIPetsGroupInfo");
        AIPetsGroupInfo aIPetsGroupInfo = (AIPetsGroupInfo) obj;
        if (this.id != aIPetsGroupInfo.id || this.faceId != aIPetsGroupInfo.faceId || !Intrinsics.areEqual(this.dstImage, aIPetsGroupInfo.dstImage) || !Intrinsics.areEqual(this.dstRect, aIPetsGroupInfo.dstRect)) {
            return false;
        }
        PointF[] pointFArr = this.dstPoints;
        if (pointFArr != null) {
            PointF[] pointFArr2 = aIPetsGroupInfo.dstPoints;
            if (pointFArr2 == null || !Arrays.equals(pointFArr, pointFArr2)) {
                return false;
            }
        } else if (aIPetsGroupInfo.dstPoints != null) {
            return false;
        }
        if (!Intrinsics.areEqual(this.srcImage, aIPetsGroupInfo.srcImage)) {
            return false;
        }
        PointF[] pointFArr3 = this.srcPoints;
        if (pointFArr3 != null) {
            PointF[] pointFArr4 = aIPetsGroupInfo.srcPoints;
            if (pointFArr4 == null || !Arrays.equals(pointFArr3, pointFArr4)) {
                return false;
            }
        } else if (aIPetsGroupInfo.srcPoints != null) {
            return false;
        }
        if (Intrinsics.areEqual(this.dstBitmapTag, aIPetsGroupInfo.dstBitmapTag) && Intrinsics.areEqual(this.srcBitmapTag, aIPetsGroupInfo.srcBitmapTag) && this.isAutoEdit == aIPetsGroupInfo.isAutoEdit && Intrinsics.areEqual(this.dstOcsInfo, aIPetsGroupInfo.dstOcsInfo) && Intrinsics.areEqual(this.srcOcsInfo, aIPetsGroupInfo.srcOcsInfo)) {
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

    public final AIPetsOcsBean getDstOcsInfo() {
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

    public final AIPetsOcsBean getSrcOcsInfo() {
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
        AIPetsOcsBean aIPetsOcsBean = this.dstOcsInfo;
        if (aIPetsOcsBean != null) {
            i6 = aIPetsOcsBean.hashCode();
        } else {
            i6 = 0;
        }
        int i12 = (a3 + i6) * 31;
        AIPetsOcsBean aIPetsOcsBean2 = this.srcOcsInfo;
        if (aIPetsOcsBean2 != null) {
            i7 = aIPetsOcsBean2.hashCode();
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

    public final void setDstOcsInfo(AIPetsOcsBean aIPetsOcsBean) {
        this.dstOcsInfo = aIPetsOcsBean;
    }

    public final void setSrcBitmapTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.srcBitmapTag = str;
    }

    public final void setSrcImage(Bitmap bitmap) {
        this.srcImage = bitmap;
    }

    public final void setSrcOcsInfo(AIPetsOcsBean aIPetsOcsBean) {
        this.srcOcsInfo = aIPetsOcsBean;
    }

    public String toString() {
        int i = this.faceId;
        Bitmap bitmap = this.dstImage;
        Rect rect = this.dstRect;
        Bitmap bitmap2 = this.srcImage;
        String str = this.dstBitmapTag;
        String str2 = this.srcBitmapTag;
        boolean z = this.isAutoEdit;
        AIPetsOcsBean aIPetsOcsBean = this.dstOcsInfo;
        AIPetsOcsBean aIPetsOcsBean2 = this.srcOcsInfo;
        StringBuilder sb = new StringBuilder("AIPetsGroupInfo(groupId=");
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
        sb.append(aIPetsOcsBean);
        sb.append(", srcOcsInfo=");
        sb.append(aIPetsOcsBean2);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ AIPetsGroupInfo(int i, int i2, Bitmap bitmap, Rect rect, PointF[] pointFArr, Bitmap bitmap2, PointF[] pointFArr2, String str, String str2, boolean z, Float f, Float f2, AIPetsOcsBean aIPetsOcsBean, AIPetsOcsBean aIPetsOcsBean2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, (i3 & 4) != 0 ? null : bitmap, rect, (i3 & 16) != 0 ? null : pointFArr, (i3 & 32) != 0 ? null : bitmap2, (i3 & 64) != 0 ? null : pointFArr2, (i3 & 128) != 0 ? "" : str, (i3 & 256) != 0 ? "" : str2, (i3 & 512) != 0 ? false : z, (i3 & 1024) != 0 ? Float.valueOf(0.0f) : f, (i3 & 2048) != 0 ? Float.valueOf(0.0f) : f2, (i3 & 4096) != 0 ? null : aIPetsOcsBean, (i3 & 8192) != 0 ? null : aIPetsOcsBean2);
    }
}
