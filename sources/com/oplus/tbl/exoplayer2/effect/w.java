package com.oplus.tbl.exoplayer2.effect;

import android.content.Context;
import com.oplus.tbl.exoplayer2.ColorInfo;
import com.oplus.tbl.exoplayer2.DebugViewProvider;
import com.oplus.tbl.exoplayer2.VideoFrameProcessor;
import com.oplus.tbl.exoplayer2.effect.DefaultVideoFrameProcessor;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class w implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultVideoFrameProcessor.Factory f16123a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ DebugViewProvider c;
    public final /* synthetic */ ColorInfo d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ VideoFrameProcessingTaskExecutor f;
    public final /* synthetic */ Executor g;
    public final /* synthetic */ VideoFrameProcessor.Listener h;

    public /* synthetic */ w(DefaultVideoFrameProcessor.Factory factory, Context context, DebugViewProvider debugViewProvider, ColorInfo colorInfo, boolean z, VideoFrameProcessingTaskExecutor videoFrameProcessingTaskExecutor, Executor executor, VideoFrameProcessor.Listener listener) {
        this.f16123a = factory;
        this.b = context;
        this.c = debugViewProvider;
        this.d = colorInfo;
        this.e = z;
        this.f = videoFrameProcessingTaskExecutor;
        this.g = executor;
        this.h = listener;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f16123a.lambda$create$0(this.b, this.c, this.d, this.e, this.f, this.g, this.h);
    }
}
