package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.vg4;
import com.oplus.gallery.cobox.solutions.SolutionType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: CollageSolutionTypeViewBinder.kt */
/* loaded from: classes8.dex */
public final class ug4 extends Lambda implements Function1<SolutionType, Unit> {
    final /* synthetic */ vg4 $solutionTypeViewModel;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ug4(vg4 vg4) {
        super(1);
        this.$solutionTypeViewModel = vg4;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SolutionType solutionType) {
        invoke(solutionType);
        return Unit.INSTANCE;
    }

    public final void invoke(SolutionType solutionType) {
        Intrinsics.checkNotNullParameter(solutionType, "it");
        vg4 vg4 = this.$solutionTypeViewModel;
        vg4.getClass();
        Intrinsics.checkNotNullParameter(solutionType, "solutionType");
        kg8.i("SolutionTypeViewModel", new wg4(solutionType), 2);
        vg4.b.setValue(solutionType);
        MutableStateFlow<List<vg4.a>> mutableStateFlow = vg4.c;
        List<vg4.a> value = mutableStateFlow.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
        for (vg4.a aVar : value) {
            SolutionType solutionType2 = aVar.f11244a;
            boolean z = solutionType2 == solutionType;
            Intrinsics.checkNotNullParameter(solutionType2, "solutionType");
            arrayList.add(new vg4.a(solutionType2, aVar.b, z));
        }
        mutableStateFlow.setValue(arrayList);
    }
}
