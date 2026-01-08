package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.oplus.andes.photos.kit.search.data.QueryResultEntry;
import com.oplus.dmp.sdk.index.IndexError;
import com.oua.util.MemoryMonitor;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class pfc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8483a;

    public /* synthetic */ pfc(int i) {
        this.f8483a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f8483a) {
            case 0:
                return MaterialDynamicColors.lambda$textSecondaryAndTertiaryInverseDisabled$159((DynamicScheme) obj);
            case 1:
                return ((DynamicScheme) obj).tertiaryPalette;
            case 2:
                return (List) ((QueryResultEntry) obj).mMediaIdEntryList.stream().sorted(new zt0()).collect(Collectors.toList());
            case 3:
                return ((IndexError.Error) obj).getErrorData();
            default:
                return MemoryMonitor.lambda$getMemoryUsage$5((Map.Entry) obj);
        }
    }
}
