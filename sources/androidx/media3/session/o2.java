package androidx.media3.session;

import androidx.media3.common.Bundleable;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.MediaControllerStub;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class o2 implements ListenerSet.Event, MediaControllerStub.ControllerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Bundleable f201a;

    public /* synthetic */ o2(Bundleable bundleable) {
        this.f201a = bundleable;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ((Player.Listener) obj).onPlaybackParametersChanged((PlaybackParameters) this.f201a);
    }

    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public final void run(MediaControllerImplBase mediaControllerImplBase) {
        mediaControllerImplBase.onConnected((ConnectionState) this.f201a);
    }
}
