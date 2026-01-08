package com.oplus.aiunit.vision;

import java.util.function.Predicate;
import org.apache.commons.io.comparator.CompositeFileComparator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class aw6 implements Predicate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2118a;

    public /* synthetic */ aw6(int i) {
        this.f2118a = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f2118a) {
            case 0:
                if (((d6a) obj).getDuration() > 1000000) {
                    return true;
                }
                return false;
            default:
                return CompositeFileComparator.a((Integer) obj);
        }
    }
}
