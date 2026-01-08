package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class fec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4098a;

    public /* synthetic */ fec(int i) {
        this.f4098a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f4098a) {
            case 0:
                return MaterialDynamicColors.lambda$controlActivated$146((DynamicScheme) obj);
            case 1:
                return ((List) obj).stream();
            default:
                String str = (String) obj;
                Object obj2 = lf3.c;
                return new ArrayList();
        }
    }
}
