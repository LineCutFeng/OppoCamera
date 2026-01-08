package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.dmp.sdk.search.bean.v2.FileHighlighter;
import com.oplus.gallery.framework.abilities.editing.sink.IAvSink;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AihdVM.kt */
@SourceDebugExtension({"SMAP\nAihdVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AihdVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/aihd/AihdVM$execute$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,434:1\n1#2:435\n*E\n"})
/* loaded from: classes10.dex */
public final class ob0 extends Lambda implements Function4<Bitmap, Integer, Integer, Integer, Unit> {
    final /* synthetic */ long $startTime;
    final /* synthetic */ hb0 this$0;

    /* compiled from: AihdVM.kt */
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
            StringBuilder sb = new StringBuilder("[execute], effectBmpSink bitmap wh=");
            zgl.a(this.$bitmap, sb, FileHighlighter.PARAMS_DIVIDER);
            rpb.a(this.$bitmap, sb, ", cost time=");
            long j = this.$startTime;
            kg8 kg8 = kg8.f6299a;
            return wr3.a(j, sb);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ob0(hb0 hb0, long j) {
        super(4);
        this.this$0 = hb0;
        this.$startTime = j;
    }

    public final void invoke(Bitmap bitmap, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        kg8.c("AihdVM", 3, new a(bitmap, this.$startTime));
        hb0 hb0 = this.this$0;
        k8i<Bitmap> k8i = hb0.g;
        if (k8i != null) {
            k8i.a(bitmap);
        }
        fw4.a(hb0, new sb0(hb0, bitmap));
        hb0 hb02 = this.this$0;
        com.oplus.gallery.framework.abilities.editing.sink.a aVar = hb02.h;
        if (aVar != null) {
            hb02.f9810a.b.K(IAvSink.AvSinkType.BITMAP, aVar);
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap, Integer num, Integer num2, Integer num3) {
        invoke(bitmap, num.intValue(), num2.intValue(), num3.intValue());
        return Unit.INSTANCE;
    }
}
