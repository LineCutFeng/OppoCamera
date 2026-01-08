package com.oplus.aiunit.vision;

import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.IntelliFuncGuideDialogBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: IntelliFuncGuideDialogBuilder.kt */
/* loaded from: classes9.dex */
public final class b5b extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<COUIAlertDialogBuilder, Unit> $onCompleted;
    final /* synthetic */ IntelliFuncGuideDialogBuilder this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super com.coui.appcompat.dialog.COUIAlertDialogBuilder, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b5b(Function1<? super COUIAlertDialogBuilder, Unit> function1, IntelliFuncGuideDialogBuilder intelliFuncGuideDialogBuilder) {
        super(0);
        this.$onCompleted = function1;
        this.this$0 = intelliFuncGuideDialogBuilder;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        this.$onCompleted.invoke(this.this$0);
    }
}
