package com.oplus.aiunit.vision;

import androidx.annotation.RequiresApi;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ClassAllMethodFinder.kt */
@SourceDebugExtension({"SMAP\nClassAllMethodFinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassAllMethodFinder.kt\ncom/oplus/gallery/bus_lib/finders/ClassAllMethodFinder\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,39:1\n13309#2,2:40\n*S KotlinDebug\n*F\n+ 1 ClassAllMethodFinder.kt\ncom/oplus/gallery/bus_lib/finders/ClassAllMethodFinder\n*L\n32#1:40,2\n*E\n"})
/* loaded from: classes8.dex */
public final class vb3 implements oda {
    @Override // com.oplus.aiunit.vision.oda
    @RequiresApi(26)
    public final HashSet a(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "subscriber");
        HashSet hashSet = new HashSet();
        for (Class<?> cls = obj.getClass(); cls != null; cls = cls.getSuperclass()) {
            hashSet.addAll(wb3.f11629a.a(cls));
            Class<?>[] interfaces = cls.getInterfaces();
            Intrinsics.checkNotNullExpressionValue(interfaces, "getInterfaces(...)");
            for (Class<?> cls2 : interfaces) {
                wb3 wb3 = wb3.f11629a;
                Intrinsics.checkNotNull(cls2);
                hashSet.addAll(wb3.a(cls2));
            }
        }
        return hashSet;
    }
}
