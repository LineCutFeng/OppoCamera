package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.oplus.gallery.framework.abilities.scan.memories.item.TravelMemories;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class sfc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9902a;

    public /* synthetic */ sfc(int i) {
        this.f9902a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f9902a) {
            case 0:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 1:
                return ((DynamicScheme) obj).secondaryPalette;
            default:
                return TravelMemories.b((String) obj);
        }
    }
}
