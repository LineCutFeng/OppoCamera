package com.oplus.aiunit.vision;

import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeSection;
import com.oplus.gallery.photoeditor.widget.BestTakeChoosePopView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class m12 implements COUIDynamicAnimation.OnAnimationEndListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0 f6998a;

    public /* synthetic */ m12(AIBestTakeSection.g gVar) {
        this.f6998a = gVar;
    }

    @Override // com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.OnAnimationEndListener
    public final void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2) {
        int i = BestTakeChoosePopView.F;
        Function0 function0 = this.f6998a;
        Intrinsics.checkNotNullParameter(function0, "$endCallback");
        function0.invoke();
    }
}
