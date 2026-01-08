package androidx.media3.session;

import androidx.media3.session.MediaSession;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f56a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(int i, Object obj, Object obj2) {
        this.f56a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f56a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ConnectedControllersManager.b((ConnectedControllersManager) obj2, (MediaSession.ControllerInfo) obj);
                return;
            default:
                MediaSessionService.a((MediaNotificationManager) obj2, (MediaSession) obj);
                return;
        }
    }
}
