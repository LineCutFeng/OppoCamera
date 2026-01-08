package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.oplus.dmp.sdk.common.dict.DictConfig;
import com.oua.util.MemoryMonitor;
import java.util.Map;
import java.util.function.Function;
import org.apache.commons.io.serialization.ValidatingObjectInputStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class bdc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2321a;

    public /* synthetic */ bdc(int i) {
        this.f2321a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f2321a) {
            case 0:
                return MaterialDynamicColors.lambda$onErrorContainer$101((DynamicScheme) obj);
            case 1:
                return ((DictConfig) obj).getDictName();
            case 2:
                return MemoryMonitor.lambda$toSummaryString$1((Map.Entry) obj);
            default:
                return ValidatingObjectInputStream.c((Class) obj);
        }
    }
}
