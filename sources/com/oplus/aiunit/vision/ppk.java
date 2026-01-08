package com.oplus.aiunit.vision;

import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.SimpleBasePlayer;
import com.google.common.base.Supplier;
import com.google.common.graph.AbstractNetwork;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class ppk implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8605a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ppk(int i, Object obj, Object obj2) {
        this.f8605a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // com.google.common.base.Supplier
    public final Object get() {
        int i = this.f8605a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return SimpleBasePlayer.lambda$setPlaybackParameters$10((SimpleBasePlayer.State) obj2, (PlaybackParameters) obj);
            default:
                return AbstractNetwork.b((AbstractNetwork) obj2, obj);
        }
    }
}
