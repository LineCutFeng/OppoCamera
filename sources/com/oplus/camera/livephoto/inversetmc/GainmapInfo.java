package com.oplus.camera.livephoto.inversetmc;

import android.graphics.Bitmap;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.zd8;

/* loaded from: classes7.dex */
public class GainmapInfo {
    public int mBaseImageType;
    public float mDisplayRatioHdr;
    public float mDisplayRatioSdr;
    public Bitmap mGainmap;
    public float mHdrScale;
    public boolean mIsJpegR;
    public int mType;
    public float[] mEpsilonHdr = new float[4];
    public float[] mEpsilonSdr = new float[4];
    public float[] mGainmapGamma = new float[4];
    public float[] mGainmapRatioMax = new float[4];
    public float[] mGainmapRatioMin = new float[4];

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("GainmapInfo{mBaseImageType=");
        sb.append(this.mBaseImageType);
        sb.append(", mDisplayRatioHdr=");
        sb.append(this.mDisplayRatioHdr);
        sb.append(", mDisplayRatioSdr=");
        sb.append(this.mDisplayRatioSdr);
        sb.append(", mEpsilonHdr=");
        zd8.a(this.mEpsilonHdr, sb, ", mEpsilonSdr=");
        zd8.a(this.mEpsilonSdr, sb, ", mGainmap=");
        Bitmap bitmap = this.mGainmap;
        if (bitmap != null) {
            str = bitmap.toString();
        } else {
            str = "null";
        }
        sb.append(str);
        sb.append(", mGainmapGamma=");
        zd8.a(this.mGainmapGamma, sb, ", mGainmapRatioMax=");
        zd8.a(this.mGainmapRatioMax, sb, ", mGainmapRatioMin=");
        zd8.a(this.mGainmapRatioMin, sb, ", mHdrScale=");
        sb.append(this.mHdrScale);
        sb.append(", mIsJpegR=");
        sb.append(this.mIsJpegR);
        sb.append(", mType=");
        return kj1.a(sb, this.mType, '}');
    }
}
