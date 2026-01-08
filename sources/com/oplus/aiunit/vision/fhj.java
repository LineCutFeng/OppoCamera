package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.oplus.aiunit.vision.frc;

/* compiled from: SdkCallbackInterface.java */
/* loaded from: classes11.dex */
public final class fhj {

    /* renamed from: a  reason: collision with root package name */
    public g f4140a;
    public final a b = new a();
    public final b c = new b();
    public final c d = new c();
    public final d e = new d();
    public final e f = new e();
    public final f g = new f();

    /* compiled from: SdkCallbackInterface.java */
    /* loaded from: classes11.dex */
    public class a implements NvsStreamingContext.CompileCallback {
        public a() {
        }

        @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback
        public final void onCompileFailed(NvsTimeline nvsTimeline) {
            g gVar = fhj.this.f4140a;
            if (gVar != null) {
                gVar.onCompileFailed(nvsTimeline);
            }
        }

        @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback
        public final void onCompileFinished(NvsTimeline nvsTimeline) {
            g gVar = fhj.this.f4140a;
            if (gVar != null) {
                gVar.onCompileFinished(nvsTimeline);
            }
        }

        @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback
        public final void onCompileProgress(NvsTimeline nvsTimeline, int i) {
            g gVar = fhj.this.f4140a;
            if (gVar != null) {
                gVar.onCompileProgress(nvsTimeline, i);
            }
        }
    }

    /* compiled from: SdkCallbackInterface.java */
    /* loaded from: classes11.dex */
    public class b implements NvsStreamingContext.CompileCallback2 {
        public b() {
        }

        @Override // com.meicam.sdk.NvsStreamingContext.CompileCallback2
        public final void onCompileCompleted(NvsTimeline nvsTimeline, boolean z) {
            g gVar = fhj.this.f4140a;
            if (gVar != null) {
                gVar.onCompileCompleted(nvsTimeline, z);
            }
        }
    }

    /* compiled from: SdkCallbackInterface.java */
    /* loaded from: classes11.dex */
    public class c implements NvsStreamingContext.PlaybackCallback {
        public c() {
        }

        @Override // com.meicam.sdk.NvsStreamingContext.PlaybackCallback
        public final void onPlaybackEOF(NvsTimeline nvsTimeline) {
            g gVar = fhj.this.f4140a;
            if (gVar != null) {
                gVar.onPlaybackEOF(nvsTimeline);
            }
        }

        @Override // com.meicam.sdk.NvsStreamingContext.PlaybackCallback
        public final void onPlaybackPreloadingCompletion(NvsTimeline nvsTimeline) {
            g gVar = fhj.this.f4140a;
            if (gVar != null) {
                gVar.onPlaybackPreloadingCompletion(nvsTimeline);
            }
        }

        @Override // com.meicam.sdk.NvsStreamingContext.PlaybackCallback
        public final void onPlaybackStopped(NvsTimeline nvsTimeline) {
            g gVar = fhj.this.f4140a;
            if (gVar != null) {
                gVar.onPlaybackStopped(nvsTimeline);
            }
        }
    }

    /* compiled from: SdkCallbackInterface.java */
    /* loaded from: classes11.dex */
    public class d implements NvsStreamingContext.PlaybackCallback2 {
        public d() {
        }

        @Override // com.meicam.sdk.NvsStreamingContext.PlaybackCallback2
        public final void onPlaybackTimelinePosition(NvsTimeline nvsTimeline, long j) {
            g gVar = fhj.this.f4140a;
            if (gVar != null) {
                gVar.onPlaybackTimelinePosition(nvsTimeline, j);
            }
        }
    }

    /* compiled from: SdkCallbackInterface.java */
    /* loaded from: classes11.dex */
    public class f implements NvsStreamingContext.PlaybackExceptionCallback {
        public f() {
        }

        @Override // com.meicam.sdk.NvsStreamingContext.PlaybackExceptionCallback
        public final void onPlaybackException(NvsTimeline nvsTimeline, int i, String str) {
            g gVar = fhj.this.f4140a;
            if (gVar != null) {
                gVar.onPlaybackException(nvsTimeline, i, str);
            }
        }
    }

    /* compiled from: SdkCallbackInterface.java */
    /* loaded from: classes11.dex */
    public interface g {
        void onCompileCompleted(NvsTimeline nvsTimeline, boolean z);

        void onCompileFailed(NvsTimeline nvsTimeline);

        void onCompileFinished(NvsTimeline nvsTimeline);

        void onCompileProgress(NvsTimeline nvsTimeline, int i);

        void onFirstVideoFramePresented(NvsTimeline nvsTimeline);

        void onPlaybackEOF(NvsTimeline nvsTimeline);

        void onPlaybackException(NvsTimeline nvsTimeline, int i, String str);

        void onPlaybackPreloadingCompletion(NvsTimeline nvsTimeline);

        void onPlaybackStopped(NvsTimeline nvsTimeline);

        void onPlaybackTimelinePosition(NvsTimeline nvsTimeline, long j);
    }

    public fhj(frc.b bVar) {
        this.f4140a = bVar;
    }

    /* compiled from: SdkCallbackInterface.java */
    /* loaded from: classes11.dex */
    public class e implements NvsStreamingContext.StreamingEngineCallback {
        public e() {
        }

        @Override // com.meicam.sdk.NvsStreamingContext.StreamingEngineCallback
        public final void onFirstVideoFramePresented(NvsTimeline nvsTimeline) {
            g gVar = fhj.this.f4140a;
            if (gVar != null) {
                gVar.onFirstVideoFramePresented(nvsTimeline);
            }
        }

        @Override // com.meicam.sdk.NvsStreamingContext.StreamingEngineCallback
        public final void onStreamingEngineStateChanged(int i) {
        }
    }
}
