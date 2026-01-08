package com.oplus.gallery.business_lib.fileprocessor;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.oplus.aiunit.vision.mp1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseFileProcessTask.kt */
/* loaded from: classes8.dex */
public final class BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Lifecycle $lifecycle;
    final /* synthetic */ mp1 $this_autoCancelWhenOnDestroy;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1(Lifecycle lifecycle, mp1 mp1) {
        super(0);
        this.$lifecycle = lifecycle;
        this.$this_autoCancelWhenOnDestroy = mp1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Lifecycle lifecycle = this.$lifecycle;
        final mp1 mp1 = this.$this_autoCancelWhenOnDestroy;
        lifecycle.addObserver(new DefaultLifecycleObserver() { // from class: com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1.1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public final void onDestroy(LifecycleOwner lifecycleOwner) {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
                mp1.a();
                lifecycleOwner.getLifecycle().removeObserver(this);
            }
        });
    }
}
