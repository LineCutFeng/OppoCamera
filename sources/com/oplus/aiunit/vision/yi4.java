package com.oplus.aiunit.vision;

import com.google.common.collect.ImmutableRangeSet;
import java.util.function.Supplier;
import org.apache.commons.io.output.BrokenWriter;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class yi4 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12563a;

    public /* synthetic */ yi4(int i) {
        this.f12563a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f12563a) {
            case 0:
                return ImmutableRangeSet.builder();
            default:
                return BrokenWriter.k();
        }
    }
}
