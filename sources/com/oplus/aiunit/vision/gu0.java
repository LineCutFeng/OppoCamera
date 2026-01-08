package com.oplus.aiunit.vision;

import com.oplus.dmp.sdk.common.dict.DmpSdkDictManager;
import java.util.HashMap;
import java.util.function.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class gu0 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4752a;

    public /* synthetic */ gu0(int i) {
        this.f4752a = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f4752a) {
            case 0:
                if (((xt0) obj).j < 0.015f) {
                    return true;
                }
                return false;
            case 1:
                HashMap hashMap = nb7.f7519a;
                if ((((vu0) obj).b & 3840) > 0) {
                    return true;
                }
                return false;
            default:
                return DmpSdkDictManager.b((String) obj);
        }
    }
}
