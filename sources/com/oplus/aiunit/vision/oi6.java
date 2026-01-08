package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.R$string;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorGroupPhotoState.kt */
/* loaded from: classes10.dex */
public final class oi6 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ni6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oi6(ni6 ni6) {
        super(0);
        this.this$0 = ni6;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        kim.g(R$string.picture_editor_group_photo_optimization_failed_toast);
        bj6 Y = this.this$0.Y();
        if (Y != null) {
            Y.I0();
        }
    }
}
