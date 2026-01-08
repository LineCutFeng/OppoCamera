package androidx.media3.session;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.MediaControllerImplBase;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f0 implements ListenerSet.Event, MediaControllerImplBase.RemoteSessionTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f107a;

    public /* synthetic */ f0(Object obj) {
        this.f107a = obj;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        MediaControllerImplBase.lambda$onPlayerInfoChanged$88((PlayerInfo) this.f107a, (Player.Listener) obj);
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        ((MediaControllerImplBase) this.f107a).lambda$setVideoSurfaceHolder$60(iMediaSession, i);
    }
}
