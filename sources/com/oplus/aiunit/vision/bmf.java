package com.oplus.aiunit.vision;

import androidx.lifecycle.Lifecycle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDataLoadingViewModel.kt */
/* loaded from: classes7.dex */
public final class bmf extends Lambda implements Function0<String> {
    final /* synthetic */ Lifecycle.Event $event;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bmf(Lifecycle.Event event) {
        super(0);
        this.$event = event;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[notifyLifeCycleChanged] new event : " + this.$event;
    }
}
