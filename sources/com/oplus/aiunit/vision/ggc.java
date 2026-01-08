package com.oplus.aiunit.vision;

import android.net.Uri;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.List;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class ggc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4572a;

    public /* synthetic */ ggc(int i) {
        this.f4572a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f4572a) {
            case 0:
                return MaterialDynamicColors.lambda$secondaryContainer$74((DynamicScheme) obj);
            case 1:
                return ((List) obj).stream();
            default:
                Uri[] uriArr = uwe.G;
                return lda.b("local_media.", (String) obj);
        }
    }
}
