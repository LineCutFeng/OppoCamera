package com.oplus.aiuint.open.bestface.plugin;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Rect;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.ydo;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GroupPhotoFace.kt */
/* loaded from: classes6.dex */
public final class GroupPhotoFace {
    private String dstBitmapTag;
    private Bitmap dstImage;
    private final PointF[] dstPoints;
    private final Rect dstRect;
    private final int groupId;
    private String srcBitmapTag;
    private Bitmap srcImage;
    private final PointF[] srcPoints;
    private Integer srcTag;

    public GroupPhotoFace(int i, Bitmap bitmap, Rect rect, PointF[] pointFArr, Bitmap bitmap2, PointF[] pointFArr2, String str, String str2, Integer num) {
        Intrinsics.checkNotNullParameter(str, "dstBitmapTag");
        Intrinsics.checkNotNullParameter(str2, "srcBitmapTag");
        this.groupId = i;
        this.dstImage = bitmap;
        this.dstRect = rect;
        this.dstPoints = pointFArr;
        this.srcImage = bitmap2;
        this.srcPoints = pointFArr2;
        this.dstBitmapTag = str;
        this.srcBitmapTag = str2;
        this.srcTag = num;
    }

    public final int component1() {
        return this.groupId;
    }

    public final Bitmap component2() {
        return this.dstImage;
    }

    public final Rect component3() {
        return this.dstRect;
    }

    public final PointF[] component4() {
        return this.dstPoints;
    }

    public final Bitmap component5() {
        return this.srcImage;
    }

    public final PointF[] component6() {
        return this.srcPoints;
    }

    public final String component7() {
        return this.dstBitmapTag;
    }

    public final String component8() {
        return this.srcBitmapTag;
    }

    public final Integer component9() {
        return this.srcTag;
    }

    public final GroupPhotoFace copy(int i, Bitmap bitmap, Rect rect, PointF[] pointFArr, Bitmap bitmap2, PointF[] pointFArr2, String str, String str2, Integer num) {
        Intrinsics.checkNotNullParameter(str, "dstBitmapTag");
        Intrinsics.checkNotNullParameter(str2, "srcBitmapTag");
        return new GroupPhotoFace(i, bitmap, rect, pointFArr, bitmap2, pointFArr2, str, str2, num);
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
        if (!Intrinsics.areEqual(GroupPhotoFace.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.aiuint.open.bestface.plugin.GroupPhotoFace");
        GroupPhotoFace groupPhotoFace = (GroupPhotoFace) obj;
        if (this.groupId != groupPhotoFace.groupId || !Intrinsics.areEqual(this.dstImage, groupPhotoFace.dstImage) || !Intrinsics.areEqual(this.dstRect, groupPhotoFace.dstRect)) {
            return false;
        }
        PointF[] pointFArr = this.dstPoints;
        if (pointFArr != null) {
            PointF[] pointFArr2 = groupPhotoFace.dstPoints;
            if (pointFArr2 == null || !Arrays.equals(pointFArr, pointFArr2)) {
                return false;
            }
        } else if (groupPhotoFace.dstPoints != null) {
            return false;
        }
        if (!Intrinsics.areEqual(this.srcImage, groupPhotoFace.srcImage)) {
            return false;
        }
        PointF[] pointFArr3 = this.srcPoints;
        if (pointFArr3 != null) {
            PointF[] pointFArr4 = groupPhotoFace.srcPoints;
            if (pointFArr4 == null || !Arrays.equals(pointFArr3, pointFArr4)) {
                return false;
            }
        } else if (groupPhotoFace.srcPoints != null) {
            return false;
        }
        if (Intrinsics.areEqual(this.dstBitmapTag, groupPhotoFace.dstBitmapTag) && Intrinsics.areEqual(this.srcBitmapTag, groupPhotoFace.srcBitmapTag) && Intrinsics.areEqual(this.srcTag, groupPhotoFace.srcTag)) {
            return true;
        }
        return false;
    }

    public final String getDstBitmapTag() {
        return this.dstBitmapTag;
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

    public final int getGroupId() {
        return this.groupId;
    }

    public final String getSrcBitmapTag() {
        return this.srcBitmapTag;
    }

    public final Bitmap getSrcImage() {
        return this.srcImage;
    }

    public final PointF[] getSrcPoints() {
        return this.srcPoints;
    }

    public final Integer getSrcTag() {
        return this.srcTag;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6 = this.groupId * 31;
        Bitmap bitmap = this.dstImage;
        int i7 = 0;
        if (bitmap != null) {
            i = bitmap.hashCode();
        } else {
            i = 0;
        }
        int i8 = (i6 + i) * 31;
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
            i7 = Arrays.hashCode(pointFArr2);
        }
        int b = nl.b(this.srcBitmapTag, nl.b(this.dstBitmapTag, (i11 + i7) * 31, 31), 31);
        Integer num = this.srcTag;
        if (num != null) {
            i5 = num.intValue();
        } else {
            i5 = 1;
        }
        return b + i5;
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

    public final void setSrcTag(Integer num) {
        this.srcTag = num;
    }

    public String toString() {
        int i = this.groupId;
        Bitmap bitmap = this.dstImage;
        Rect rect = this.dstRect;
        String arrays = Arrays.toString(this.dstPoints);
        Bitmap bitmap2 = this.srcImage;
        String arrays2 = Arrays.toString(this.srcPoints);
        String str = this.dstBitmapTag;
        String str2 = this.srcBitmapTag;
        Integer num = this.srcTag;
        StringBuilder sb = new StringBuilder("GroupPhotoFace(groupId=");
        sb.append(i);
        sb.append(", dstImage=");
        sb.append(bitmap);
        sb.append(", dstRect=");
        sb.append(rect);
        sb.append(", dstPoints=");
        sb.append(arrays);
        sb.append(", srcImage=");
        sb.append(bitmap2);
        sb.append(", srcPoints=");
        sb.append(arrays2);
        sb.append(", dstBitmapTag=");
        ydo.a(sb, str, ", srcBitmapTag=", str2, ", srcTag=");
        sb.append(num);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ GroupPhotoFace(int i, Bitmap bitmap, Rect rect, PointF[] pointFArr, Bitmap bitmap2, PointF[] pointFArr2, String str, String str2, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : bitmap, rect, (i2 & 8) != 0 ? null : pointFArr, (i2 & 16) != 0 ? null : bitmap2, (i2 & 32) != 0 ? null : pointFArr2, (i2 & 64) != 0 ? "" : str, (i2 & 128) != 0 ? "" : str2, (i2 & 256) != 0 ? 1 : num);
    }
}
