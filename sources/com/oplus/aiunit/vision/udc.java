package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oua.util.SimpleTrace;
import java.util.Map;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class udc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10766a;

    public /* synthetic */ udc(int i) {
        this.f10766a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f10766a) {
            case 0:
                return MaterialDynamicColors.x1((DynamicScheme) obj);
            case 1:
                return GalleryOpenProvider.I((Throwable) obj);
            default:
                return SimpleTrace.TraceData.d((Map.Entry) obj);
        }
    }
}
