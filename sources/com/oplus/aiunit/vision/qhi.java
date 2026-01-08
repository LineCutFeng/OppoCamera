package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecoverPreviewManager.kt */
/* loaded from: classes10.dex */
public final class qhi extends Lambda implements Function0<String> {
    final /* synthetic */ RecoverPreviewManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qhi(RecoverPreviewManager recoverPreviewManager) {
        super(0);
        this.this$0 = recoverPreviewManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return gg8.a(System.currentTimeMillis(), this.this$0.r, new StringBuilder("[closeJob] cost time : "));
    }
}
