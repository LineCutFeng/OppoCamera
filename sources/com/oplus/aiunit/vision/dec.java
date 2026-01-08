package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.heytap.cloudkit.libsync.metadata.repository.CloudMetaDataRepository;
import java.util.List;
import java.util.function.Function;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class dec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3230a;

    public /* synthetic */ dec(int i) {
        this.f3230a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f3230a) {
            case 0:
                return MaterialDynamicColors.lambda$onSurface$32((DynamicScheme) obj);
            case 1:
                return CloudMetaDataRepository.b((String) obj);
            default:
                return ((List) obj).stream();
        }
    }
}
