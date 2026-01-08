package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.j0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ThumbLineWindowLoadingStrategy.kt */
@SourceDebugExtension({"SMAP\nThumbLineWindowLoadingStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbLineWindowLoadingStrategy.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineWindowLoadingStrategy$allClimbToState$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,847:1\n1855#2,2:848\n*S KotlinDebug\n*F\n+ 1 ThumbLineWindowLoadingStrategy.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineWindowLoadingStrategy$allClimbToState$2\n*L\n529#1:848,2\n*E\n"})
/* loaded from: classes9.dex */
public final class m0 extends Lambda implements Function0<Unit> {
    final /* synthetic */ j0.c $climberDecider;
    final /* synthetic */ List<Integer> $climbers;
    final /* synthetic */ j0 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m0(List<Integer> list, j0 j0Var, j0.c cVar) {
        super(0);
        this.$climbers = list;
        this.this$0 = j0Var;
        this.$climberDecider = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        j0 j0Var = this.this$0;
        j0.c cVar = this.$climberDecider;
        for (Number number : this.$climbers) {
            int intValue = number.intValue();
            j0Var.r(intValue, cVar.a(intValue - j0Var.d.b));
        }
    }
}
