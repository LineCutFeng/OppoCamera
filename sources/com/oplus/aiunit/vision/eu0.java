package com.oplus.aiunit.vision;

import java.util.Comparator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class eu0 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3846a;

    public /* synthetic */ eu0(int i) {
        this.f3846a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f3846a) {
            case 0:
                int i = (((xt0) obj).d > ((xt0) obj2).d ? 1 : (((xt0) obj).d == ((xt0) obj2).d ? 0 : -1));
                if (i == 0) {
                    return 0;
                }
                if (i > 0) {
                    return -1;
                }
                return 1;
            default:
                return ((ssl) obj).b.getValue() - ((ssl) obj2).b.getValue();
        }
    }
}
