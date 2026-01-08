package com.oplus.tbl.exoplayer2.mediacodec;

import com.oplus.aiunit.vision.sic;
import java.util.List;

/* loaded from: classes11.dex */
public interface MediaCodecSelector {
    public static final MediaCodecSelector DEFAULT = new sic();

    List<MediaCodecInfo> getDecoderInfos(String str, boolean z, boolean z2);
}
