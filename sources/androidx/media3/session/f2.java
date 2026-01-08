package androidx.media3.session;

import androidx.media3.common.Rating;
import androidx.media3.common.util.Consumer;
import androidx.media3.session.MediaController;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionStub;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class f2 implements MediaControllerImplBase.RemoteSessionTask, MediaSessionStub.SessionTask, Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f109a;

    public /* synthetic */ f2(Object obj) {
        this.f109a = obj;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        ((MediaController) this.f109a).lambda$release$0((MediaController.Listener) obj);
    }

    @Override // androidx.media3.session.MediaSessionStub.SessionTask
    public final Object run(MediaSessionImpl mediaSessionImpl, MediaSession.ControllerInfo controllerInfo, int i) {
        return mediaSessionImpl.onSetRatingOnHandler(controllerInfo, (Rating) this.f109a);
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        ((MediaControllerImplBase) this.f109a).lambda$clearVideoSurface$57(iMediaSession, i);
    }
}
