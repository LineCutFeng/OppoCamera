package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.photoeditor.R$id;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: CapsuleViewControllerImpl.kt */
/* loaded from: classes10.dex */
public final class e03 extends Lambda implements Function0<Integer> {
    final /* synthetic */ c03 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e03(c03 c03) {
        super(0);
        this.this$0 = c03;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        View findViewById = this.this$0.f2605a.e().findViewById(R$id.default_preview_area);
        return Integer.valueOf((findViewById.getRight() + findViewById.getLeft()) / 2);
    }
}
