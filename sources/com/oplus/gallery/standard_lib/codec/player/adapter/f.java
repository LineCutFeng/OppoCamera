package com.oplus.gallery.standard_lib.codec.player.adapter;

import androidx.media3.session.MediaController;
import com.oplus.tblplayer.utils.LogUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SessionPlayerWrapper.kt */
/* loaded from: classes10.dex */
public final class f extends Lambda implements Function0<String> {
    final /* synthetic */ int $playbackState;
    final /* synthetic */ MediaController $player;
    final /* synthetic */ SessionPlayerWrapper this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(SessionPlayerWrapper sessionPlayerWrapper, int i, MediaController mediaController) {
        super(0);
        this.this$0 = sessionPlayerWrapper;
        this.$playbackState = i;
        this.$player = mediaController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyBufferingInfoChangedIfNeed] ,isBuffering=" + this.this$0.i + ",playbackState=" + LogUtil.getExoPlayerStateString(this.$playbackState) + " ,playerState=" + this.this$0.k + ' ' + this.$player;
    }
}
