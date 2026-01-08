package androidx.media3.session;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaControllerImplLegacy;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class r1 implements MediaControllerImplBase.RemoteSessionTask, ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f231a;

    public /* synthetic */ r1(Object obj) {
        this.f231a = obj;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        MediaControllerImplLegacy.lambda$updateControllerInfo$21((MediaControllerImplLegacy.ControllerInfo) this.f231a, (Player.Listener) obj);
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        ((MediaControllerImplBase) this.f231a).lambda$clearMediaItems$36(iMediaSession, i);
    }
}
