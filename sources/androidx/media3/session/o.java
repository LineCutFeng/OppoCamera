package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.common.Rating;
import androidx.media3.common.util.Consumer;
import androidx.media3.session.MediaController;
import androidx.media3.session.MediaControllerImplBase;
import androidx.media3.session.MediaControllerImplLegacy;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class o implements MediaControllerImplBase.RemoteSessionTask, Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f198a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o(Object obj, Object obj2, String str) {
        this.b = obj;
        this.f198a = str;
        this.c = obj2;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        ((MediaControllerImplLegacy.ControllerCompatCallback) this.b).lambda$onSessionEvent$1(this.f198a, (Bundle) this.c, (MediaController.Listener) obj);
    }

    @Override // androidx.media3.session.MediaControllerImplBase.RemoteSessionTask
    public final void run(IMediaSession iMediaSession, int i) {
        ((MediaControllerImplBase) this.b).lambda$setRating$19(this.f198a, (Rating) this.c, iMediaSession, i);
    }
}
