package androidx.media3.session;

import androidx.media3.common.Bundleable;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaControllerStub;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class v2 implements MediaControllerImplBase.RemoteSessionTask, MediaControllerStub.ControllerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f272a;
    public final /* synthetic */ Bundleable b;

    public /* synthetic */ v2(Object obj, Bundleable bundleable) {
        this.f272a = obj;
        this.b = bundleable;
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        ((MediaControllerImplBase) this.f272a).lambda$addMediaItem$30((MediaItem) this.b, iMediaSession, i);
    }

    @Override // androidx.media3.session.MediaControllerStub.ControllerTask
    public final void run(MediaControllerImplBase mediaControllerImplBase) {
        mediaControllerImplBase.onAvailableCommandsChangedFromSession((SessionCommands) this.f272a, (Player.Commands) this.b);
    }
}
