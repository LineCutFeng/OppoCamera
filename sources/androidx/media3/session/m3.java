package androidx.media3.session;

import android.os.Handler;
import android.os.Message;
import androidx.media3.session.MediaControllerImplBase;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class m3 implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaControllerImplBase.FlushCommandQueueHandler f182a;

    public /* synthetic */ m3(MediaControllerImplBase.FlushCommandQueueHandler flushCommandQueueHandler) {
        this.f182a = flushCommandQueueHandler;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return this.f182a.handleMessage(message);
    }
}
