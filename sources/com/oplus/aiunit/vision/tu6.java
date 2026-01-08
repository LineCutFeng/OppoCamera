package com.oplus.aiunit.vision;

import com.coui.appcompat.textview.COUITextView;
import com.oplus.gallery.videoeditorpage.R$id;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformUIController;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorTransformUIController.kt */
/* loaded from: classes11.dex */
public final class tu6 extends Lambda implements Function0<COUITextView> {
    final /* synthetic */ EditorTransformUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tu6(EditorTransformUIController editorTransformUIController) {
        super(0);
        this.this$0 = editorTransformUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final COUITextView invoke() {
        return (COUITextView) EditorTransformUIController.j0(this.this$0, R$id.transform_rotation_angle);
    }
}
