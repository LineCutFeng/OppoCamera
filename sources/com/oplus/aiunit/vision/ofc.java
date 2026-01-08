package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import java.util.Map;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class ofc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8025a;

    public /* synthetic */ ofc(int i) {
        this.f8025a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f8025a) {
            case 0:
                return ((DynamicScheme) obj).neutralPalette;
            case 1:
                return ((DynamicScheme) obj).neutralPalette;
            default:
                return (String) ((Map.Entry) obj).getKey();
        }
    }
}
