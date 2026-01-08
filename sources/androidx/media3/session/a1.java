package androidx.media3.session;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionStub;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a1 implements ListenerSet.Event, MediaSessionStub.SessionTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f58a;

    public /* synthetic */ a1(Object obj) {
        this.f58a = obj;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        MediaControllerImplBase.lambda$onPlayerInfoChanged$81((PlayerInfo) this.f58a, (Player.Listener) obj);
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i) {
        return ((MediaLibrarySessionImpl) mediaSessionImpl).onGetItemOnHandler(controllerInfo, (String) this.f58a);
    }
}
