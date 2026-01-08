package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoPlaybackControlManager.kt */
@SourceDebugExtension({"SMAP\nPhotoPlaybackControlManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoPlaybackControlManager.kt\ncom/oplus/gallery/photo_page/viewmodel/playbackcontrol/PhotoPlaybackControlManager$oLivePlaybackControl$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,142:1\n1#2:143\n*E\n"})
/* loaded from: classes8.dex */
public final class opg extends Lambda implements Function0<ppd> {
    final /* synthetic */ AVController.c $playerEventListener;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public opg(AVController.c cVar) {
        super(0);
        this.$playerEventListener = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ppd invoke() {
        ppd ppd = new ppd(this.$playerEventListener);
        ppd.d = true;
        return ppd;
    }
}
