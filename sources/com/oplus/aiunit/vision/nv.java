package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.video.business.adjust.AdjustVM;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AdjustVM.kt */
/* loaded from: classes11.dex */
public final class nv extends Lambda implements Function0<String> {
    final /* synthetic */ AdjustVM this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nv(AdjustVM adjustVM) {
        super(0);
        this.this$0 = adjustVM;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return mh5.d(this.this$0.getApplication(), R$string.videoeditor_adjust, "zh");
    }
}
