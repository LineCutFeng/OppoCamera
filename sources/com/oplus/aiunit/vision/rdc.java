package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.HashMap;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class rdc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9383a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rdc(Object obj, int i) {
        this.f9383a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i;
        int i2 = this.f9383a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                return ((MaterialDynamicColors) obj2).lambda$error$93((DynamicScheme) obj);
            case 1:
                return ((MaterialDynamicColors) obj2).lambda$tertiaryContainer$87((DynamicScheme) obj);
            default:
                HashMap hashMap = bbi.e;
                ((bbi) obj2).getClass();
                Integer num = (Integer) bbi.g.get((String) obj);
                if (num == null) {
                    i = -1;
                } else {
                    i = num.intValue();
                }
                return Integer.valueOf(i);
        }
    }
}
