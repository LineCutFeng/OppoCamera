package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import java.util.Map;
import java.util.function.Function;
import org.apache.commons.codec.language.bm.Rule;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class agc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1922a;

    public /* synthetic */ agc(int i) {
        this.f1922a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f1922a) {
            case 0:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                return ((String) entry.getKey()) + "=" + ((String) entry.getValue());
            default:
                return Rule.lambda$parseRules$4((String) obj);
        }
    }
}
