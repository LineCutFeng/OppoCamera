package com.oplus.aiunit.vision;

import com.coui.appcompat.button.COUIButton;
import com.oplus.gallery.videoeditorpage.R$id;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TopActionbarSection.kt */
/* loaded from: classes11.dex */
public final class mjm extends Lambda implements Function0<COUIButton> {
    final /* synthetic */ ojm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mjm(ojm ojm) {
        super(0);
        this.this$0 = ojm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final COUIButton invoke() {
        return (COUIButton) this.this$0.h().findViewById(R$id.action_bar_back);
    }
}
