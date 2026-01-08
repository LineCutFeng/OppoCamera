package com.oplus.aiunit.vision;

import androidx.lifecycle.ViewModelProvider;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformUIController;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformVM;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformVMFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorTransformUIController.kt */
/* loaded from: classes11.dex */
public final class uu6 extends Lambda implements Function0<EditorTransformVM> {
    final /* synthetic */ ch6 $engine;
    final /* synthetic */ EditorTransformUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uu6(ch6 ch6, EditorTransformUIController editorTransformUIController) {
        super(0);
        this.$engine = ch6;
        this.this$0 = editorTransformUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final EditorTransformVM invoke() {
        ch6 ch6 = this.$engine;
        EditorTransformUIController editorTransformUIController = this.this$0;
        ipa ipa = editorTransformUIController.t;
        ksh animController = editorTransformUIController.s.getAnimController();
        Intrinsics.checkNotNullExpressionValue(animController, "getAnimController(...)");
        jge jge = this.this$0.e.g;
        Intrinsics.checkNotNullExpressionValue(jge, "getOperationSaveHelper(...)");
        return (EditorTransformVM) new ViewModelProvider(this.this$0, new EditorTransformVMFactory(ch6, ipa, animController, jge)).get(EditorTransformVM.class);
    }
}
