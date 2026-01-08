package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.timeline.viewmodel.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimelineViewModel.kt */
/* loaded from: classes8.dex */
public final class tgm extends Lambda implements Function0<String> {
    final /* synthetic */ String $modelType;
    final /* synthetic */ g $task;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tgm(String str, g gVar) {
        super(0);
        this.$modelType = str;
        this.$task = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "refresh modelType=" + this.$modelType + ", task.type=" + this.$task.j + ", entrace = " + this.$task.a();
    }
}
