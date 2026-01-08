package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.oua.util.SimpleTrace;
import java.util.Map;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class sdc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9855a;

    public /* synthetic */ sdc(int i) {
        this.f9855a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f9855a) {
            case 0:
                return ((DynamicScheme) obj).secondaryPalette;
            case 1:
                return ((DynamicScheme) obj).primaryPalette;
            default:
                return SimpleTrace.TraceData.e((Map.Entry) obj);
        }
    }
}
