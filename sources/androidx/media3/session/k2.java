package androidx.media3.session;

import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Consumer;
import androidx.media3.session.MediaControllerImplBase;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class k2 implements MediaControllerImplBase.RemoteSessionTask, Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f161a;

    public /* synthetic */ k2(Object obj) {
        this.f161a = obj;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        ((PlayerWrapper) obj).setPlaybackParameters((PlaybackParameters) this.f161a);
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        ((MediaControllerImplBase) this.f161a).lambda$seekForward$13(iMediaSession, i);
    }
}
