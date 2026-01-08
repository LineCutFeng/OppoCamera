package androidx.media3.session;

import androidx.media3.common.MediaMetadata;
import androidx.media3.common.util.Consumer;
import androidx.media3.session.MediaControllerImplBase;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class x implements MediaControllerImplBase.RemoteSessionTask, Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f290a;

    public /* synthetic */ x(Object obj) {
        this.f290a = obj;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        ((PlayerWrapper) obj).setPlaylistMetadata((MediaMetadata) this.f290a);
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        ((MediaControllerImplBase) this.f290a).lambda$decreaseDeviceVolume$53(iMediaSession, i);
    }
}
