package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.EventListener;

/* compiled from: EventFactoryStub.kt */
/* loaded from: classes6.dex */
public final class jc7 implements EventListener.Factory {

    /* renamed from: a  reason: collision with root package name */
    public final EventListener.Factory f5831a;
    public final qx9 b;

    public jc7(EventListener.Factory factory, qx9 qx9) {
        this.f5831a = factory;
        this.b = qx9;
    }

    @Override // okhttp3.EventListener.Factory
    public final EventListener create(Call call) {
        l1a l1a;
        Intrinsics.checkNotNullParameter(call, NotificationCompat.CATEGORY_CALL);
        rl5 rl5 = null;
        qx9 qx9 = this.b;
        if (qx9 != null) {
            l1a = (l1a) qx9.b(l1a.class);
        } else {
            l1a = null;
        }
        EventListener create = this.f5831a.create(call);
        if (qx9 != null) {
            rl5 = qx9.b;
        }
        return new nc7(create, rl5, l1a);
    }
}
