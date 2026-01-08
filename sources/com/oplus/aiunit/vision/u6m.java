package com.oplus.aiunit.vision;

import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ThumbnailTransitionDrawable.kt */
/* loaded from: classes9.dex */
public final class u6m extends Lambda implements Function0<CopyOnWriteArrayList<Continuation<? super Object>>> {
    public static final u6m INSTANCE = new u6m();

    public u6m() {
        super(0);
    }

    /* Return type fixed from 'java.util.concurrent.CopyOnWriteArrayList<kotlin.coroutines.Continuation<java.lang.Object>>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final CopyOnWriteArrayList<Continuation<? super Object>> invoke() {
        return new CopyOnWriteArrayList<>();
    }
}
