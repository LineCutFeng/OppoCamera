package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.gstartup.task.ExecutePriority;
import com.oplus.gallery.foundation.gstartup.task.ThreadPriority;
import com.oplus.gallery.framework.abilities.search.SearchAbilityImpl;

/* compiled from: SearchAbilityImpl.kt */
/* loaded from: classes9.dex */
public final class uhj extends ssl {
    public final /* synthetic */ SearchAbilityImpl n;
    public final /* synthetic */ long o;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uhj(SearchAbilityImpl searchAbilityImpl, long j, ThreadPriority threadPriority, ExecutePriority executePriority) {
        super("Search.SearchAbilityImpl", threadPriority, executePriority, null, null, 24);
        this.n = searchAbilityImpl;
        this.o = j;
    }

    @Override // com.oplus.aiunit.vision.ssl
    public final void h() {
        this.n.q1(this.o);
    }
}
