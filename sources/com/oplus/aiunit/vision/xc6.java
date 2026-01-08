package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.R$color;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorAiIDPhotoUIController.kt */
/* loaded from: classes10.dex */
public final class xc6 extends Lambda implements Function0<Integer> {
    final /* synthetic */ uc6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xc6(uc6 uc6) {
        super(0);
        this.this$0 = uc6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Integer invoke() {
        Context context = this.this$0.c;
        if (context == null && (context = zt4.f13129a) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return Integer.valueOf(context.getResources().getColor(R$color.base_editor_menu_item_text_color_disable, null));
    }
}
