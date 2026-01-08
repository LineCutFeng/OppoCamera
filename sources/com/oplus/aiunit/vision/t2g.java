package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.wp4;
import com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoLoadUtil.kt */
/* loaded from: classes10.dex */
public final class t2g extends Lambda implements Function1<pzj, Unit> {
    public static final t2g INSTANCE = new t2g();

    public t2g() {
        super(1);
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
        pzj.f("get_external_drop_picture_session");
        pzj.e();
        pzj.b(PipelineEditMode.SDR_DISPLAY_MODE);
        pzj.d();
        pzj.g(wp4.d.a());
    }
}
