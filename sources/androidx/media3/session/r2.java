package androidx.media3.session;

import androidx.media3.common.util.Consumer;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionStub;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class r2 implements MediaControllerImplBase.RemoteSessionTask, MediaSessionStub.ControllerPlayerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f232a;

    public /* synthetic */ r2(Object obj) {
        this.f232a = obj;
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        ((MediaControllerImplBase) this.f232a).lambda$increaseDeviceVolume$51(iMediaSession, i);
    }

    @Override // androidx.media3.session.MediaSessionStub.ControllerPlayerTask
    public final void run(PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo) {
        ((Consumer) this.f232a).accept(playerWrapper);
    }
}
