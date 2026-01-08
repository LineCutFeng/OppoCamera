package com.oplus.aiunit.vision;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseOliveEditingTask.kt */
/* loaded from: classes10.dex */
public final class ws1 extends Lambda implements Function0<String> {
    public static final ws1 INSTANCE = new ws1();

    public ws1() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "<obtainTask> oliveSaveData is null, return empty task list.";
    }
}
