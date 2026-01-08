package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.cloudsync.PlayerStateOnNetwork;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoOnlinePlayerViewModel.kt */
/* loaded from: classes7.dex */
public final class cig extends Lambda implements Function0<String> {
    final /* synthetic */ PlayerStateOnNetwork $playUIState;
    final /* synthetic */ aig this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cig(aig aig, PlayerStateOnNetwork playerStateOnNetwork) {
        super(0);
        this.this$0 = aig;
        this.$playUIState = playerStateOnNetwork;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[doPlayerStateOnNetworkValid] shouldPlay=" + this.this$0.e + "||" + this.this$0.g + "  playUIState=" + this.$playUIState;
    }
}
