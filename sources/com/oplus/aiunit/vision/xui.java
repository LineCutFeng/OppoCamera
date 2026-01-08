package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import com.oplus.aiunit.vision.hvi;
import com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.SingleThreadBlockingPipeline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RequestDispatcher.kt */
/* loaded from: classes10.dex */
public final class xui implements hvi.a, SingleThreadBlockingPipeline.b {

    /* renamed from: a  reason: collision with root package name */
    public final hvi f12281a;
    public final Handler b;
    public final SingleThreadBlockingPipeline c;
    public final yui d = new yui(this);

    /* compiled from: RequestDispatcher.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[onPipelineStateChanged] pipelineState is WORKING, return.";
        }
    }

    public xui(Uri uri, hvi hvi, boolean z, SingleThreadBlockingPipeline singleThreadBlockingPipeline) {
        Handler handler = new Handler(Looper.getMainLooper());
        Intrinsics.checkNotNullParameter(uri, RequestParamConstant.PARAM_KEY_IMAGE_URI);
        Intrinsics.checkNotNullParameter(hvi, "requestManager");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(singleThreadBlockingPipeline, "pipeline");
        this.f12281a = hvi;
        this.b = handler;
        this.c = singleThreadBlockingPipeline;
    }

    @Override // com.oplus.aiunit.vision.hvi.a
    public final void a() {
        synchronized (this) {
            this.b.removeCallbacks(this.d);
            this.b.post(this.d);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.SingleThreadBlockingPipeline.b
    public final void b(SingleThreadBlockingPipeline.PipelineState pipelineState, SingleThreadBlockingPipeline.PipelineState pipelineState2) {
        Intrinsics.checkNotNullParameter(pipelineState, "oldState");
        Intrinsics.checkNotNullParameter(pipelineState2, "newState");
        if (pipelineState2 == SingleThreadBlockingPipeline.PipelineState.WORKING) {
            kg8.c("RequestDispatcher", 3, a.INSTANCE);
            return;
        }
        synchronized (this) {
            this.b.removeCallbacks(this.d);
            this.b.post(this.d);
        }
    }
}
