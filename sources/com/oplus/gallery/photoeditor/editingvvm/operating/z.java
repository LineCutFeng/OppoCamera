package com.oplus.gallery.photoeditor.editingvvm.operating;

import com.oplus.aiunit.vision.gg8;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecoverPreviewManager.kt */
/* loaded from: classes10.dex */
public final class z extends Lambda implements Function0<String> {
    final /* synthetic */ long $start;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z(long j) {
        super(0);
        this.$start = j;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return gg8.a(System.currentTimeMillis(), this.$start, new StringBuilder("[checkAndRecoverEffect]: recover all effects cost = "));
    }
}
