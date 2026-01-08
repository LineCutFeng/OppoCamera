package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.HashSet;
import java.util.function.Function;
import org.apache.commons.codec.language.DaitchMokotoffSoundex;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class pdc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8443a;

    public /* synthetic */ pdc(int i) {
        this.f8443a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f8443a) {
            case 0:
                return MaterialDynamicColors.s1((DynamicScheme) obj);
            case 1:
                return MaterialDynamicColors.u0((DynamicScheme) obj);
            case 2:
                String str = (String) obj;
                String[] strArr = zb0.F;
                return new HashSet();
            default:
                return DaitchMokotoffSoundex.c((Character) obj);
        }
    }
}
