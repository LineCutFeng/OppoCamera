package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.olive.EditorOliveUIController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorOliveUIController.kt */
/* loaded from: classes10.dex */
public final class kn6 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $callback;
    final /* synthetic */ EditorOliveUIController this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kn6(EditorOliveUIController editorOliveUIController, Function0<Unit> function0) {
        super(0);
        this.this$0 = editorOliveUIController;
        this.$callback = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.this$0.i0 = true;
        this.$callback.invoke();
    }
}
