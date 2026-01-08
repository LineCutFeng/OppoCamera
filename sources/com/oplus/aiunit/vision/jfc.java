package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.oplus.dmp.sdk.analyzer.tokenizer.Normalizer;
import java.nio.file.Path;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class jfc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5875a;

    public /* synthetic */ jfc(int i) {
        this.f5875a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f5875a) {
            case 0:
                return MaterialDynamicColors.lambda$onSurfaceVariant$36((DynamicScheme) obj);
            case 1:
                return ((Normalizer) obj).getName();
            case 2:
                return String.valueOf((Integer) obj);
            default:
                return ((Path) obj).toFile();
        }
    }
}
