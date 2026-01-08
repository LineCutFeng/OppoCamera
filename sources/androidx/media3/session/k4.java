package androidx.media3.session;

import androidx.media3.common.util.Consumer;
import androidx.media3.session.MediaController;
import androidx.media3.session.MediaControllerImplLegacy;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class k4 implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaControllerImplLegacy.ControllerCompatCallback f163a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ k4(MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback, boolean z) {
        this.f163a = controllerCompatCallback;
        this.b = z;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        this.f163a.lambda$onCaptioningEnabledChanged$3(this.b, (MediaController.Listener) obj);
    }
}
