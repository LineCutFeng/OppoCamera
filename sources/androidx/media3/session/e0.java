package androidx.media3.session;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionLegacyStub;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class e0 implements ListenerSet.Event, MediaSessionLegacyStub.SessionTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f97a;

    public /* synthetic */ e0(Object obj) {
        this.f97a = obj;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        MediaControllerImplBase.lambda$onPlayerInfoChanged$87((PlayerInfo) this.f97a, (Player.Listener) obj);
    }

    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public final void run(MediaSession.ControllerInfo controllerInfo) {
        ((MediaSessionLegacyStub) this.f97a).lambda$handleMediaPlayPauseOnHandler$2(controllerInfo);
    }
}
