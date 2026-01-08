package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import java.util.HashSet;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class ldc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6718a;

    public /* synthetic */ ldc(int i) {
        this.f6718a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f6718a) {
            case 0:
                return ((DynamicScheme) obj).neutralPalette;
            default:
                String str = (String) obj;
                String[] strArr = zb0.F;
                return new HashSet();
        }
    }
}
