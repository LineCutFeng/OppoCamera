package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.common.collect.ImmutableSortedMap;
import com.oua.util.MemoryMonitor;
import java.util.TreeMap;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class mfc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7162a;

    public /* synthetic */ mfc(int i) {
        this.f7162a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f7162a) {
            case 0:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 1:
                return ((DynamicScheme) obj).primaryPalette;
            case 2:
                return ImmutableSortedMap.copyOfSorted((TreeMap) obj);
            default:
                return MemoryMonitor.lambda$checkMemoryUsage$7((String) obj);
        }
    }
}
