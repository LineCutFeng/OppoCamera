package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.common.Rating;
import androidx.media3.common.util.Consumer;
import androidx.media3.session.MediaController;
import androidx.media3.session.MediaControllerImplBase;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class v implements MediaControllerImplBase.RemoteSessionTask, Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaControllerImplBase f269a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v(MediaControllerImplBase mediaControllerImplBase, Object obj) {
        this.f269a = mediaControllerImplBase;
        this.b = obj;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        this.f269a.lambda$onExtrasChanged$107((Bundle) this.b, (MediaController.Listener) obj);
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        this.f269a.lambda$setRating$20((Rating) this.b, iMediaSession, i);
    }
}
