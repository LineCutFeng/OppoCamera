package com.oplus.aiunit.vision;

import androidx.lifecycle.LifecycleOwner;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.bean.LightType;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.processing.AiLightingCapsuleStateView;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.statemachine.State;
import com.oplus.gallery.photoeditor.editingvvm.ailighting.ui.AiLightingSectionViewBinding;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: AiLightingSectionViewBinding.kt */
/* loaded from: classes10.dex */
public final class s70 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    final /* synthetic */ AiLightingSectionViewBinding this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s70(AiLightingSectionViewBinding aiLightingSectionViewBinding, LifecycleOwner lifecycleOwner) {
        super(1);
        this.this$0 = aiLightingSectionViewBinding;
        this.$lifecycleOwner = lifecycleOwner;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue()) {
            AiLightingCapsuleStateView aiLightingCapsuleStateView = this.this$0.l;
            if (aiLightingCapsuleStateView != null) {
                aiLightingCapsuleStateView.k();
            }
            AiLightingSectionViewBinding aiLightingSectionViewBinding = this.this$0;
            State state = State.STATE_ANALYZE;
            LightType lightType = LightType.BASIC;
            AiLightingCapsuleStateView aiLightingCapsuleStateView2 = aiLightingSectionViewBinding.l;
            if (aiLightingCapsuleStateView2 != null) {
                aiLightingCapsuleStateView2.m(state, lightType);
            }
            this.this$0.o.removeObservers(this.$lifecycleOwner);
        }
    }
}
