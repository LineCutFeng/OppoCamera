package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class jpc implements Consumer {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5990a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jpc(Object obj, int i) {
        this.f5990a = i;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f5990a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                mpc mpc = (mpc) obj2;
                Map.Entry entry = (Map.Entry) obj;
                mpc.getClass();
                entry.setValue(mpc.e1((ArrayList) entry.getValue()));
                return;
            default:
                ((List) obj2).addAll((List) obj);
                return;
        }
    }
}
