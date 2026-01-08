package com.oplus.aiunit.vision;

import com.google.common.base.Function;
import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.Range;
import java.util.Collection;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class nza implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7845a;

    public /* synthetic */ nza(int i) {
        this.f7845a = i;
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        switch (this.f7845a) {
            case 0:
                return ((Range) obj).lowerBound();
            default:
                return ImmutableMultiset.copyOf((Collection) obj);
        }
    }
}
