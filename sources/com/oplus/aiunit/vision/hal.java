package com.oplus.aiunit.vision;

import android.view.View;
import androidx.core.view.WindowInsetsCompat;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: StickerManagement.kt */
/* loaded from: classes10.dex */
public final class hal extends Lambda implements Function2<View, WindowInsetsCompat, Unit> {
    final /* synthetic */ View $layout;
    final /* synthetic */ ial this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hal(ial ial, View view) {
        super(2);
        this.this$0 = ial;
        this.$layout = view;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(View view, WindowInsetsCompat windowInsetsCompat) {
        invoke(view, windowInsetsCompat);
        return Unit.INSTANCE;
    }

    public final void invoke(View view, WindowInsetsCompat windowInsetsCompat) {
        SystemBarController systemBarController = this.this$0.c;
        if (systemBarController != null) {
            this.$layout.setPadding(0, systemBarController.B(false), 0, 0);
        }
    }
}
