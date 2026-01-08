package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneUIController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorRingtoneUIController.kt */
/* loaded from: classes11.dex */
public final class bq6 extends Lambda implements Function0<String> {
    final /* synthetic */ EditorRingtoneUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bq6(EditorRingtoneUIController editorRingtoneUIController) {
        super(0);
        this.this$0 = editorRingtoneUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "play_click, isPlaying:" + this.this$0.o0().f15787a.J() + ", getCurrentTime:" + this.this$0.o0().f15787a.s() + ", getStartPlayPosition:" + this.this$0.p0() + ", getTrimOutPlayTime:" + this.this$0.r0();
    }
}
