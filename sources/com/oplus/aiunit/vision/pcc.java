package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import java.nio.file.Path;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class pcc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8430a;

    public /* synthetic */ pcc(int i) {
        this.f8430a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f8430a) {
            case 0:
                return ((DynamicScheme) obj).primaryPalette;
            case 1:
                return ((DynamicScheme) obj).neutralPalette;
            case 2:
                return ((DynamicScheme) obj).neutralPalette;
            default:
                return ((Path) obj).toFile();
        }
    }
}
