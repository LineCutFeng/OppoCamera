package com.oplus.aiunit.vision;

import java.util.function.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class t9i implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10259a;

    public /* synthetic */ t9i(int i) {
        this.f10259a = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f10259a) {
            case 0:
                if (((vu0) obj).b == 1792) {
                    return true;
                }
                return false;
            default:
                if ((((Integer) obj).intValue() & 3840) > 0) {
                    return true;
                }
                return false;
        }
    }
}
