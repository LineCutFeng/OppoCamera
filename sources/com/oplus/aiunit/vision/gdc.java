package com.oplus.aiunit.vision;

import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.function.Function;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOStream;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class gdc implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4539a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gdc(Object obj, int i) {
        this.f4539a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f4539a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return ((MaterialDynamicColors) obj2).lambda$primaryFixed$105((DynamicScheme) obj);
            default:
                return IOStream.z0((IOFunction) obj2, obj);
        }
    }
}
