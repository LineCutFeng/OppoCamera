package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.meicam.sdk.NvsVideoFrameRetriever;

/* compiled from: MeicamVideoFrameRetriever.java */
/* loaded from: classes11.dex */
public final class jrc implements opa {

    /* renamed from: a  reason: collision with root package name */
    public NvsVideoFrameRetriever f6012a;

    @Override // com.oplus.aiunit.vision.opa
    public final Bitmap getFrameAtTime(long j) {
        NvsVideoFrameRetriever nvsVideoFrameRetriever = this.f6012a;
        if (nvsVideoFrameRetriever != null) {
            return nvsVideoFrameRetriever.getFrameAtTime(j, 0);
        }
        kg8.e("MeicamVideoFrameRetriever", "getFrameAtTime, mNvsVideoFrameRetriever == null", null);
        return null;
    }

    @Override // com.oplus.aiunit.vision.opa
    public final void release() {
        NvsVideoFrameRetriever nvsVideoFrameRetriever = this.f6012a;
        if (nvsVideoFrameRetriever == null) {
            kg8.d("MeicamVideoFrameRetriever", "release, mNvsVideoFrameRetriever == null");
        } else {
            nvsVideoFrameRetriever.release();
        }
    }
}
