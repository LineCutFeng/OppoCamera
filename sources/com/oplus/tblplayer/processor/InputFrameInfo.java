package com.oplus.tblplayer.processor;

import com.oplus.tbl.exoplayer2.GlTextureInfo;
import com.oplus.tbl.exoplayer2.util.Size;

/* loaded from: classes8.dex */
public class InputFrameInfo {
    private static final String TAG = "TblInputFrameInfo";
    public Size originSize;
    public long presentationTimeUs;
    public GlTextureInfo textureInfo;

    public InputFrameInfo(GlTextureInfo glTextureInfo, long j) {
        this.textureInfo = glTextureInfo;
        this.presentationTimeUs = j;
        this.originSize = new Size(glTextureInfo.width, glTextureInfo.height);
    }

    public void release() {
        this.textureInfo.release();
    }
}
