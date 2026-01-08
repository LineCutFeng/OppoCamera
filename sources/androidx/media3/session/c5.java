package androidx.media3.session;

import androidx.media.MediaBrowserServiceCompat;
import androidx.media3.session.MediaSession;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f82a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ c5(int i, Object obj, Object obj2) {
        this.f82a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f82a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                MediaLibraryServiceLegacyStub.lambda$sendLibraryResultWithMediaItemsWhenReady$9((ListenableFuture) obj2, (MediaBrowserServiceCompat.Result) obj);
                return;
            default:
                ((MediaSessionStub) obj2).lambda$flushCommandQueue$53((MediaSession.ControllerInfo) obj);
                return;
        }
    }
}
