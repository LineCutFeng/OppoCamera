package androidx.media3.session;

import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionImpl;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class t6 implements MediaSessionImpl.RemoteControllerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f256a;
    public final /* synthetic */ PlayerWrapper b;

    public /* synthetic */ t6(int i, PlayerWrapper playerWrapper) {
        this.f256a = i;
        this.b = playerWrapper;
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public final void run(MediaSession.ControllerCb controllerCb, int i) {
        MediaSessionImpl.PlayerListener.lambda$onPlaybackStateChanged$4(this.f256a, this.b, controllerCb, i);
    }
}
