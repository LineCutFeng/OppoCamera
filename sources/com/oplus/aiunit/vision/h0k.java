package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pzj;
import com.oplus.aiunit.vision.wp4;
import com.oplus.gallery.framework.abilities.editing.editor.PipelineEditMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SessionProxy.kt */
/* loaded from: classes10.dex */
public final class h0k extends Lambda implements Function1<pzj, Unit> {
    final /* synthetic */ PipelineEditMode $pipelineEditMode;

    /* compiled from: SessionProxy.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<pzj.a, Unit> {
        public static final a INSTANCE = new a();

        public a() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(pzj.a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(pzj.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "$this$preview");
            int i = wp4.b.d;
            aVar.a(new wh1(i, i));
            aVar.c(b77.a(aVar.b()));
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h0k(PipelineEditMode pipelineEditMode) {
        super(1);
        this.$pipelineEditMode = pipelineEditMode;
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
        pzj.f("editor_main_session");
        pzj.e();
        pzj.b(this.$pipelineEditMode);
        pzj.d();
        pzj.g(wp4.d.a());
        pzj.c();
        pzj.a(a.INSTANCE);
    }
}
