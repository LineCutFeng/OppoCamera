package androidx.media3.session;

import android.view.Surface;
import androidx.media3.common.Player;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.MediaControllerStub;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class s implements ListenerSet.Event, MediaControllerStub.ControllerTask, Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f240a;

    public /* synthetic */ s(Object obj) {
        this.f240a = obj;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        ((PlayerWrapper) obj).setVideoSurface((Surface) this.f240a);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        MediaControllerImplBase.lambda$updatePlayerInfo$71((PlayerInfo) this.f240a, (Player.Listener) obj);
    }

    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public final void run(MediaControllerImplBase mediaControllerImplBase) {
        mediaControllerImplBase.notifyPeriodicSessionPositionInfoChanged((SessionPositionInfo) this.f240a);
    }
}
