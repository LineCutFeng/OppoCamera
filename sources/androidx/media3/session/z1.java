package androidx.media3.session;

import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.MediaControllerImplBase;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class z1 implements MediaControllerImplBase.RemoteSessionTask, ListenerSet.Event, Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f312a;

    public /* synthetic */ z1(Object obj) {
        this.f312a = obj;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        ((PlayerWrapper) obj).setTrackSelectionParameters((TrackSelectionParameters) this.f312a);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ((Player.Listener) obj).onPlayerErrorChanged((PlaybackException) this.f312a);
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        ((MediaControllerImplBase) this.f312a).lambda$seekToDefaultPosition$8(iMediaSession, i);
    }
}
