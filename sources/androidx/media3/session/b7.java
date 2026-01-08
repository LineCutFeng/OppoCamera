package androidx.media3.session;

import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionImpl;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class b7 implements MediaSessionImpl.RemoteControllerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f74a;

    public /* synthetic */ b7(boolean z) {
        this.f74a = z;
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public final void run(MediaSession.ControllerCb controllerCb, int i) {
        controllerCb.onShuffleModeEnabledChanged(i, this.f74a);
    }
}
