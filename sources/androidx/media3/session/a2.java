package androidx.media3.session;

import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.MediaControllerImplBase;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a2 implements MediaControllerImplBase.RemoteSessionTask, ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f59a;

    public /* synthetic */ a2(Object obj) {
        this.f59a = obj;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ((Player.Listener) obj).onPlayerError((PlaybackException) this.f59a);
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        ((MediaControllerImplBase) this.f59a).lambda$seekToNextMediaItem$40(iMediaSession, i);
    }
}
