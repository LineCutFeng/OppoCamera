package com.oplus.aiunit.vision;

import android.graphics.Color;
import com.google.common.collect.ImmutableSet;
import java.util.Collection;
import java.util.List;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class l4d implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6612a;

    public /* synthetic */ l4d(int i) {
        this.f6612a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f6612a) {
            case 0:
                return ImmutableSet.copyOf((Collection) ((List) obj));
            default:
                return Integer.valueOf(Color.parseColor((String) obj));
        }
    }
}
