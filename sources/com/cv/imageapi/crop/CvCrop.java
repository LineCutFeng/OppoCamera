package com.cv.imageapi.crop;

import android.graphics.Rect;
import android.util.Log;
import com.oplus.aiunit.vision.ynb;

/* loaded from: classes5.dex */
public class CvCrop {
    private long handle = -1;
    private int[] ret = {-1};
    private String TAG = "CvCrop";
    private CvCropHandle cvCrop = new CvCropHandle();
    private CvDetHandle cvDet = new CvDetHandle();
    private CvCropBackboneHandle cvCropBackbone = new CvCropBackboneHandle();

    public Rect[] getCropRegions(byte[] bArr, int i, int i2, float[] fArr, Rect[] rectArr) {
        if (bArr.length != i * i2 * 4) {
            Log.e(this.TAG, "Image not rgba_8888!");
            return null;
        }
        if (fArr.length == 0) {
            Log.e(this.TAG, "Crop ratio not set!");
        }
        long j = this.handle;
        if (j == -1) {
            Log.e(this.TAG, "Crop has not been init!");
            return null;
        }
        Rect[] runCropPipeline = CvCropJNILib.runCropPipeline(j, this.cvCropBackbone.getHandle(), this.cvDet.getHandle(), this.cvCrop.getHandle(), bArr, i, i2, fArr, rectArr, this.ret);
        if (this.ret[0] != 0) {
            ynb.a(new StringBuilder("Do crop fail with error code %d"), this.ret[0], this.TAG);
        }
        return runCropPipeline;
    }

    public String getVersion() {
        return CvCropJNILib.getVersion();
    }

    public int init(String str, String str2, String str3) {
        if (this.handle != -1) {
            release();
            Log.e(this.TAG, "Crop has been init!");
            return -1;
        }
        this.ret[0] = this.cvDet.init(str3);
        int[] iArr = this.ret;
        if (iArr[0] != 0) {
            ynb.a(new StringBuilder("cvDet init failed: "), this.ret[0], this.TAG);
            return this.ret[0];
        }
        iArr[0] = this.cvCropBackbone.init(str);
        int[] iArr2 = this.ret;
        if (iArr2[0] != 0) {
            ynb.a(new StringBuilder("cvCropBackbone init failed: "), this.ret[0], this.TAG);
            this.cvDet.release();
            return this.ret[0];
        }
        iArr2[0] = this.cvCrop.init(str2);
        int[] iArr3 = this.ret;
        if (iArr3[0] != 0) {
            ynb.a(new StringBuilder("cvCrop init failed: "), this.ret[0], this.TAG);
            this.cvDet.release();
            this.cvCropBackbone.release();
            return this.ret[0];
        }
        long initPipeline = CvCropJNILib.initPipeline(iArr3);
        this.handle = initPipeline;
        if (initPipeline != 1) {
            String str4 = this.TAG;
            Log.e(str4, "initPipeline init failed: " + this.handle);
            this.cvDet.release();
            this.cvCropBackbone.release();
            this.cvCrop.release();
            return -1;
        }
        Log.i(this.TAG, "Init handle success!");
        return this.ret[0];
    }

    public int release() {
        if (this.handle == -1) {
            return -1;
        }
        this.cvDet.release();
        this.cvCrop.release();
        this.cvCropBackbone.release();
        CvCropJNILib.releasePipeline(this.handle);
        this.handle = -1;
        Log.i(this.TAG, "Release handle!");
        return 0;
    }

    public void setDebug() {
        CvCropJNILib.setDebug();
    }

    public void testDet(byte[] bArr, int i, int i2, float f) {
        this.cvDet.execute(bArr, i, i2, f);
    }
}
