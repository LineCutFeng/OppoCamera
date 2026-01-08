package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.oplus.aiunit.vision.upl;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class qec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8948a;

    public /* synthetic */ qec(int i) {
        this.f8948a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f8948a) {
            case 0:
                return ((DynamicScheme) obj).neutralPalette;
            case 1:
                return ((DynamicScheme) obj).neutralPalette;
            case 2:
                return ((q0b) obj).d;
            default:
                return ((upl.a) obj).f10932a;
        }
    }
}
