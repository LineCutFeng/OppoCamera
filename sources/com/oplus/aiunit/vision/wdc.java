package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.common.collect.ImmutableBiMap;
import com.oua.util.SimpleTrace;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Map;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class wdc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f11659a;

    public /* synthetic */ wdc(int i) {
        this.f11659a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f11659a) {
            case 0:
                return ((DynamicScheme) obj).primaryPalette;
            case 1:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 2:
                return ((ImmutableBiMap.Builder) obj).buildOrThrow();
            case 3:
                String str = (String) obj;
                ArrayList arrayList = k6k.f6179a;
                return new ArrayList();
            case 4:
                return SimpleTrace.TraceData.b((Map.Entry) obj);
            default:
                return ((Path) obj).toFile();
        }
    }
}
