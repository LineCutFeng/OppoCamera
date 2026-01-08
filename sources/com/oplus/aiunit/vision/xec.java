package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class xec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12077a;

    public /* synthetic */ xec(int i) {
        this.f12077a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f12077a) {
            case 0:
                return ((DynamicScheme) obj).neutralPalette;
            case 1:
                return ((DynamicScheme) obj).neutralPalette;
            default:
                return lda.b("readImageFromProvider, null context, filePath: ", (String) obj);
        }
    }
}
