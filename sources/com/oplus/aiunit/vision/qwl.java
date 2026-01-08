package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photo_page.ui.section.supertext.TextOcrComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TextOcrComponent.kt */
/* loaded from: classes9.dex */
public final class qwl extends Lambda implements Function0<Unit> {
    final /* synthetic */ TextOcrComponent this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qwl(TextOcrComponent textOcrComponent) {
        super(0);
        this.this$0 = textOcrComponent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        TextOcrComponent textOcrComponent = this.this$0;
        View view = textOcrComponent.b;
        if (view != null) {
            textOcrComponent.a(view);
        }
    }
}
