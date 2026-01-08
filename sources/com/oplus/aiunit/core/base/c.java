package com.oplus.aiunit.core.base;

import com.oplus.aiunit.core.callback.DetectStateCallback;
import com.oplus.aiunit.core.data.AIConfig;
import java.util.function.Consumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class c implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AIConfig f1622a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    public /* synthetic */ c(AIConfig aIConfig, int i, String str) {
        this.f1622a = aIConfig;
        this.b = i;
        this.c = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((DetectStateCallback) obj).onOneFail(this.f1622a, this.b, this.c);
    }
}
