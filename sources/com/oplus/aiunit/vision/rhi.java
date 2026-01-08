package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.wp4;
import com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode;
import com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecoverPreviewManager.kt */
/* loaded from: classes10.dex */
public final class rhi extends Lambda implements Function1<pzj, Unit> {
    final /* synthetic */ RecoverPreviewManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rhi(RecoverPreviewManager recoverPreviewManager) {
        super(1);
        this.this$0 = recoverPreviewManager;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(pzj pzj) {
        invoke(pzj);
        return Unit.INSTANCE;
    }

    public final void invoke(pzj pzj) {
        Intrinsics.checkNotNullParameter(pzj, "$this$createSession");
        pzj.f("get_content_image_session");
        pzj.e();
        pzj.b((PipelineEditMode) this.this$0.b.t.getValue());
        pzj.d();
        pzj.g(wp4.d.a());
    }
}
