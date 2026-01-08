package com.oplus.aiunit.vision;

import java.util.function.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class iu0 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5635a;

    public /* synthetic */ iu0(int i) {
        this.f5635a = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f5635a) {
            case 0:
                if (((xt0) obj).b == 0) {
                    return true;
                }
                return false;
            default:
                if (((y9i) obj).b == 16711680) {
                    return true;
                }
                return false;
        }
    }
}
