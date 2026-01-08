package com.oplus.aiunit.vision;

import com.oplus.gallery.concisephotopage.widget.behavior.PullDownParentBehavior;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoConciseContainerSection.kt */
/* loaded from: classes8.dex */
public final class jdf extends Lambda implements Function0<String> {
    final /* synthetic */ PullDownParentBehavior.State $state;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jdf(PullDownParentBehavior.State state) {
        super(0);
        this.$state = state;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "[onPullDownStateChanged] state=" + this.$state;
    }
}
