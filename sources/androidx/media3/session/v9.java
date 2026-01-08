package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.common.Bundleable;
import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionStub;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class v9 implements MediaSessionStub.MediaItemsWithStartPositionPlayerTask, Bundleable.Creator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f278a;

    public /* synthetic */ v9(int i) {
        this.f278a = i;
    }

    @Override // androidx.media3.common.Bundleable.Creator
    public final Bundleable fromBundle(Bundle bundle) {
        switch (this.f278a) {
            case 1:
                return LibraryResult.b(bundle);
            default:
                return SessionCommand.lambda$static$0(bundle);
        }
    }

    @Override // androidx.media3.session.MediaSessionStub.MediaItemsWithStartPositionPlayerTask
    public final void run(PlayerWrapper playerWrapper, MediaSession.MediaItemsWithStartPosition mediaItemsWithStartPosition) {
        MediaUtils.setMediaItemsWithStartIndexAndPosition(playerWrapper, mediaItemsWithStartPosition);
    }
}
