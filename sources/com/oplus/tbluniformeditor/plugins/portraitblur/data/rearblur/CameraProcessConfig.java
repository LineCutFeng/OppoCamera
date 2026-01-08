package com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur;

import com.oplus.aiunit.vision.dl2;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.tue;
import com.oplus.aiunit.vision.ym4;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CameraProcessConfig.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001c\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0002\u0010\u000eJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\nHÆ\u0003¢\u0006\u0002\u0010\u0013J\t\u0010!\u001a\u00020\fHÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003JZ\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020\b2\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010'\u001a\u00020\u0003H\u0016J\t\u0010(\u001a\u00020)HÖ\u0001R\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\n¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001a¨\u0006*"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraProcessConfig;", "", "refocusX", "", "refocusY", "focusRect", "", "focusRectValid", "", "faceRectArray", "", "blurStrength", "", "aperture", "(II[IZ[[IFF)V", "getAperture", "()F", "getBlurStrength", "getFaceRectArray", "()[[I", "[[I", "getFocusRect", "()[I", "getFocusRectValid", "()Z", "getRefocusX", "()I", "getRefocusY", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(II[IZ[[IFF)Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraProcessConfig;", "equals", "other", "hashCode", "toString", "", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CameraProcessConfig {
    private final float aperture;
    private final float blurStrength;
    private final int[][] faceRectArray;
    private final int[] focusRect;
    private final boolean focusRectValid;
    private final int refocusX;
    private final int refocusY;

    public CameraProcessConfig() {
        this(0, 0, null, false, null, 0.0f, 0.0f, 127, null);
    }

    public static /* synthetic */ CameraProcessConfig copy$default(CameraProcessConfig cameraProcessConfig, int i, int i2, int[] iArr, boolean z, int[][] iArr2, float f, float f2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = cameraProcessConfig.refocusX;
        }
        if ((i3 & 2) != 0) {
            i2 = cameraProcessConfig.refocusY;
        }
        if ((i3 & 4) != 0) {
            iArr = cameraProcessConfig.focusRect;
        }
        if ((i3 & 8) != 0) {
            z = cameraProcessConfig.focusRectValid;
        }
        if ((i3 & 16) != 0) {
            iArr2 = cameraProcessConfig.faceRectArray;
        }
        if ((i3 & 32) != 0) {
            f = cameraProcessConfig.blurStrength;
        }
        if ((i3 & 64) != 0) {
            f2 = cameraProcessConfig.aperture;
        }
        return cameraProcessConfig.copy(i, i2, iArr, z, iArr2, f, f2);
    }

    public final int component1() {
        return this.refocusX;
    }

    public final int component2() {
        return this.refocusY;
    }

    public final int[] component3() {
        return this.focusRect;
    }

    public final boolean component4() {
        return this.focusRectValid;
    }

    public final int[][] component5() {
        return this.faceRectArray;
    }

    public final float component6() {
        return this.blurStrength;
    }

    public final float component7() {
        return this.aperture;
    }

    public final CameraProcessConfig copy(int i, int i2, int[] iArr, boolean z, int[][] iArr2, float f, float f2) {
        Intrinsics.checkNotNullParameter(iArr, "focusRect");
        Intrinsics.checkNotNullParameter(iArr2, "faceRectArray");
        return new CameraProcessConfig(i, i2, iArr, z, iArr2, f, f2);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(CameraProcessConfig.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraProcessConfig");
        CameraProcessConfig cameraProcessConfig = (CameraProcessConfig) obj;
        if (this.refocusX != cameraProcessConfig.refocusX || this.refocusY != cameraProcessConfig.refocusY || !Arrays.equals(this.focusRect, cameraProcessConfig.focusRect) || this.focusRectValid != cameraProcessConfig.focusRectValid) {
            return false;
        }
        if (this.blurStrength == cameraProcessConfig.blurStrength) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        if (this.aperture == cameraProcessConfig.aperture) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return false;
        }
        return true;
    }

    public final float getAperture() {
        return this.aperture;
    }

    public final float getBlurStrength() {
        return this.blurStrength;
    }

    public final int[][] getFaceRectArray() {
        return this.faceRectArray;
    }

    public final int[] getFocusRect() {
        return this.focusRect;
    }

    public final boolean getFocusRectValid() {
        return this.focusRectValid;
    }

    public final int getRefocusX() {
        return this.refocusX;
    }

    public final int getRefocusY() {
        return this.refocusY;
    }

    public int hashCode() {
        int hashCode = Arrays.hashCode(this.focusRect);
        return Float.hashCode(this.aperture) + ym4.a(this.blurStrength, rd5.a(this.focusRectValid, (hashCode + (((this.refocusX * 31) + this.refocusY) * 31)) * 31, 31), 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CameraProcessConfig(refocusX=");
        sb.append(this.refocusX);
        sb.append(", refocusY=");
        sb.append(this.refocusY);
        sb.append(", focusRect=");
        dl2.b(this.focusRect, sb, ", focusRectValid=");
        sb.append(this.focusRectValid);
        sb.append(", faceRectArray=");
        sb.append(Arrays.toString(this.faceRectArray));
        sb.append(", blurStrength=");
        sb.append(this.blurStrength);
        sb.append(", aperture=");
        return tue.b(sb, this.aperture, ')');
    }

    public CameraProcessConfig(int i, int i2, int[] iArr, boolean z, int[][] iArr2, float f, float f2) {
        Intrinsics.checkNotNullParameter(iArr, "focusRect");
        Intrinsics.checkNotNullParameter(iArr2, "faceRectArray");
        this.refocusX = i;
        this.refocusY = i2;
        this.focusRect = iArr;
        this.focusRectValid = z;
        this.faceRectArray = iArr2;
        this.blurStrength = f;
        this.aperture = f2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ CameraProcessConfig(int r4, int r5, int[] r6, boolean r7, int[][] r8, float r9, float r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
        /*
            r3 = this;
            r12 = r11 & 1
            r0 = 0
            if (r12 == 0) goto L_0x0006
            r4 = r0
        L_0x0006:
            r12 = r11 & 2
            if (r12 == 0) goto L_0x000b
            r5 = r0
        L_0x000b:
            r12 = r11 & 4
            r1 = 4
            if (r12 == 0) goto L_0x0012
            int[] r6 = new int[r1]
        L_0x0012:
            r12 = r11 & 8
            if (r12 == 0) goto L_0x0017
            r7 = r0
        L_0x0017:
            r12 = r11 & 16
            if (r12 == 0) goto L_0x0029
            r8 = 10
            int[][] r12 = new int[r8]
        L_0x001f:
            if (r0 >= r8) goto L_0x0028
            int[] r2 = new int[r1]
            r12[r0] = r2
            int r0 = r0 + 1
            goto L_0x001f
        L_0x0028:
            r8 = r12
        L_0x0029:
            r12 = r11 & 32
            r0 = 0
            if (r12 == 0) goto L_0x002f
            r9 = r0
        L_0x002f:
            r11 = r11 & 64
            if (r11 == 0) goto L_0x0034
            r10 = r0
        L_0x0034:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraProcessConfig.<init>(int, int, int[], boolean, int[][], float, float, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
