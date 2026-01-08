package androidx.media3.session;

import androidx.media.MediaSessionManager;
import androidx.media3.session.MediaSessionService;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class v7 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSessionService.MediaSessionServiceStub f276a;
    public final /* synthetic */ IMediaController b;
    public final /* synthetic */ MediaSessionManager.RemoteUserInfo c;
    public final /* synthetic */ ConnectionRequest d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;

    public /* synthetic */ v7(MediaSessionService.MediaSessionServiceStub mediaSessionServiceStub, IMediaController iMediaController, MediaSessionManager.RemoteUserInfo remoteUserInfo, ConnectionRequest connectionRequest, boolean z, int i, int i2) {
        this.f276a = mediaSessionServiceStub;
        this.b = iMediaController;
        this.c = remoteUserInfo;
        this.d = connectionRequest;
        this.e = z;
        this.f = i;
        this.g = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f276a.lambda$connect$0(this.b, this.c, this.d, this.e, this.f, this.g);
    }
}
