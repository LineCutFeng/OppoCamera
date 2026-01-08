package androidx.media3.session;

import android.os.Handler;
import android.os.Message;
import androidx.media3.session.MediaControllerImplLegacy;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class m4 implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaControllerImplLegacy.ControllerCompatCallback f183a;

    public /* synthetic */ m4(MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback) {
        this.f183a = controllerCompatCallback;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return this.f183a.lambda$new$0(message);
    }
}
