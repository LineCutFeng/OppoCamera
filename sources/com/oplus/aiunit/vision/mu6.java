package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.videoeditorpage.R$layout;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorTransformUIController.kt */
/* loaded from: classes11.dex */
public final class mu6 extends Lambda implements Function0<jkd> {
    final /* synthetic */ Context $context;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mu6(Context context) {
        super(0);
        this.$context = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final jkd invoke() {
        return new jkd(this.$context, null, R$layout.videoeditor_canvas_custom_dialog_loading, 2);
    }
}
