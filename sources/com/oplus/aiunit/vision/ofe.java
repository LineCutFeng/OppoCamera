package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.operating.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OperatingVM.kt */
@SourceDebugExtension({"SMAP\nOperatingVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OperatingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/OperatingVM$performRedo$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2449:1\n1855#2,2:2450\n*S KotlinDebug\n*F\n+ 1 OperatingVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/OperatingVM$performRedo$1\n*L\n1763#1:2450,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ofe extends Lambda implements Function1<yde, Unit> {
    final /* synthetic */ f this$0;

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ yde $redoRecord;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(yde yde) {
            super(0);
            this.$redoRecord = yde;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "performRedo: lastRecord = " + this.$redoRecord + ". will process multi-sub-record...";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ofe(f fVar) {
        super(1);
        this.this$0 = fVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(yde yde) {
        invoke(yde);
        return Unit.INSTANCE;
    }

    public final void invoke(yde yde) {
        if (yde != null) {
            if (yde.m().size() > 1) {
                kg8.c("OperatingVM", 3, new a(yde));
                f fVar = this.this$0;
                for (yde yde2 : yde.m()) {
                    f.L(fVar, yde2, yde);
                }
            } else {
                f.L(this.this$0, yde, null);
            }
            this.this$0.f9810a.b.z();
            this.this$0.S(yde);
            this.this$0.M(yde, "performRedo");
        }
    }
}
