package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.ui.section.thumblinesection.j0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ThumbLineWindowLoadingStrategy.kt */
@SourceDebugExtension({"SMAP\nThumbLineWindowLoadingStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbLineWindowLoadingStrategy.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineWindowLoadingStrategy$allFallOffToState$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,847:1\n1855#2,2:848\n*S KotlinDebug\n*F\n+ 1 ThumbLineWindowLoadingStrategy.kt\ncom/oplus/gallery/photo_page/ui/section/thumblinesection/ThumbLineWindowLoadingStrategy$allFallOffToState$2\n*L\n550#1:848,2\n*E\n"})
/* loaded from: classes9.dex */
public final class m4m extends Lambda implements Function0<Unit> {
    final /* synthetic */ List<Integer> $climbers;
    final /* synthetic */ Function1<Integer, sxk> $stateDecider;
    final /* synthetic */ j0 this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends com.oplus.aiunit.vision.sxk> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m4m(List<Integer> list, j0 j0Var, Function1<? super Integer, ? extends sxk> function1) {
        super(0);
        this.$climbers = list;
        this.this$0 = j0Var;
        this.$stateDecider = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        j0 j0Var = this.this$0;
        Function1<Integer, sxk> function1 = this.$stateDecider;
        for (Number number : this.$climbers) {
            int intValue = number.intValue();
            j0Var.s(intValue, function1.invoke(Integer.valueOf(intValue - j0Var.d.b)));
        }
    }
}
