package com.oplus.aiunit.vision;

import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.z2h;
import com.platform.usercenter.basic.core.mvvm.CoreResponse;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandle;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class y2h implements Observer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12380a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y2h(Object obj, int i) {
        this.f12380a = i;
        this.b = obj;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        int i = this.f12380a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                z2h z2h = (z2h) obj2;
                Intrinsics.checkNotNullParameter(z2h, "this$0");
                Intrinsics.checkNotNullParameter((lj5) obj, "it");
                qi8.c(z2h.b.INSTANCE, new z2h.c(z2h));
                return;
            default:
                ((BaseProtocolTokenHandle) obj2).lambda$handle$1((CoreResponse) obj);
                return;
        }
    }
}
