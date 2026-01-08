package androidx.media3.session;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.MediaControllerImplBase;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e1 implements ListenerSet.Event, MediaControllerImplBase.RemoteSessionTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f98a;

    public /* synthetic */ e1(Object obj) {
        this.f98a = obj;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        MediaControllerImplBase.lambda$onPlayerInfoChanged$85((PlayerInfo) this.f98a, (Player.Listener) obj);
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        ((MediaControllerImplBase.SurfaceCallback) this.f98a).lambda$surfaceDestroyed$1(iMediaSession, i);
    }
}
