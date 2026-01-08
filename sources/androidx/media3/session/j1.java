package androidx.media3.session;

import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaControllerStub;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class j1 implements ListenerSet.Event, MediaControllerImplBase.RemoteSessionTask, MediaControllerStub.ControllerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f150a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j1(int i, ImmutableList immutableList) {
        this.f150a = i;
        this.b = immutableList;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        MediaControllerImplBase.lambda$updatePlayerInfo$65((PlayerInfo) this.b, this.f150a, (Player.Listener) obj);
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        ((MediaControllerImplBase) this.b).lambda$seekToDefaultPosition$9(this.f150a, iMediaSession, i);
    }

    public /* synthetic */ j1(Object obj, int i) {
        this.b = obj;
        this.f150a = i;
    }

    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public final void run(MediaControllerImplBase mediaControllerImplBase) {
        mediaControllerImplBase.onSetCustomLayout(this.f150a, (List) this.b);
    }
}
