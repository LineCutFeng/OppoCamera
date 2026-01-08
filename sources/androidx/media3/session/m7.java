package androidx.media3.session;

import androidx.media3.session.MediaSession;
import androidx.media3.session.MediaSessionLegacyStub;
import androidx.media3.session.MediaSessionStub;
import java.util.List;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class m7 implements MediaSessionLegacyStub.SessionTask, MediaSessionStub.MediaItemPlayerTask {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f186a;
    public final /* synthetic */ Object b;

    public /* synthetic */ m7(Object obj, int i) {
        this.b = obj;
        this.f186a = i;
    }

    @Override // androidx.media3.session.MediaSessionLegacyStub.SessionTask
    public final void run(MediaSession.ControllerInfo controllerInfo) {
        ((MediaSessionLegacyStub) this.b).lambda$onRemoveQueueItemAt$20(this.f186a, controllerInfo);
    }

    @Override // androidx.media3.session.MediaSessionStub.MediaItemPlayerTask
    public final void run(PlayerWrapper playerWrapper, MediaSession.ControllerInfo controllerInfo, List list) {
        ((MediaSessionStub) this.b).lambda$addMediaItemsWithIndex$41(this.f186a, playerWrapper, controllerInfo, list);
    }
}
