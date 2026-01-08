package androidx.media3.session;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.MediaControllerImplLegacy;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionStub;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class g4 implements ListenerSet.Event, MediaSessionStub.SessionTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f122a;

    public /* synthetic */ g4(Object obj) {
        this.f122a = obj;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        MediaControllerImplLegacy.lambda$updateControllerInfo$17((MediaControllerImplLegacy.ControllerInfo) this.f122a, (Player.Listener) obj);
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i) {
        return MediaSessionStub.lambda$sendLibraryResultWhenReady$11((MediaSessionStub.SessionTask) this.f122a, (MediaLibrarySessionImpl) mediaSessionImpl, controllerInfo, i);
    }
}
