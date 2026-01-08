package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import java.util.List;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class sec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9874a;

    public /* synthetic */ sec(int i) {
        this.f9874a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f9874a) {
            case 0:
                return ((DynamicScheme) obj).neutralPalette;
            case 1:
                return ((DynamicScheme) obj).neutralPalette;
            default:
                return ((List) obj).stream();
        }
    }
}
