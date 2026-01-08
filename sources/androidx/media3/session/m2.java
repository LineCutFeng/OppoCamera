package androidx.media3.session;

import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaControllerStub;
import androidx.media3.session.PlayerInfo;
import java.util.List;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class m2 implements MediaControllerImplBase.RemoteSessionTask, MediaControllerStub.ControllerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f181a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m2(Object obj, Object obj2) {
        this.f181a = obj;
        this.b = obj2;
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        ((MediaControllerImplBase) this.f181a).lambda$setMediaItems$25((List) this.b, iMediaSession, i);
    }

    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public final void run(MediaControllerImplBase mediaControllerImplBase) {
        mediaControllerImplBase.onPlayerInfoChanged((PlayerInfo) this.f181a, (PlayerInfo.BundlingExclusions) this.b);
    }
}
