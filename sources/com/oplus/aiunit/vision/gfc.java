package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import java.nio.file.Path;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class gfc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4562a;

    public /* synthetic */ gfc(int i) {
        this.f4562a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f4562a) {
            case 0:
                return ((DynamicScheme) obj).neutralPalette;
            default:
                return ((Path) obj).toFile();
        }
    }
}
