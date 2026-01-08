package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.List;
import java.util.function.Function;
import org.apache.commons.codec.language.bm.Rule;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class xdc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12066a;

    public /* synthetic */ xdc(int i) {
        this.f12066a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f12066a) {
            case 0:
                return MaterialDynamicColors.lambda$inversePrimary$65((DynamicScheme) obj);
            case 1:
                return MaterialDynamicColors.lambda$tertiaryFixed$132((DynamicScheme) obj);
            case 2:
                return ((List) obj).stream();
            default:
                return ((Rule.Phoneme) obj).getPhonemeText();
        }
    }
}
