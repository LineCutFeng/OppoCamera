package com.oplus.aiunit.vision;

import android.os.Messenger;
import com.oplus.gallery.concisephotopage.ui.section.masktips.activity.ConciseMaskTipsActivity;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ConciseMaskTipsActivity.kt */
/* loaded from: classes8.dex */
public final class yo4 extends Lambda implements Function0<String> {
    final /* synthetic */ Messenger $maskTipsMessenger;
    final /* synthetic */ ConciseMaskTipsActivity this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public yo4(Messenger messenger, ConciseMaskTipsActivity conciseMaskTipsActivity) {
        super(0);
        this.$maskTipsMessenger = messenger;
        this.this$0 = conciseMaskTipsActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[initData] maskTipsMessenger=" + this.$maskTipsMessenger + ", remoteMessenger=" + this.this$0.H;
    }
}
