package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class lec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6729a;

    public /* synthetic */ lec(int i) {
        this.f6729a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f6729a) {
            case 0:
                return MaterialDynamicColors.lambda$primary$53((DynamicScheme) obj);
            case 1:
                return ((DynamicScheme) obj).secondaryPalette;
            case 2:
                return Integer.valueOf(Integer.parseInt((String) obj));
            default:
                return ((ipa) obj).F();
        }
    }
}
