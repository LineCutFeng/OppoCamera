package com.oplus.aiunit.vision;

import android.net.Uri;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import com.oplus.aiunit.vision.et4;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class mec implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7150a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mec(Object obj, int i) {
        this.f7150a = i;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.f7150a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return ((MaterialDynamicColors) obj2).highestSurface((DynamicScheme) obj);
            default:
                Function1 function1 = (Function1) obj2;
                ConcurrentHashMap<Uri, et4.a> concurrentHashMap = et4.f3833a;
                Intrinsics.checkNotNullParameter(function1, "$tmp0");
                return (CopyOnWriteArraySet) function1.invoke(obj);
        }
    }
}
