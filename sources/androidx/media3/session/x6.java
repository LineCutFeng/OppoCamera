package androidx.media3.session;

import androidx.media3.common.MediaMetadata;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionImpl;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class x6 implements MediaSessionImpl.RemoteControllerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaMetadata f297a;

    public /* synthetic */ x6(MediaMetadata mediaMetadata) {
        this.f297a = mediaMetadata;
    }

    @Override // androidx.media3.session.MediaSessionImpl.RemoteControllerTask
    public final void run(MediaSession.ControllerCb controllerCb, int i) {
        controllerCb.onMediaMetadataChanged(i, this.f297a);
    }
}
