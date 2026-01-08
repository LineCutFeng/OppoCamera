package com.oplus.aiuint.open.bestface.plugin;

import android.graphics.PointF;
import android.graphics.Rect;
import com.oplus.aiunit.vision.j61;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.xdo;
import com.oplus.aiunit.vision.ym4;
import com.oplus.aiunit.vision.zl2;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GroupPhotoFeature.kt */
/* loaded from: classes6.dex */
public final class GroupPhotoFeature {
    private GroupPhotoFeature bestFaceFeature;
    private float eyeOpenWidth;
    private byte[] faceFeature;
    private float facePixelMean;
    private PointF[] facePoints;
    private Rect faceRect;
    private int groupId;
    private String imageTag;
    private boolean isBase;
    private int isEyeOpen;
    private float pitch;
    private float roll;
    private float yaw;

    public GroupPhotoFeature() {
        this(null, null, null, null, 0.0f, 0, false, null, 0, 0.0f, 0.0f, 0.0f, 0.0f, 8191, null);
    }

    public final String component1() {
        return this.imageTag;
    }

    public final float component10() {
        return this.pitch;
    }

    public final float component11() {
        return this.yaw;
    }

    public final float component12() {
        return this.roll;
    }

    public final float component13() {
        return this.facePixelMean;
    }

    public final byte[] component2() {
        return this.faceFeature;
    }

    public final Rect component3() {
        return this.faceRect;
    }

    public final PointF[] component4() {
        return this.facePoints;
    }

    public final float component5() {
        return this.eyeOpenWidth;
    }

    public final int component6() {
        return this.isEyeOpen;
    }

    public final boolean component7() {
        return this.isBase;
    }

    public final GroupPhotoFeature component8() {
        return this.bestFaceFeature;
    }

    public final int component9() {
        return this.groupId;
    }

