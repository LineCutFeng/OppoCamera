package com.oplus.aiunit.open.aiface.plugin;

import android.graphics.PointF;
import android.graphics.Rect;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.nx9;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.u61;
import com.oplus.aiunit.vision.ym4;
import com.oplus.aiunit.vision.zl2;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class AIFaceInfo {
    private final Integer age;
    private boolean autoEdit;
    private final float avgPupilAvgCorner;
    private final float avgPupilCenterOffset;
    private final int error;
    private final int expreClass;
    private final float eyeOpenWidth;
    private final float[] faceEmb;
    private final float faceExpressionScore;
    private final byte[] faceFeature;
    private final float faceHappyScore;
    private PointF[] faceLandmark;
    private final float facePixelMean;
    private final int faceQuality;
    private Rect faceRect;
    private final byte[] faceVisible;
    private final int fileHeight;
    private final int fileWidth;
    private final boolean isEyeOpen;
    private final float maxPupilCenterOffset;
    private final float maxPupilEdgeOffset;
    private String message;
    private final float mouthDownHScore;
    private final float mouthOpenInnerScore;
    private final float mouthOpenOuterScore;
    private int orgHeight;
    private int orgWidth;
    private final float pitch;
    private final float roll;
    private String tag;
    private final float visMouthRatio;
    private final float yaw;

    public AIFaceInfo() {
        this(null, null, null, null, null, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0, 0, 0, false, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0, null, 0, 0, -1, null);
    }

    public final byte[] component1() {
        return this.faceFeature;
    }

    public final float component10() {
        return this.roll;
    }

    public final float component11() {
        return this.facePixelMean;
    }

    public final float component12() {
        return this.faceExpressionScore;
    }

    public final byte[] component13() {
        return this.faceVisible;
    }

    public final int component14() {
        return this.faceQuality;
    }

    public final int component15() {
        return this.orgWidth;
    }

    public final int component16() {
        return this.orgHeight;
    }

    public final boolean component17() {
        return this.autoEdit;
    }

    public final String component18() {
        return this.tag;
    }

    public final float component19() {
        return this.mouthOpenInnerScore;
    }

    public final float[] component2() {
        return this.faceEmb;
    }

    public final float component20() {
        return this.visMouthRatio;
    }

    public final float component21() {
        return this.maxPupilCenterOffset;
    }

    public final float component22() {
        return this.maxPupilEdgeOffset;
    }

    public final float component23() {
        return this.avgPupilCenterOffset;
    }

    public final float component24() {
        return this.avgPupilAvgCorner;
    }

    public final float component25() {
        return this.mouthDownHScore;
    }

    public final float component26() {
        return this.mouthOpenOuterScore;
    }

    public final int component27() {
        return this.expreClass;
    }

    public final float component28() {
        return this.faceHappyScore;
    }

    public final int component29() {
        return this.error;
    }

    public final Integer component3() {
        return this.age;
    }

    public final String component30() {
        return this.message;
    }

    public final int component31() {
        return this.fileWidth;
    }

    public final int component32() {
        return this.fileHeight;
    }

    public final Rect component4() {
        return this.faceRect;
    }

    public final PointF[] component5() {
        return this.faceLandmark;
    }

    public final boolean component6() {
        return this.isEyeOpen;
    }

    public final float component7() {
        return this.eyeOpenWidth;
    }

    public final float component8() {
        return this.pitch;
    }

    public final float component9() {
        return this.yaw;
    }

    public final AIFaceInfo copy(byte[] bArr, float[] fArr, Integer num, Rect rect, PointF[] pointFArr, boolean z, float f, float f2, float f3, float f4, float f5, float f6, byte[] bArr2, int i, int i2, int i3, boolean z2, String str, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, int i4, float f15, int i5, String str2, int i6, int i7) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        return new AIFaceInfo(bArr, fArr, num, rect, pointFArr, z, f, f2, f3, f4, f5, f6, bArr2, i, i2, i3, z2, str, f7, f8, f9, f10, f11, f12, f13, f14, i4, f15, i5, str2, i6, i7);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(AIFaceInfo.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.aiunit.open.aiface.plugin.AIFaceInfo");
        AIFaceInfo aIFaceInfo = (AIFaceInfo) obj;
        byte[] bArr = this.faceFeature;
        if (bArr != null) {
            byte[] bArr2 = aIFaceInfo.faceFeature;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (aIFaceInfo.faceFeature != null) {
            return false;
        }
        if (!Intrinsics.areEqual(this.faceRect, aIFaceInfo.faceRect)) {
            return false;
        }
        PointF[] pointFArr = this.faceLandmark;
        if (pointFArr != null) {
            PointF[] pointFArr2 = aIFaceInfo.faceLandmark;
            if (pointFArr2 == null || !Arrays.equals(pointFArr, pointFArr2)) {
                return false;
            }
        } else if (aIFaceInfo.faceLandmark != null) {
            return false;
        }
        if (this.isEyeOpen != aIFaceInfo.isEyeOpen) {
            return false;
        }
        if (this.eyeOpenWidth == aIFaceInfo.eyeOpenWidth) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        if (this.pitch == aIFaceInfo.pitch) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return false;
        }
        if (this.yaw == aIFaceInfo.yaw) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            return false;
        }
        if (this.roll == aIFaceInfo.roll) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (!z4) {
            return false;
        }
        if (this.facePixelMean == aIFaceInfo.facePixelMean) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (!z5) {
            return false;
        }
        if (this.faceExpressionScore == aIFaceInfo.faceExpressionScore) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (!z6) {
            return false;
        }
        byte[] bArr3 = this.faceVisible;
        if (bArr3 != null) {
            byte[] bArr4 = aIFaceInfo.faceVisible;
            if (bArr4 == null || !Arrays.equals(bArr3, bArr4)) {
                return false;
            }
        } else if (aIFaceInfo.faceVisible != null) {
            return false;
        }
        if (this.faceQuality != aIFaceInfo.faceQuality || this.orgWidth != aIFaceInfo.orgWidth || this.orgHeight != aIFaceInfo.orgHeight || this.autoEdit != aIFaceInfo.autoEdit || !Intrinsics.areEqual(this.tag, aIFaceInfo.tag) || this.expreClass != aIFaceInfo.expreClass) {
            return false;
        }
        if (this.faceHappyScore == aIFaceInfo.faceHappyScore) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (!z7) {
            return false;
        }
        if (this.mouthOpenInnerScore == aIFaceInfo.mouthOpenInnerScore) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (!z8) {
            return false;
        }
        if (this.mouthDownHScore == aIFaceInfo.mouthDownHScore) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (!z9) {
            return false;
        }
        if (this.mouthOpenOuterScore == aIFaceInfo.mouthOpenOuterScore) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        if (this.maxPupilEdgeOffset == aIFaceInfo.maxPupilEdgeOffset) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            return false;
        }
        if (this.maxPupilCenterOffset == aIFaceInfo.maxPupilCenterOffset) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (!z12) {
            return false;
        }
        if (this.avgPupilCenterOffset == aIFaceInfo.avgPupilCenterOffset) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (!z13) {
            return false;
        }
        if (this.avgPupilAvgCorner == aIFaceInfo.avgPupilAvgCorner) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (!z14) {
            return false;
        }
        return true;
    }

    public final Integer getAge() {
        return this.age;
    }

    public final boolean getAutoEdit() {
        return this.autoEdit;
    }

    public final float getAvgPupilAvgCorner() {
        return this.avgPupilAvgCorner;
    }

    public final float getAvgPupilCenterOffset() {
        return this.avgPupilCenterOffset;
    }

    public final int getError() {
        return this.error;
    }

    public final int getExpreClass() {
        return this.expreClass;
    }

    public final float getEyeOpenWidth() {
        return this.eyeOpenWidth;
    }

    public final float[] getFaceEmb() {
        return this.faceEmb;
    }

    public final float getFaceExpressionScore() {
        return this.faceExpressionScore;
    }

    public final byte[] getFaceFeature() {
        return this.faceFeature;
    }

    public final float getFaceHappyScore() {
        return this.faceHappyScore;
    }

    public final PointF[] getFaceLandmark() {
        return this.faceLandmark;
    }

    public final float getFacePixelMean() {
        return this.facePixelMean;
    }

    public final int getFaceQuality() {
        return this.faceQuality;
    }

    public final Rect getFaceRect() {
        return this.faceRect;
    }

    public final byte[] getFaceVisible() {
        return this.faceVisible;
    }

    public final int getFileHeight() {
        return this.fileHeight;
    }

    public final int getFileWidth() {
        return this.fileWidth;
    }

    public final float getMaxPupilCenterOffset() {
        return this.maxPupilCenterOffset;
    }

    public final float getMaxPupilEdgeOffset() {
        return this.maxPupilEdgeOffset;
    }

    public final String getMessage() {
        return this.message;
    }

    public final float getMouthDownHScore() {
        return this.mouthDownHScore;
    }

    public final float getMouthOpenInnerScore() {
        return this.mouthOpenInnerScore;
    }

    public final float getMouthOpenOuterScore() {
        return this.mouthOpenOuterScore;
    }

    public final int getOrgHeight() {
        return this.orgHeight;
    }

    public final int getOrgWidth() {
        return this.orgWidth;
    }

    public final float getPitch() {
        return this.pitch;
    }

    public final float getRoll() {
        return this.roll;
    }

    public final String getTag() {
        return this.tag;
    }

    public final float getVisMouthRatio() {
        return this.visMouthRatio;
    }

    public final float getYaw() {
        return this.yaw;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        byte[] bArr = this.faceFeature;
        int i4 = 0;
        if (bArr != null) {
            i = Arrays.hashCode(bArr);
        } else {
            i = 0;
        }
        int i5 = i * 31;
        Rect rect = this.faceRect;
        if (rect != null) {
            i2 = rect.hashCode();
        } else {
            i2 = 0;
        }
        int i6 = (i5 + i2) * 31;
        PointF[] pointFArr = this.faceLandmark;
        if (pointFArr != null) {
            i3 = Arrays.hashCode(pointFArr);
        } else {
            i3 = 0;
        }
        int a2 = ym4.a(this.faceExpressionScore, ym4.a(this.facePixelMean, ym4.a(this.roll, ym4.a(this.yaw, ym4.a(this.pitch, ym4.a(this.eyeOpenWidth, rd5.a(this.isEyeOpen, (i6 + i3) * 31, 31), 31), 31), 31), 31), 31), 31);
        byte[] bArr2 = this.faceVisible;
        if (bArr2 != null) {
            i4 = Arrays.hashCode(bArr2);
        }
        return Float.hashCode(this.avgPupilAvgCorner) + ym4.a(this.avgPupilCenterOffset, ym4.a(this.maxPupilEdgeOffset, ym4.a(this.maxPupilCenterOffset, ym4.a(this.mouthDownHScore, ym4.a(this.mouthOpenOuterScore, ym4.a(this.faceHappyScore, ym4.a(this.mouthOpenInnerScore, l65.a(this.expreClass, nl.b(this.tag, rd5.a(this.autoEdit, (((l65.a(this.faceQuality, (a2 + i4) * 31, 31) + this.orgWidth) * 31) + this.orgHeight) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final boolean isEyeOpen() {
        return this.isEyeOpen;
    }

    public final void setAutoEdit(boolean z) {
        this.autoEdit = z;
    }

    public final void setFaceLandmark(PointF[] pointFArr) {
        this.faceLandmark = pointFArr;
    }

    public final void setFaceRect(Rect rect) {
        this.faceRect = rect;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setOrgHeight(int i) {
        this.orgHeight = i;
    }

    public final void setOrgWidth(int i) {
        this.orgWidth = i;
    }

    public final void setTag(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tag = str;
    }

    public final String simpleString() {
        boolean z = this.isEyeOpen;
        boolean z2 = this.autoEdit;
        float f = this.faceExpressionScore;
        StringBuilder b = nx9.b("open=", z, "\nauto=", z2, "\nscore=");
        b.append(f);
        return b.toString();
    }

    public String toString() {
        Rect rect = this.faceRect;
        boolean z = this.isEyeOpen;
        float f = this.eyeOpenWidth;
        float f2 = this.pitch;
        float f3 = this.yaw;
        float f4 = this.roll;
        float f5 = this.facePixelMean;
        float f6 = this.faceExpressionScore;
        int i = this.faceQuality;
        int i2 = this.orgWidth;
        int i3 = this.orgHeight;
        int i4 = this.expreClass;
        float f7 = this.mouthOpenInnerScore;
        boolean z2 = this.autoEdit;
        String str = this.tag;
        float f8 = this.faceHappyScore;
        int i5 = this.error;
        String str2 = this.message;
        StringBuilder sb = new StringBuilder("AIFaceInfo(faceRect=");
        sb.append(rect);
        sb.append(", isEyeOpen=");
        sb.append(z);
        sb.append(", eyeOpenWidth=");
        zl2.a(sb, f, ", pitch=", f2, ", yaw=");
        zl2.a(sb, f3, ", roll=", f4, ", facePixelMean=");
        zl2.a(sb, f5, ", faceExpressionScore=", f6, ", faceQuality=");
        u61.b(sb, i, ", orgWidth=", i2, ", orgHeight=");
        u61.b(sb, i3, ", expreClass=", i4, ", mouthOpenInnerScore=");
        sb.append(f7);
        sb.append(", autoEdit=");
        sb.append(z2);
        sb.append(", tag='");
        sb.append(str);
        sb.append(", faceHappyScore=");
        sb.append(f8);
        sb.append(", error=");
        sb.append(i5);
        sb.append(", message=");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }

    public AIFaceInfo(byte[] bArr, float[] fArr, Integer num, Rect rect, PointF[] pointFArr, boolean z, float f, float f2, float f3, float f4, float f5, float f6, byte[] bArr2, int i, int i2, int i3, boolean z2, String str, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, int i4, float f15, int i5, String str2, int i6, int i7) {
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        this.faceFeature = bArr;
        this.faceEmb = fArr;
        this.age = num;
        this.faceRect = rect;
        this.faceLandmark = pointFArr;
        this.isEyeOpen = z;
        this.eyeOpenWidth = f;
        this.pitch = f2;
        this.yaw = f3;
        this.roll = f4;
        this.facePixelMean = f5;
        this.faceExpressionScore = f6;
        this.faceVisible = bArr2;
        this.faceQuality = i;
        this.orgWidth = i2;
        this.orgHeight = i3;
        this.autoEdit = z2;
        this.tag = str;
        this.mouthOpenInnerScore = f7;
        this.visMouthRatio = f8;
        this.maxPupilCenterOffset = f9;
        this.maxPupilEdgeOffset = f10;
        this.avgPupilCenterOffset = f11;
        this.avgPupilAvgCorner = f12;
        this.mouthDownHScore = f13;
        this.mouthOpenOuterScore = f14;
        this.expreClass = i4;
        this.faceHappyScore = f15;
        this.error = i5;
        this.message = str2;
        this.fileWidth = i6;
        this.fileHeight = i7;
    }

    public /* synthetic */ AIFaceInfo(byte[] bArr, float[] fArr, Integer num, Rect rect, PointF[] pointFArr, boolean z, float f, float f2, float f3, float f4, float f5, float f6, byte[] bArr2, int i, int i2, int i3, boolean z2, String str, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, int i4, float f15, int i5, String str2, int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? null : bArr, (i8 & 2) != 0 ? null : fArr, (i8 & 4) != 0 ? 0 : num, (i8 & 8) != 0 ? null : rect, (i8 & 16) != 0 ? null : pointFArr, (i8 & 32) != 0 ? true : z, (i8 & 64) != 0 ? 0.0f : f, (i8 & 128) != 0 ? 0.0f : f2, (i8 & 256) != 0 ? 0.0f : f3, (i8 & 512) != 0 ? 0.0f : f4, (i8 & 1024) != 0 ? 0.0f : f5, (i8 & 2048) != 0 ? 0.0f : f6, (i8 & 4096) != 0 ? null : bArr2, (i8 & 8192) != 0 ? 0 : i, (i8 & 16384) != 0 ? 0 : i2, (i8 & 32768) != 0 ? 0 : i3, (i8 & 65536) != 0 ? false : z2, (i8 & 131072) != 0 ? "" : str, (i8 & 262144) != 0 ? 0.0f : f7, (i8 & 524288) != 0 ? 0.0f : f8, (i8 & 1048576) != 0 ? 0.0f : f9, (i8 & 2097152) != 0 ? 0.0f : f10, (i8 & 4194304) != 0 ? 0.0f : f11, (i8 & 8388608) != 0 ? 0.0f : f12, (i8 & 16777216) != 0 ? 0.0f : f13, (i8 & CastModeFlagInfo.MODE_SINGLE_APP_CAST) != 0 ? 0.0f : f14, (i8 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? 0 : i4, (i8 & 134217728) != 0 ? 0.0f : f15, (i8 & 268435456) != 0 ? 0 : i5, (i8 & 536870912) != 0 ? null : str2, (i8 & 1073741824) != 0 ? 0 : i6, (i8 & Integer.MIN_VALUE) != 0 ? 0 : i7);
    }
}
