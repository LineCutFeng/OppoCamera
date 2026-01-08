package com.oplus.aiunit.vision;

import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.util.ListenerSet;
import java.nio.CharBuffer;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.input.UncheckedBufferedReader;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class snk implements ListenerSet.Event, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f10009a;

    public /* synthetic */ snk(Object obj) {
        this.f10009a = obj;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        return UncheckedBufferedReader.X((UncheckedBufferedReader) this.f10009a, (CharBuffer) obj);
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$38((SimpleBasePlayer.State) this.f10009a, (Player.Listener) obj);
    }
}
