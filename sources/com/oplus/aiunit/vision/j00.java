package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.zz7;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiCompositionVM.kt */
/* loaded from: classes10.dex */
public final class j00 extends Lambda implements Function1<List<? extends com.oplus.gallery.framework.abilities.editing.effect.a>, Unit> {
    final /* synthetic */ sz this$0;

    /* compiled from: AiCompositionVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "init. supportedVideoEffects get filterArgs. ";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j00(sz szVar) {
        super(1);
        this.this$0 = szVar;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends com.oplus.gallery.framework.abilities.editing.effect.a> list) {
        invoke(list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<? extends com.oplus.gallery.framework.abilities.editing.effect.a> list) {
        Intrinsics.checkNotNullParameter(list, "it");
        kg8.c("AiCompositionVM", 3, a.INSTANCE);
        sz szVar = this.this$0;
        ArrayList arrayList = szVar.E;
        d08 d08 = szVar.t;
        List<zz7.b> list2 = d08.b;
        if (list2.isEmpty()) {
            zz7 zz7 = zz7.f13195a;
            List<Integer> a2 = d08.a();
            zz7.getClass();
            list2.addAll(CollectionsKt.toMutableList((Collection) zz7.a(a2, d08.f3070a)));
        }
        arrayList.addAll(list2);
        sz szVar2 = this.this$0;
        k8i<List<zz7.b>> k8i = szVar2.s;
        if (k8i != null) {
            k8i.a(szVar2.E);
        }
    }
}
