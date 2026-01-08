package com.oplus.aiunit.vision;

import java.util.function.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class w9i implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11612a;

    public /* synthetic */ w9i(int i) {
        this.f11612a = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f11612a) {
            case 0:
                if (((f7a) obj).b() == 3) {
                    return true;
                }
                return false;
            default:
                int i = so6.Q;
                if (((sl6) obj).getViewId() == so6.W) {
                    return true;
                }
                return false;
        }
    }
}
