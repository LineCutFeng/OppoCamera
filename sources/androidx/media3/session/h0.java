package androidx.media3.session;

import androidx.media3.common.Player;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionLegacyStub;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class h0 implements ListenerSet.Event, MediaSessionLegacyStub.SessionTask, Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f129a;

    public /* synthetic */ h0(Object obj) {
        this.f129a = obj;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        ((MediaSessionStub) this.f129a).lambda$play$19((PlayerWrapper) obj);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        MediaControllerImplBase.lambda$onPlayerInfoChanged$90((PlayerInfo) this.f129a, (Player.Listener) obj);
    }

    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public final void run(MediaSession.ControllerInfo controllerInfo) {
        ((MediaSessionLegacyStub) this.f129a).lambda$onPrepare$3(controllerInfo);
    }
}
