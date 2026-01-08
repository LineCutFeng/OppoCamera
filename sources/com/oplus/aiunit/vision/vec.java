package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class vec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11208a;

    public /* synthetic */ vec(int i) {
        this.f11208a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f11208a) {
            case 0:
                return ((DynamicScheme) obj).neutralVariantPalette;
            default:
                return ((DynamicScheme) obj).neutralPalette;
        }
    }
}
