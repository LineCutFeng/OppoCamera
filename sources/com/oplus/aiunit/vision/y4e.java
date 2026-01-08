package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.framework.abilities.editing.sink.f;
import com.oplus.gallery.photoeditor.editingvvm.olive.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveVM.kt */
/* loaded from: classes10.dex */
public final class y4e extends Lambda implements Function2<Bitmap, rba, Unit> {
    final /* synthetic */ Function2<Bitmap, rba, Unit> $coverResult;
    final /* synthetic */ long $startTime;
    final /* synthetic */ h this$0;

    /* compiled from: OliveVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ long $startTime;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap, long j) {
            super(0);
            this.$bitmap = bitmap;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[getPreviewCoverFromPipeline], bitmap wh=");
            zgl.a(this.$bitmap, sb, FileHighlighter.PARAMS_DIVIDER);
            rpb.a(this.$bitmap, sb, ", cost time=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super android.graphics.Bitmap, ? super com.oplus.aiunit.vision.rba, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y4e(h hVar, Function2<? super Bitmap, ? super rba, Unit> function2, long j) {
        super(2);
        this.this$0 = hVar;
        this.$coverResult = function2;
        this.$startTime = j;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, rba rba) {
        invoke(bitmap, rba);
        return Unit.INSTANCE;
    }

    public final void invoke(Bitmap bitmap, rba rba) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        h hVar = this.this$0;
        f fVar = hVar.n;
        if (fVar != null) {
            hVar.f9810a.b.K(fVar.c(), fVar);
            hVar.n = null;
        }
        kg8.c("OliveVM", 3, new a(bitmap, this.$startTime));
        this.$coverResult.invoke(bitmap, rba);
    }
}
