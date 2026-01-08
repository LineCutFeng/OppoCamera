package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.widget.PlaySeekBar;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PlaySeekBar.kt */
/* loaded from: classes11.dex */
public final class hbh extends Lambda implements Function0<String> {
    final /* synthetic */ int $it;
    final /* synthetic */ PlaySeekBar this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hbh(PlaySeekBar playSeekBar, int i) {
        super(0);
        this.this$0 = playSeekBar;
        this.$it = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[doActionDown] initProgress: " + this.this$0.getProgress() + ", currentProgress: " + this.$it;
    }
}
