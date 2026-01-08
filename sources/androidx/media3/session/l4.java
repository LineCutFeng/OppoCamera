package androidx.media3.session;

import android.os.Bundle;
import androidx.media3.common.util.Consumer;
import androidx.media3.session.MediaController;
import androidx.media3.session.MediaControllerImplLegacy;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class l4 implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaControllerImplLegacy.ControllerCompatCallback f172a;
    public final /* synthetic */ Bundle b;

    public /* synthetic */ l4(MediaControllerImplLegacy.ControllerCompatCallback controllerCompatCallback, Bundle bundle) {
        this.f172a = controllerCompatCallback;
        this.b = bundle;
    }

    @Override // androidx.media3.common.util.Consumer
    public final void accept(Object obj) {
        this.f172a.lambda$onExtrasChanged$2(this.b, (MediaController.Listener) obj);
    }
}
