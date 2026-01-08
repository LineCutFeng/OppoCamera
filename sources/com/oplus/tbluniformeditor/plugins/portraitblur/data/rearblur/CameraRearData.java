package com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.gallery.nativememoryjni.GalleryNativeMemory;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.lx2;
import com.oplus.aiunit.vision.rd5;
import com.oplus.aiunit.vision.tb;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CameraRearData.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0012\b\b\u0018\u0000 )2\u00020\u0001:\u0001)BG\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b'\u0010(J\u0006\u0010\u0003\u001a\u00020\u0002J\u0013\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\t\u0010\t\u001a\u00020\u0007HÆ\u0003J\t\u0010\n\u001a\u00020\u0007HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0003JI\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\t\u0010\u0019\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0011\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0012\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\u0013\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\u0015\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\"\u001a\u0004\b\u0015\u0010#R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0016\u0010$\u001a\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearData;", "", "Lcom/oplus/aiunit/vision/lx2;", "asBackBlurInitParameter", "other", "", "equals", "", "hashCode", "component1", "component2", "component3", "", "component4", "component5", "Landroid/graphics/Bitmap;", "component6", "width", "height", "format", "data", "isYuvData", "bitmap", "copy", "", "toString", "I", "getWidth", "()I", "getHeight", "getFormat", "[B", "getData", "()[B", "Z", "()Z", "Landroid/graphics/Bitmap;", "getBitmap", "()Landroid/graphics/Bitmap;", "<init>", "(III[BZLandroid/graphics/Bitmap;)V", "Companion", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class CameraRearData {
    public static final Companion Companion = new Companion(null);
    public static final float FACTOR_YUV_MEMORY_ALLOCATION = 1.5f;
    private final Bitmap bitmap;
    private final byte[] data;
    private final int format;
    private final int height;
    private final boolean isYuvData;
    private final int width;

    /* compiled from: CameraRearData.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/oplus/tbluniformeditor/plugins/portraitblur/data/rearblur/CameraRearData$Companion;", "", "()V", "FACTOR_YUV_MEMORY_ALLOCATION", "", "libportraitblurplugin_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public CameraRearData() {
        this(0, 0, 0, null, false, null, 63, null);
    }

    public static /* synthetic */ CameraRearData copy$default(CameraRearData cameraRearData, int i, int i2, int i3, byte[] bArr, boolean z, Bitmap bitmap, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = cameraRearData.width;
        }
        if ((i4 & 2) != 0) {
            i2 = cameraRearData.height;
        }
        if ((i4 & 4) != 0) {
            i3 = cameraRearData.format;
        }
        if ((i4 & 8) != 0) {
            bArr = cameraRearData.data;
        }
        if ((i4 & 16) != 0) {
            z = cameraRearData.isYuvData;
        }
        if ((i4 & 32) != 0) {
            bitmap = cameraRearData.bitmap;
        }
        return cameraRearData.copy(i, i2, i3, bArr, z, bitmap);
    }

    public final lx2 asBackBlurInitParameter() {
        lx2 lx2 = new lx2();
        lx2.f6953a = this.width;
        lx2.b = this.height;
        lx2.c = this.format;
        GalleryNativeMemory galleryNativeMemory = GalleryNativeMemory.f1369a;
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            long rgba2Yuv = galleryNativeMemory.rgba2Yuv(bitmap);
            byte[] bArr = new byte[(int) (((float) (this.width * this.height)) * 1.5f)];
            galleryNativeMemory.copyBuff2ByteArray(rgba2Yuv, bArr);
            galleryNativeMemory.free(rgba2Yuv);
            lx2.e = bArr;
        } else {
            byte[] bArr2 = this.data;
            int i = 0;
            if (bArr2 != null) {
                if (this.isYuvData) {
                    lx2.e = bArr2;
                } else {
                    long rgba2Yuv2 = galleryNativeMemory.rgba2Yuv(BitmapFactory.decodeByteArray(bArr2, 0, bArr2.length));
                    byte[] bArr3 = new byte[(int) (((float) (this.width * this.height)) * 1.5f)];
                    galleryNativeMemory.copyBuff2ByteArray(rgba2Yuv2, bArr3);
                    galleryNativeMemory.free(rgba2Yuv2);
                    lx2.e = bArr3;
                }
            }
            byte[] bArr4 = lx2.e;
            if (bArr4 != null) {
                i = bArr4.length;
            }
            lx2.d = i;
        }
        return lx2;
    }

    public final int component1() {
        return this.width;
    }

    public final int component2() {
        return this.height;
    }

    public final int component3() {
        return this.format;
    }

    public final byte[] component4() {
        return this.data;
    }

    public final boolean component5() {
        return this.isYuvData;
    }

    public final Bitmap component6() {
        return this.bitmap;
    }

    public final CameraRearData copy(int i, int i2, int i3, byte[] bArr, boolean z, Bitmap bitmap) {
        return new CameraRearData(i, i2, i3, bArr, z, bitmap);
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
        if (!Intrinsics.areEqual(CameraRearData.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.tbluniformeditor.plugins.portraitblur.data.rearblur.CameraRearData");
        CameraRearData cameraRearData = (CameraRearData) obj;
        if (this.width != cameraRearData.width || this.height != cameraRearData.height || this.format != cameraRearData.format) {
            return false;
        }
        byte[] bArr = this.data;
        if (bArr != null) {
            byte[] bArr2 = cameraRearData.data;
            if (bArr2 == null || !Arrays.equals(bArr, bArr2)) {
                return false;
            }
        } else if (cameraRearData.data != null) {
            return false;
        }
        if (this.isYuvData == cameraRearData.isYuvData && Intrinsics.areEqual(this.bitmap, cameraRearData.bitmap)) {
            return true;
        }
        return false;
    }

    public final Bitmap getBitmap() {
        return this.bitmap;
    }

    public final byte[] getData() {
        return this.data;
    }

    public final int getFormat() {
        return this.format;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public int hashCode() {
        int i;
        int i2 = ((((this.width * 31) + this.height) * 31) + this.format) * 31;
        byte[] bArr = this.data;
        int i3 = 0;
        if (bArr != null) {
            i = Arrays.hashCode(bArr);
        } else {
            i = 0;
        }
        int a2 = rd5.a(this.isYuvData, (i2 + i) * 31, 31);
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            i3 = bitmap.hashCode();
        }
        return a2 + i3;
    }

    public final boolean isYuvData() {
        return this.isYuvData;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CameraRearData(width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", format=");
        sb.append(this.format);
        sb.append(", data=");
        tb.b(this.data, sb, ", isYuvData=");
        sb.append(this.isYuvData);
        sb.append(", bitmap=");
        return lg2.b(sb, this.bitmap, ')');
    }

    public CameraRearData(int i, int i2, int i3, byte[] bArr, boolean z, Bitmap bitmap) {
        this.width = i;
        this.height = i2;
        this.format = i3;
        this.data = bArr;
        this.isYuvData = z;
        this.bitmap = bitmap;
    }

    public /* synthetic */ CameraRearData(int i, int i2, int i3, byte[] bArr, boolean z, Bitmap bitmap, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? null : bArr, (i4 & 16) != 0 ? true : z, (i4 & 32) != 0 ? null : bitmap);
    }
}
