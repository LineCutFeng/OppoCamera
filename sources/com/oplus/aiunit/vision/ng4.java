package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.y61;
import com.oplus.gallery.cobox.solutions.SolutionType;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.collagepage.viewmodel.solution.CollageSolutionRatiosViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: CollageSolutionRatiosViewBinder.kt */
/* loaded from: classes8.dex */
public final class ng4 extends Lambda implements Function1<cg4, Unit> {
    final /* synthetic */ CollageSolutionRatiosViewModel $solutionRatiosViewModel;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ng4(CollageSolutionRatiosViewModel collageSolutionRatiosViewModel) {
        super(1);
        this.$solutionRatiosViewModel = collageSolutionRatiosViewModel;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(cg4 cg4) {
        invoke(cg4);
        return Unit.INSTANCE;
    }

    public final void invoke(cg4 cg4) {
        Intrinsics.checkNotNullParameter(cg4, "it");
        CollageSolutionRatiosViewModel collageSolutionRatiosViewModel = this.$solutionRatiosViewModel;
        collageSolutionRatiosViewModel.getClass();
        Intrinsics.checkNotNullParameter(cg4, "ratioData");
        kg8.i("CollageSolutionRatiosViewModel", new og4(cg4), 2);
        SolutionType solutionType = SolutionType.Template;
        CollageViewModel collageViewModel = collageSolutionRatiosViewModel.f13889a;
        if (solutionType == collageViewModel.M().b.getValue() && !cg4.b) {
            MutableStateFlow<List<cg4>> mutableStateFlow = collageSolutionRatiosViewModel.c;
            List<cg4> value = mutableStateFlow.getValue();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
            Iterator it = value.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                y61.a aVar = cg4.c;
                if (hasNext) {
                    cg4 cg42 = (cg4) it.next();
                    boolean areEqual = Intrinsics.areEqual(cg42.c, aVar);
                    y61.a aVar2 = cg42.c;
                    Intrinsics.checkNotNullParameter(aVar2, "aspectRatio");
                    pg4 pg4 = cg42.d;
                    Intrinsics.checkNotNullParameter(pg4, "solutionImageSize");
                    cg4 cg43 = new cg4(cg42.f2782a, areEqual, aVar2, pg4);
                    if (areEqual) {
                        collageSolutionRatiosViewModel.d.setValue(cg43);
                    }
                    arrayList.add(cg43);
                } else {
                    mutableStateFlow.setValue(arrayList);
                    Intrinsics.checkNotNullParameter(aVar, "aspectRatio");
                    collageViewModel.D.d(new wh4(aVar));
                    collageViewModel.U();
                    return;
                }
            }
        }
    }
}
