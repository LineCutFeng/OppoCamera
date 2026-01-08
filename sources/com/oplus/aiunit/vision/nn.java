package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.taskmanage.task.AbsLoadTask;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AbsLoadTaskManager.kt */
/* loaded from: classes9.dex */
public final class nn extends Lambda implements Function0<String> {
    final /* synthetic */ AbsLoadTask<?> $task;
    final /* synthetic */ yca $taskOwner;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nn(yca yca, AbsLoadTask<?> absLoadTask) {
        super(0);
        this.$taskOwner = yca;
        this.$task = absLoadTask;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "submit: hasTaskOwnerRegister.not " + this.$taskOwner.getId() + ' ' + this.$taskOwner.getLifeCycleEvent() + ' ' + this.$taskOwner + ' ' + this.$task.l();
    }
}
