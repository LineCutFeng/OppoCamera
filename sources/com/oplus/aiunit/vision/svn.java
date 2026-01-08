package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.watermark.file.WatermarkCode;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterVM.kt */
/* loaded from: classes10.dex */
public final class svn extends Lambda implements Function1<mp6, Unit> {
    final /* synthetic */ g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public svn(g gVar) {
        super(1);
        this.this$0 = gVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(mp6 mp6) {
        invoke(mp6);
        return Unit.INSTANCE;
    }

    public final void invoke(mp6 mp6) {
        Intrinsics.checkNotNullParameter(mp6, "it");
        g gVar = this.this$0;
        WatermarkCode watermarkCode = WatermarkCode.REMOVE_WATERMARK;
        int i = g.v0;
        gVar.q(mp6, watermarkCode);
    }
}
