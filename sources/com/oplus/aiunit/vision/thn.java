package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.Format;
import com.oplus.tbl.exoplayer2.decoder.DecoderReuseEvaluation;
import com.oplus.tbl.exoplayer2.video.VideoRendererEventListener;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class thn implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f10358a;
    public final /* synthetic */ Format b;
    public final /* synthetic */ DecoderReuseEvaluation c;

    public /* synthetic */ thn(VideoRendererEventListener.EventDispatcher eventDispatcher, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        this.f10358a = eventDispatcher;
        this.b = format;
        this.c = decoderReuseEvaluation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10358a.lambda$inputFormatChanged$2(this.b, this.c);
    }
}
