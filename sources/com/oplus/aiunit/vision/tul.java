package com.oplus.aiunit.vision;

import java.util.Comparator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class tul implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10530a;

    public /* synthetic */ tul(int i) {
        this.f10530a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f10530a) {
            case 0:
                return ((Double) obj).compareTo((Double) obj2);
            default:
                return ((xt0) obj).compareTo((xt0) obj2);
        }
    }
}
