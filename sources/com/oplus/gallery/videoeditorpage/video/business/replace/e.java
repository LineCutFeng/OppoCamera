package com.oplus.gallery.videoeditorpage.video.business.replace;

import androidx.lifecycle.ViewModelProvider;
import com.oplus.aiunit.vision.ch6;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorReplaceUIController.kt */
/* loaded from: classes11.dex */
public final class e extends Lambda implements Function0<EditorReplaceVM> {
    final /* synthetic */ EditorReplaceUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(EditorReplaceUIController editorReplaceUIController) {
        super(0);
        this.this$0 = editorReplaceUIController;
    }

    @Override // kotlin.jvm.functions.Function0
    public final EditorReplaceVM invoke() {
        ch6 ch6 = this.this$0.e.f;
        Intrinsics.checkNotNullExpressionValue(ch6, "getEditorEngine(...)");
        EditorReplaceUIController editorReplaceUIController = this.this$0;
        return (EditorReplaceVM) new ViewModelProvider(this.this$0, new EditorReplaceVMFactory(ch6, editorReplaceUIController.z, editorReplaceUIController.A, editorReplaceUIController.B, editorReplaceUIController.C)).get(EditorReplaceVM.class);
    }
}
