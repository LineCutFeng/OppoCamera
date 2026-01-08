package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class zec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12965a;

    public /* synthetic */ zec(int i) {
        this.f12965a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f12965a) {
            case 0:
                return ((DynamicScheme) obj).primaryPalette;
            default:
                return ((DynamicScheme) obj).neutralPalette;
        }
    }
}
