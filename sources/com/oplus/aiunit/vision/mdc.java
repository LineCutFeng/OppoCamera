package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.Objects;
import java.util.function.Function;
import org.apache.commons.io.filefilter.IOFileFilter;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class mdc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7142a;

    public /* synthetic */ mdc(int i) {
        this.f7142a = i;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f7142a) {
            case 0:
                return MaterialDynamicColors.lambda$inverseSurface$38((DynamicScheme) obj);
            default:
                IOFileFilter iOFileFilter = (IOFileFilter) obj;
                Objects.requireNonNull(iOFileFilter);
                return iOFileFilter;
        }
    }
}
