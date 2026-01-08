package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: WatermarkMasterVM.kt */
/* loaded from: classes10.dex */
public final class uun extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ g this$0;

    /* compiled from: WatermarkMasterVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isSupport;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z) {
            super(0);
            this.$isSupport = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[downloadRestrictWatermark] isSupport: " + this.$isSupport;
        }
    }

    /* compiled from: WatermarkMasterVM.kt */
    @SourceDebugExtension({"SMAP\nWatermarkMasterVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$downloadRestrictWatermark$1$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,3718:1\n1855#2,2:3719\n*S KotlinDebug\n*F\n+ 1 WatermarkMasterVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/watermarkmaster/WatermarkMasterVM$downloadRestrictWatermark$1$2\n*L\n1389#1:3719,2\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<List<pzn>, Unit> {
        final /* synthetic */ g this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(g gVar) {
            super(1);
            this.this$0 = gVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<pzn> list) {
            invoke(list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<pzn> list) {
            g gVar = this.this$0;
            gVar.p0(new jvn(gVar, gVar.O));
            g gVar2 = this.this$0;
            gVar2.t0 = true;
            gVar2.H0();
            if (list != null) {
                g gVar3 = this.this$0;
                for (pzn pzn : list) {
                    gVar3.z0(pzn.f8760a, true);
                }
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uun(g gVar) {
        super(1);
        this.this$0 = gVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        kg8.x("WatermarkMasterVM", 3, new a(z));
        this.this$0.v.destroy();
        if (z) {
            this.this$0.getClass();
            tcd.d(Boolean.TRUE, "is_restrict_watermark_downloaded");
        }
        g gVar = this.this$0;
        gVar.p0(new b(gVar));
    }
}
