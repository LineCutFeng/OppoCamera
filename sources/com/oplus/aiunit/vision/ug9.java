package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.guide.GuideDispatchRule;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: GuideEventDispatcher.kt */
/* loaded from: classes9.dex */
public final class ug9 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Pair<tg9, Function2<tg9, Function1<? super Boolean, Unit>, Unit>> $this_apply;
    final /* synthetic */ vg9 this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.Pair<com.oplus.aiunit.vision.tg9, ? extends kotlin.jvm.functions.Function2<? super com.oplus.aiunit.vision.tg9, ? super kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit>, kotlin.Unit>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ug9(vg9 vg9, Pair<tg9, ? extends Function2<? super tg9, ? super Function1<? super Boolean, Unit>, Unit>> pair) {
        super(1);
        this.this$0 = vg9;
        this.$this_apply = pair;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        vg9 vg9 = this.this$0;
        if (vg9.b != GuideDispatchRule.HandleSingleEvent || !z) {
            int indexOf = vg9.f11251a.indexOf(this.$this_apply) + 1;
            if (indexOf < this.this$0.f11251a.size()) {
                kg8.e("GuideEventDispatcher", "dispatch: continue to handle new event.", null);
                vg9 vg92 = this.this$0;
                Pair<tg9, Function2<tg9, Function1<? super Boolean, Unit>, Unit>> pair = vg92.f11251a.get(indexOf);
                Intrinsics.checkNotNullExpressionValue(pair, "get(...)");
                Pair<tg9, Function2<tg9, Function1<? super Boolean, Unit>, Unit>> pair2 = pair;
                pair2.getSecond().invoke(pair2.getFirst(), new ug9(vg92, pair2));
                return;
            }
            this.this$0.f11251a.clear();
            return;
        }
        kg8.e("GuideEventDispatcher", "dispatch: handle one event at one time.", null);
        this.this$0.f11251a.clear();
    }
}
