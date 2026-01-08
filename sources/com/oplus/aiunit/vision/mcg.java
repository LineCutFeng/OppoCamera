package com.oplus.aiunit.vision;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoMenuRemoveFromLabelActionRule.kt */
@SourceDebugExtension({"SMAP\nPhotoMenuRemoveFromLabelActionRule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoMenuRemoveFromLabelActionRule.kt\ncom/oplus/gallery/photo_page/viewmodel/menucontrol/menuactionrules/PhotoMenuRemoveFromLabelActionRule$execute$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,89:1\n1#2:90\n*E\n"})
/* loaded from: classes8.dex */
public final class mcg extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
    final /* synthetic */ Function0<Unit> $onDone;
    final /* synthetic */ ncg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public mcg(ncg ncg, Function0<Unit> function0) {
        super(2);
        this.this$0 = ncg;
        this.$onDone = function0;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
        invoke(str, map);
        return Unit.INSTANCE;
    }

    public final void invoke(String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
        ncg ncg = this.this$0;
        synchronized (ncg.m) {
            ncg.l = null;
            Unit unit = Unit.INSTANCE;
        }
        this.$onDone.invoke();
    }
}