    public final GroupPhotoFeature copy(String str, byte[] bArr, Rect rect, PointF[] pointFArr, float f, int i, boolean z, GroupPhotoFeature groupPhotoFeature, int i2, float f2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter(str, "imageTag");
        return new GroupPhotoFeature(str, bArr, rect, pointFArr, f, i, z, groupPhotoFeature, i2, f2, f3, f4, f5);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        boolean z;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(GroupPhotoFeature.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.aiuint.open.bestface.plugin.GroupPhotoFeature");
        GroupPhotoFeature groupPhotoFeature = (GroupPhotoFeature) obj;
        if (!Intrinsics.areEqual(this.imageTag, groupPhotoFeature.imageTag)) {
            return false;
        }
        byte[] bArr = this.faceFeature;
        if (bArr != null) {
            byte[] bArr2 = groupPhotoFeature.faceFeature;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (groupPhotoFeature.faceFeature != null) {
            return false;
        }
        if (!Intrinsics.areEqual(this.faceRect, groupPhotoFeature.faceRect)) {
            return false;
        }
        PointF[] pointFArr = this.facePoints;
        if (pointFArr != null) {
            PointF[] pointFArr2 = groupPhotoFeature.facePoints;
            if (pointFArr2 == null || !Arrays.equals(pointFArr, pointFArr2)) {
                return false;
            }
        } else if (groupPhotoFeature.facePoints != null) {
            return false;
        }
        if (this.eyeOpenWidth == groupPhotoFeature.eyeOpenWidth) {
            z = true;
        } else {
            z = false;
        }
        if (z && this.isEyeOpen == groupPhotoFeature.isEyeOpen && this.isBase == groupPhotoFeature.isBase && Intrinsics.areEqual(this.bestFaceFeature, groupPhotoFeature.bestFaceFeature) && this.groupId == groupPhotoFeature.groupId) {
            return true;
        }
        return false;
    }

    public final GroupPhotoFeature getBestFaceFeature() {
        return this.bestFaceFeature;
    }

    public final float getEyeOpenWidth() {
        return this.eyeOpenWidth;
    }

    public final byte[] getFaceFeature() {
        return this.faceFeature;
    }

    public final float getFacePixelMean() {
        return this.facePixelMean;
    }

    public final PointF[] getFacePoints() {
        return this.facePoints;
    }

    public final Rect getFaceRect() {
        return this.faceRect;
    }

    public final int getGroupId() {
        return this.groupId;
    }

    public final String getImageTag() {
        return this.imageTag;
    }

    public final float getPitch() {
        return this.pitch;
    }

    public final float getRoll() {
        return this.roll;
    }

    public final float getYaw() {
        return this.yaw;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int hashCode = this.imageTag.hashCode() * 31;
        byte[] bArr = this.faceFeature;
        int i4 = 0;
        if (bArr != null) {
            i = Arrays.hashCode(bArr);
        } else {
            i = 0;
        }
        int i5 = (hashCode + i) * 31;
        Rect rect = this.faceRect;
        if (rect != null) {
            i2 = rect.hashCode();
        } else {
            i2 = 0;
        }
        int i6 = (i5 + i2) * 31;
        PointF[] pointFArr = this.facePoints;
        if (pointFArr != null) {
            i3 = Arrays.hashCode(pointFArr);
        } else {
            i3 = 0;
        }
        int a2 = rd5.a(this.isBase, (ym4.a(this.eyeOpenWidth, (i6 + i3) * 31, 31) + this.isEyeOpen) * 31, 31);
        GroupPhotoFeature groupPhotoFeature = this.bestFaceFeature;
        if (groupPhotoFeature != null) {
            i4 = groupPhotoFeature.hashCode();
        }
        return ((a2 + i4) * 31) + this.groupId;
    }

    public final boolean isBase() {
        return this.isBase;
    }

    public final int isEyeOpen() {
        return this.isEyeOpen;
    }

    public final void setBase(boolean z) {
        this.isBase = z;
    }

    public final void setBestFaceFeature(GroupPhotoFeature groupPhotoFeature) {
        this.bestFaceFeature = groupPhotoFeature;
    }

    public final void setEyeOpen(int i) {
        this.isEyeOpen = i;
    }

    public final void setEyeOpenWidth(float f) {
        this.eyeOpenWidth = f;
    }

    public final void setFaceFeature(byte[] bArr) {
        this.faceFeature = bArr;
    }

    public final void setFacePixelMean(float f) {
        this.facePixelMean = f;
    }

    public final void setFacePoints(PointF[] pointFArr) {
        this.facePoints = pointFArr;
    }

    public final void setFaceRect(Rect rect) {
        this.faceRect = rect;
    }

    public final void setGroupId(int i) {
        this.groupId = i;
    }

    public final void setImageTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imageTag = str;
    }

    public final void setPitch(float f) {
        this.pitch = f;
    }

    public final void setRoll(float f) {
        this.roll = f;
    }

    public final void setYaw(float f) {
        this.yaw = f;
    }

    public String toString() {
        String str = this.imageTag;
        String arrays = Arrays.toString(this.faceFeature);
        Rect rect = this.faceRect;
        String arrays2 = Arrays.toString(this.facePoints);
        float f = this.eyeOpenWidth;
        int i = this.isEyeOpen;
        boolean z = this.isBase;
        GroupPhotoFeature groupPhotoFeature = this.bestFaceFeature;
        int i2 = this.groupId;
        float f2 = this.pitch;
        float f3 = this.yaw;
        float f4 = this.roll;
        float f5 = this.facePixelMean;
        StringBuilder a2 = xdo.a("GroupPhotoFeature(imageTag=", str, ", faceFeature=", arrays, ", faceRect=");
        a2.append(rect);
        a2.append(", facePoints=");
        a2.append(arrays2);
        a2.append(", eyeOpenWidth=");
        a2.append(f);
        a2.append(", isEyeOpen=");
        a2.append(i);
        a2.append(", isBase=");
        a2.append(z);
        a2.append(", bestFaceFeature=");
        a2.append(groupPhotoFeature);
        a2.append(", groupId=");
        a2.append(i2);
        a2.append(", pitch=");
        a2.append(f2);
        a2.append(", yaw=");
        zl2.a(a2, f3, ", roll=", f4, ", facePixelMean=");
        return j61.a(a2, f5, ")");
    }

    public GroupPhotoFeature(String str, byte[] bArr, Rect rect, PointF[] pointFArr, float f, int i, boolean z, GroupPhotoFeature groupPhotoFeature, int i2, float f2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter(str, "imageTag");
        this.imageTag = str;
        this.faceFeature = bArr;
        this.faceRect = rect;
        this.facePoints = pointFArr;
        this.eyeOpenWidth = f;
        this.isEyeOpen = i;
        this.isBase = z;
        this.bestFaceFeature = groupPhotoFeature;
        this.groupId = i2;
        this.pitch = f2;
        this.yaw = f3;
        this.roll = f4;
        this.facePixelMean = f5;
    }

    public /* synthetic */ GroupPhotoFeature(String str, byte[] bArr, Rect rect, PointF[] pointFArr, float f, int i, boolean z, GroupPhotoFeature groupPhotoFeature, int i2, float f2, float f3, float f4, float f5, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? null : bArr, (i3 & 4) != 0 ? null : rect, (i3 & 8) != 0 ? null : pointFArr, (i3 & 16) != 0 ? 0.0f : f, (i3 & 32) != 0 ? 0 : i, (i3 & 64) != 0 ? false : z, (i3 & 128) == 0 ? groupPhotoFeature : null, (i3 & 256) == 0 ? i2 : 0, (i3 & 512) != 0 ? 0.0f : f2, (i3 & 1024) != 0 ? 0.0f : f3, (i3 & 2048) != 0 ? 0.0f : f4, (i3 & 4096) == 0 ? f5 : 0.0f);
    }
}
