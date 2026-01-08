package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import com.oplus.gallery.photopager.ParasiticLifecycle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ParasiticLifecycle.kt */
/* loaded from: classes10.dex */
public final class cte extends Lambda implements Function0<String> {
    final /* synthetic */ Lifecycle.Event $event;
    final /* synthetic */ boolean $needReuseLifecycleRegistry;
    final /* synthetic */ ParasiticLifecycle this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cte(ParasiticLifecycle parasiticLifecycle, Lifecycle.Event event, boolean z) {
        super(0);
        this.this$0 = parasiticLifecycle;
        this.$event = event;
        this.$needReuseLifecycleRegistry = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[handleLifecycleChanged] current state: " + this.this$0.c.getCurrentState() + ", incoming event: " + this.$event + ", need renew lifecycle: " + this.$needReuseLifecycleRegistry;
    }
}
