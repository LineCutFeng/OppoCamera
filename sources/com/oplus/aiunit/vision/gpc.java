package com.oplus.aiunit.vision;

import android.util.Rational;
import com.meicam.sdk.NvsAVFileInfo;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsStreamingContext;

/* compiled from: MeicamAVFileInfo.java */
/* loaded from: classes11.dex */
public final class gpc implements y1a {

    /* renamed from: a  reason: collision with root package name */
    public final int f4694a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;
    public final long f;
    public final int g;
    public final float h;

    public gpc(String str) {
        this.f4694a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = -1;
        this.h = 30.0f;
        NvsStreamingContext nvsStreamingContext = dh6.b().f3268a;
        if (nvsStreamingContext == null) {
            kg8.n("MeicamAVFileInfo", "streaming context is null");
            return;
        }
        NvsAVFileInfo aVFileInfo = nvsStreamingContext.getAVFileInfo(str);
        if (aVFileInfo == null) {
            kg8.n("MeicamAVFileInfo", "file info is null");
            return;
        }
        if (aVFileInfo.getVideoStreamCount() > 0) {
            this.f4694a = aVFileInfo.getVideoStreamDimension(0).width;
            this.b = aVFileInfo.getVideoStreamDimension(0).height;
            this.c = aVFileInfo.getVideoStreamRotation(0);
            NvsRational videoStreamFrameRate = aVFileInfo.getVideoStreamFrameRate(0);
            if (videoStreamFrameRate != null && videoStreamFrameRate.den > 0) {
                this.h = new Rational(videoStreamFrameRate.num, videoStreamFrameRate.den).floatValue();
            }
        }
        this.e = aVFileInfo.getAVFileType();
        this.d = aVFileInfo.getDuration();
        this.f = aVFileInfo.getDataRate();
        this.g = aVFileInfo.getVideoStreamComponentBitCount(0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MeicamAVFileInfo{mImageWidth=");
        sb.append(this.f4694a);
        sb.append(", mImageHeight=");
        sb.append(this.b);
        sb.append(", mImageRotation=");
        sb.append(this.c);
        sb.append(", mVideoDuration=");
        sb.append(this.d);
        sb.append(", mAVFileType=");
        sb.append(this.e);
        sb.append(", mBitRate=");
        sb.append(this.f);
        sb.append(", mFps=");
        sb.append(this.h);
        sb.append(", mBitDepth=");
        return kj1.a(sb, this.g, '}');
    }
}
