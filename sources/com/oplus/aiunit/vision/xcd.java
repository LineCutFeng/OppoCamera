package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.Objects;
import java.util.function.Predicate;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes7.dex */
public final /* synthetic */ class xcd implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12056a;

    public /* synthetic */ xcd(int i) {
        this.f12056a = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f12056a) {
            case 0:
                return Objects.nonNull((add) obj);
            default:
                HashMap hashMap = nb7.f7519a;
                if (((Integer) obj).intValue() == 720896) {
                    return true;
                }
                return false;
        }
    }
}
