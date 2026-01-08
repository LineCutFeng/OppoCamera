package androidx.media3.session;

import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionImpl;
import androidx.media3.session.MediaSessionStub;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class r6 implements MediaSessionImpl.RemoteControllerTask, MediaSessionStub.SessionTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f236a;

    public /* synthetic */ r6(Object obj) {
        this.f236a = obj;
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i) {
        return MediaSessionStub.lambda$sendSessionResultWhenReady$3((MediaSessionStub.SessionTask) this.f236a, mediaSessionImpl, controllerInfo, i);
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public final void run(MediaSession.ControllerCb controllerCb, int i) {
        controllerCb.onTrackSelectionParametersChanged(i, (TrackSelectionParameters) this.f236a);
    }
}
