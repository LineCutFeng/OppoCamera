package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.ui.dialog.ui.DialogSizeForm;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: SpringFestivalWatermarkGuidePanelDialog.kt */
/* loaded from: classes8.dex */
public final class n4l extends Lambda implements Function0<String> {
    final /* synthetic */ DialogSizeForm $dialogSizeForm;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n4l(DialogSizeForm dialogSizeForm) {
        super(0);
        this.$dialogSizeForm = dialogSizeForm;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[initGuideView] dialogSizeForm=" + this.$dialogSizeForm;
    }
}
