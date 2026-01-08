package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.session.MediaControllerStub;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class l3 implements ListenerSet.Event, MediaControllerStub.ControllerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f171a;

    public /* synthetic */ l3(Object obj) {
        this.f171a = obj;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        MediaControllerImplBase.lambda$updatePlayerInfo$70((PlayerInfo) this.f171a, (Player.Listener) obj);
    }

    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public final void run(MediaControllerImplBase mediaControllerImplBase) {
        mediaControllerImplBase.onExtrasChanged((Bundle) this.f171a);
    }
}
