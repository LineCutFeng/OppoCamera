package com.youtu.ocr.ximage;

import android.graphics.Bitmap;
import android.graphics.Point;
import com.oplus.aiunit.vision.ah9;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.MeicamVideoClipEffect;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class DocDetector {

    /* renamed from: a  reason: collision with root package name */
    public static final DocDetector f16338a = new DocDetector();
    public static final int b = 10;

    static {
        System.loadLibrary("XDocProcessSDK");
        System.loadLibrary(MeicamVideoClipEffect.JSON_TYPE_NAME);
        new ah9();
    }

    public DocDetector() {
        new ArrayList(b);
    }

    public native String FindQuadByTextureNative(boolean z);

    public native boolean SetOESTextureIDNative(int i, int i2, int i3, int i4);

    public native byte[] bitmapToYUV(Bitmap bitmap);

    public native String detectTextByByteNative(byte[] bArr, int i, int i2, int i3);

    public native String detectTextByTextureNative(int i, int i2, int i3, int i4, boolean z);

    public native byte[] enhanceNative(byte[] bArr, int i, int i2, int i3);

    public native String getDetectorProfileValue();

    public native String getParam(String str);

    public native String getTextureProfileTime();

    public native String profileDetectorApplyTime(Bitmap bitmap, int i, int i2);

    public native String profileEnhance(Bitmap bitmap, int i, int i2);

    public native String profileQuad(Bitmap bitmap, Point[] pointArr);

    public native String profilexnnInitedByByteGPU(byte[] bArr, String str, int i, int i2);

    public native RectifyResult rectifyNative(byte[] bArr, int i, int i2, Point[] pointArr, int i3);

    public native void setParam(String str, String str2);

    public native String xnnApply(Bitmap bitmap);

    public native String xnnApplyByByte(byte[] bArr, int i, int i2, int i3);

    public native void xnnApplyByTexture(int i, int i2, int i3, int i4, int i5, boolean z);

    public native void xnnDestory();

    public native Bitmap xnnEnhance(Bitmap bitmap, int i);

    public native int xnnFindAutoType();

    public native boolean xnnInited(String str);

    public native boolean xnnInitedByByte(byte[] bArr);

    public native boolean xnnInitedByByteGPU(byte[] bArr, String str);

    public native boolean xnnInitedGPU(String str, String str2);

    public native Bitmap xnnQuad(Bitmap bitmap, Point[] pointArr);

    public native void xnnReleaseGLSource();
}
