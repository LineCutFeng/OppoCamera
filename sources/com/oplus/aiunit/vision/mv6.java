package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformVM;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorTransformVM.kt */
/* loaded from: classes11.dex */
public final class mv6 extends Lambda implements Function0<String> {
    final /* synthetic */ EditorTransformVM this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mv6(EditorTransformVM editorTransformVM) {
        super(0);
        this.this$0 = editorTransformVM;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyMirrorHorizontal] currentRotationDegree=" + this.this$0.f.getValue();
    }
}
