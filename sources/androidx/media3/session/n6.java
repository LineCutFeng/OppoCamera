package androidx.media3.session;

import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionImpl;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class n6 implements MediaSessionImpl.RemoteControllerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f195a;

    public /* synthetic */ n6(int i) {
        this.f195a = i;
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public final void run(MediaSession.ControllerCb controllerCb, int i) {
        controllerCb.onPlaybackSuppressionReasonChanged(i, this.f195a);
    }
}
