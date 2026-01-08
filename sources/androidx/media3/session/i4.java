package androidx.media3.session;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.MediaControllerImplLegacy;
import androidx.media3.session.MediaLibraryService;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionStub;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class i4 implements ListenerSet.Event, MediaSessionStub.SessionTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f143a;

    public /* synthetic */ i4(Object obj) {
        this.f143a = obj;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        MediaControllerImplLegacy.lambda$updateControllerInfo$19((MediaControllerImplLegacy.ControllerInfo) this.f143a, (Player.Listener) obj);
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i) {
        return ((MediaLibrarySessionImpl) mediaSessionImpl).onGetLibraryRootOnHandler(controllerInfo, (MediaLibraryService.LibraryParams) this.f143a);
    }
}
