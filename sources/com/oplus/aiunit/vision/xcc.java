package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import java.util.Map;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class xcc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12055a;

    public /* synthetic */ xcc(int i) {
        this.f12055a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f12055a) {
            case 0:
                DynamicScheme dynamicScheme = (DynamicScheme) obj;
                return Double.valueOf(10.0d);
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                return ((String) entry.getKey()) + "=" + ((String) entry.getValue());
            default:
                return (String) ((Map.Entry) obj).getKey();
        }
    }
}
