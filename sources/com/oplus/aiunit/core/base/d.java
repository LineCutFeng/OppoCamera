package com.oplus.aiunit.core.base;

import com.oplus.aiunit.core.callback.DetectStateCallback;
import java.util.function.Consumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class d implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f1623a;

    public /* synthetic */ d(String str) {
        this.f1623a = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((DetectStateCallback) obj).onAllDestroy(this.f1623a);
    }
}
