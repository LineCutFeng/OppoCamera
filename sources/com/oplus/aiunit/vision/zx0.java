package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AnimationListener.kt */
@SourceDebugExtension({"SMAP\nAnimationListener.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimationListener.kt\ncom/oplus/gallery/foundation/ui/animationcontrol/AnimationListenerKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,144:1\n1855#2,2:145\n*S KotlinDebug\n*F\n+ 1 AnimationListener.kt\ncom/oplus/gallery/foundation/ui/animationcontrol/AnimationListenerKt\n*L\n142#1:145,2\n*E\n"})
/* loaded from: classes9.dex */
public final class zx0 {
    public static final <T> void a(ArrayList<T> arrayList, T t) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        synchronized (arrayList) {
            arrayList.add(t);
        }
    }

    public static final <T> void b(ArrayList<T> arrayList, Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        Intrinsics.checkNotNullParameter(function1, "applyBlock");
        synchronized (arrayList) {
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                function1.invoke(it.next());
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final <T> void c(ArrayList<T> arrayList, T t) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        synchronized (arrayList) {
            arrayList.remove(t);
        }
    }
}
