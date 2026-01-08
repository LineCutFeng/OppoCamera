package com.oplus.aiunit.core.base;

import com.oplus.aiunit.core.callback.DetectStateCallback;
import com.oplus.aiunit.core.data.AIConfig;
import java.util.function.Consumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class e implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AIConfig f1624a;

    public /* synthetic */ e(AIConfig aIConfig) {
        this.f1624a = aIConfig;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((DetectStateCallback) obj).onStart(this.f1624a);
    }
}
