package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.common.dict.DictConfig;
import java.util.function.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class mb7 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7104a;

    public /* synthetic */ mb7(int i) {
        this.f7104a = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f7104a) {
            case 0:
                if ((((Integer) obj).intValue() & 3840) > 0) {
                    return true;
                }
                return false;
            default:
                return ((DictConfig) obj).isCache();
        }
    }
}
