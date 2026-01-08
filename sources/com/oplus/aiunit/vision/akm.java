package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.widget.ResolutionTitleLayout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TopActionbarSection.kt */
/* loaded from: classes11.dex */
public final class akm extends Lambda implements Function0<ResolutionTitleLayout> {
    final /* synthetic */ ojm this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public akm(ojm ojm) {
        super(0);
        this.this$0 = ojm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final ResolutionTitleLayout invoke() {
        return (ResolutionTitleLayout) this.this$0.h().findViewById(R$id.ll_action_bar_adjust);
    }
}
