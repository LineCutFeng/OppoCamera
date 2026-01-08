package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.common.Player;
import androidx.media3.session.MediaControllerStub;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionImpl;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class r4 implements MediaControllerStub.ControllerTask, MediaSessionImpl.RemoteControllerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f234a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ r4(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        this.b = positionInfo;
        this.c = positionInfo2;
        this.f234a = i;
    }

    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public final void run(MediaControllerImplBase mediaControllerImplBase) {
        MediaControllerStub.a((String) this.b, this.f234a, (Bundle) this.c, (MediaBrowserImplBase) mediaControllerImplBase);
    }

    public /* synthetic */ r4(String str, int i, Bundle bundle) {
        this.b = str;
        this.f234a = i;
        this.c = bundle;
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public final void run(MediaSession.ControllerCb controllerCb, int i) {
        controllerCb.onPositionDiscontinuity(i, (Player.PositionInfo) this.b, (Player.PositionInfo) this.c, this.f234a);
    }
}
