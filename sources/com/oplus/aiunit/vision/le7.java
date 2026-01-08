package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.Player;
import com.oplus.tbl.exoplayer2.util.ListenerSet;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class le7 implements ListenerSet.Event {
    @Override // com.oplus.tbl.exoplayer2.util.ListenerSet.Event
    public final void invoke(Object obj) {
        ((Player.EventListener) obj).onSeekProcessed();
    }
}
