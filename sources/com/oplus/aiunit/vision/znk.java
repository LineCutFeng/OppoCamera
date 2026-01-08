package com.oplus.aiunit.vision;

import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.nd6;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.input.UncheckedBufferedReader;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class znk implements ListenerSet.Event, n2l.a, nd6.a, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f13073a;

    public /* synthetic */ znk(Object obj) {
        this.f13073a = obj;
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        t8n t8n = (t8n) this.f13073a;
        Intrinsics.checkNotNullParameter(t8n, "this$0");
        t8n.d();
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        return UncheckedBufferedReader.k((UncheckedBufferedReader) this.f13073a);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$44((SimpleBasePlayer.State) this.f13073a, (Player.Listener) obj);
    }

    @Override // com.oplus.aiunit.vision.nd6.a
    public final void onAnimationEnd() {
        OliveSection oliveSection = (OliveSection) this.f13073a;
        doj doj = OliveSection.j0;
        Intrinsics.checkNotNullParameter(oliveSection, "this$0");
        han.e(oliveSection.j, "NotificationVM/NotificationAction", new NotificationAction.f(null, false, false, 0, 0, null, null, null, false, 4079));
    }
}
