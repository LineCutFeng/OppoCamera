package androidx.media3.session;

import androidx.media3.common.util.Consumer;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionImpl;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class p6 implements MediaSessionImpl.RemoteControllerTask, Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f216a;

    public /* synthetic */ p6(int i) {
        this.f216a = i;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        ((PlayerWrapper) obj).setRepeatMode(this.f216a);
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public final void run(MediaSession.ControllerCb controllerCb, int i) {
        controllerCb.onRepeatModeChanged(i, this.f216a);
    }
}
