package androidx.media3.session;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionStub;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class q implements ListenerSet.Event, MediaSessionStub.ControllerPlayerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f220a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q(Object obj, int i) {
        this.b = obj;
        this.f220a = i;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ((MediaControllerImplBase) this.b).lambda$setDeviceVolume$50(this.f220a, (Player.Listener) obj);
    }

    @Override // androidx.media3.session.MediaSessionStub.ControllerPlayerTask
    public final void run(PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo) {
        ((MediaSessionStub) this.b).lambda$removeMediaItem$42(this.f220a, playerWrapper, controllerInfo);
    }
}
