package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.media3.common.Bundleable;
import androidx.media3.common.Rating;
import com.oplus.tbl.exoplayer2.VideoFrameProcessingException;
import com.oplus.tbl.exoplayer2.drm.DrmSessionEventListener;
import com.oplus.tbl.exoplayer2.effect.GlShaderProgram;
import com.oplus.tbl.exoplayer2.effect.PassthroughShaderProgram;
import com.oplus.tbl.exoplayer2.util.Consumer;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.output.ThresholdingOutputStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class cfi implements Bundleable.Creator, Consumer, GlShaderProgram.ErrorListener, IOFunction {
    public static String a(String str, int i, String str2, int i2) {
        return str + i + str2 + i2;
    }

    @Override // com.oplus.tbl.exoplayer2.util.Consumer
    public void accept(Object obj) {
        ((DrmSessionEventListener.EventDispatcher) obj).drmKeysRemoved();
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        return ThresholdingOutputStream.a((ThresholdingOutputStream) obj);
    }

    @Override // androidx.media3.common.Bundleable.Creator
    public Bundleable fromBundle(Bundle bundle) {
        return Rating.a(bundle);
    }

    @Override // com.oplus.tbl.exoplayer2.effect.GlShaderProgram.ErrorListener
    public void onError(VideoFrameProcessingException videoFrameProcessingException) {
        PassthroughShaderProgram.b(videoFrameProcessingException);
    }
}
