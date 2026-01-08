package androidx.media3.session;

import androidx.media3.session.MediaControllerImplBase;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class n3 implements MediaControllerImplBase.RemoteSessionTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaControllerImplBase.SurfaceCallback f193a;

    public /* synthetic */ n3(MediaControllerImplBase.SurfaceCallback surfaceCallback) {
        this.f193a = surfaceCallback;
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        this.f193a.lambda$onSurfaceTextureDestroyed$3(iMediaSession, i);
    }
}
