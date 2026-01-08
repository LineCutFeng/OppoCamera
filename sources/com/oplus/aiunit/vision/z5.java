package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection;
import com.oplus.gallery.photoeditor.editingvvm.preview.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIBestTakeSection.kt */
/* loaded from: classes10.dex */
public final class z5 implements Function1<d, Unit> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AIBestTakeSection f12843a;
    public final /* synthetic */ Function0<Unit> b;

    public z5(AIBestTakeSection aIBestTakeSection, d5 d5Var) {
        this.f12843a = aIBestTakeSection;
        this.b = d5Var;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(d dVar) {
        d dVar2 = dVar;
        Intrinsics.checkNotNullParameter(dVar2, "state");
        AIBestTakeSection aIBestTakeSection = this.f12843a;
        boolean isAtLeast = aIBestTakeSection.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED);
        vpa vpa = aIBestTakeSection.j;
        if (!isAtLeast) {
            kg8.H("AIBestTakeSection", 3, y5.INSTANCE);
            vpa.h("PreviewVM/PreviewAnimationState", this);
        } else if (Intrinsics.areEqual(dVar2, d.a.f14998a)) {
            kg8.c("AIBestTakeSection", 3, x5.INSTANCE);
            this.b.invoke();
            vpa.h("PreviewVM/PreviewAnimationState", this);
        }
        return Unit.INSTANCE;
    }
}
