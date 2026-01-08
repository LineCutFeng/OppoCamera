package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformVM;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorTransformVM.kt */
/* loaded from: classes11.dex */
public final class bv6 extends Lambda implements Function0<String> {
    final /* synthetic */ EditorTransformVM this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bv6(EditorTransformVM editorTransformVM) {
        super(0);
        this.this$0 = editorTransformVM;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[doTransformStartProcess] has been started, current state=" + this.this$0.e.getValue();
    }
}
