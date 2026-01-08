package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.common.util.Consumer;
import androidx.media3.session.MediaController;
import androidx.media3.session.MediaControllerImplLegacy;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionImpl;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class r3 implements Consumer, MediaSessionImpl.RemoteControllerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f233a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r3(Object obj, Object obj2) {
        this.f233a = obj;
        this.b = obj2;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        MediaControllerImplLegacy.n((MediaControllerImplLegacy) this.f233a, (MediaControllerImplLegacy.ControllerInfo) this.b, (MediaController.Listener) obj);
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public final void run(MediaSession.ControllerCb controllerCb, int i) {
        controllerCb.sendCustomCommand(i, (SessionCommand) this.f233a, (Bundle) this.b);
    }
}
