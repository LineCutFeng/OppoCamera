package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformUIController;
import com.oplus.gallery.videoeditorpage.widget.RuleScrollerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorTransformUIController.kt */
/* loaded from: classes11.dex */
public final class su6 extends Lambda implements Function0<RuleScrollerView> {
    final /* synthetic */ EditorTransformUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public su6(EditorTransformUIController editorTransformUIController) {
        super(0);
        this.this$0 = editorTransformUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final RuleScrollerView invoke() {
        return (RuleScrollerView) EditorTransformUIController.j0(this.this$0, R$id.transform_rotate_ruler_view);
    }
}
