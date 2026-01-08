package com.oplus.aiunit.vision;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIWidgetsResolver.kt */
/* loaded from: classes7.dex */
public final class xi extends Lambda implements Function0<ExecutorService> {
    public static final xi INSTANCE = new xi();

    public xi() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final ExecutorService invoke() {
        return Executors.newSingleThreadExecutor();
    }
}
