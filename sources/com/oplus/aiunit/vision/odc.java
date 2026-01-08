package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.ArrayList;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class odc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7997a;

    public /* synthetic */ odc(int i) {
        this.f7997a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f7997a) {
            case 0:
                return MaterialDynamicColors.E((DynamicScheme) obj);
            case 1:
                return MaterialDynamicColors.I1((DynamicScheme) obj);
            case 2:
                String str = (String) obj;
                String[] strArr = zb0.F;
                return new ArrayList();
            default:
                return String.valueOf((Integer) obj);
        }
    }
}
