package com.oplus.aiunit.core.base;

import com.oplus.aiunit.core.callback.DetectStateCallback;
import com.oplus.aiunit.core.data.AIConfig;
import java.util.function.Consumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class b implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AIConfig f1621a;

    public /* synthetic */ b(AIConfig aIConfig) {
        this.f1621a = aIConfig;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((DetectStateCallback) obj).onOneDestroy(this.f1621a);
    }
}
