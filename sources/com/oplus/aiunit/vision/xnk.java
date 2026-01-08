package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.n2l;
import java.net.URL;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.input.UncheckedBufferedReader;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class xnk implements ListenerSet.Event, n2l.a, IOSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12202a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xnk(Object obj, int i) {
        this.f12202a = i;
        this.b = obj;
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        wwh wwh = (wwh) this.b;
        Intrinsics.checkNotNullParameter(wwh, "this$0");
        new a7l.a((Object) wwh.e, new Bundle(), new pkh("router://setting/third_party_info_sharing"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public final Object get() {
        int i = this.f12202a;
        Object obj = this.b;
        switch (i) {
            case 2:
                return ((URL) obj).openStream();
            default:
                return UncheckedBufferedReader.m((UncheckedBufferedReader) obj);
        }
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$43((SimpleBasePlayer.State) this.b, (Player.Listener) obj);
    }
}
