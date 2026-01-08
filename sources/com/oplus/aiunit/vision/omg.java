package com.oplus.aiunit.vision;

import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.basebiz.transition.PhotoPageTransitionManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoPageTransitionManager.kt */
/* loaded from: classes8.dex */
public final class omg extends Lambda implements Function0<Unit> {
    final /* synthetic */ boolean $shouldCleanPageTransition;
    final /* synthetic */ PhotoPageTransitionManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public omg(boolean z, PhotoPageTransitionManager photoPageTransitionManager) {
        super(0);
        this.$shouldCleanPageTransition = z;
        this.this$0 = photoPageTransitionManager;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        if (this.$shouldCleanPageTransition) {
            this.this$0.e.m(true);
            this.this$0.e.e();
            FragmentActivity activity = this.this$0.f13477a.getActivity();
            if (activity == null) {
                return null;
            }
            activity.overridePendingTransition(0, 0);
            return Unit.INSTANCE;
        }
        this.this$0.e.m(false);
        this.this$0.e.e();
        return Unit.INSTANCE;
    }
}
