package androidx.media3.session;

import androidx.media3.common.Bundleable;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Player;
import androidx.media3.common.util.ListenerSet;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class p0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f210a;
    public final /* synthetic */ Bundleable b;

    public /* synthetic */ p0(Bundleable bundleable, int i) {
        this.f210a = i;
        this.b = bundleable;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        int i = this.f210a;
        Bundleable bundleable = this.b;
        switch (i) {
            case 0:
                MediaControllerImplBase.lambda$onPlayerInfoChanged$96((PlayerInfo) bundleable, (Player.Listener) obj);
                return;
            default:
                ((Player.Listener) obj).onPlaylistMetadataChanged((MediaMetadata) bundleable);
                return;
        }
    }
}
