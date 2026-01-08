package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TileAdapter.kt */
@SourceDebugExtension({"SMAP\nTileAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TileAdapter.kt\ncom/oplus/gallery/photopager/renderer/content/tile/TileAdapterObservable\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,177:1\n1855#2,2:178\n*S KotlinDebug\n*F\n+ 1 TileAdapter.kt\ncom/oplus/gallery/photopager/renderer/content/tile/TileAdapterObservable\n*L\n51#1:178,2\n*E\n"})
/* loaded from: classes10.dex */
public final class d7m<Observer> {

    /* renamed from: a  reason: collision with root package name */
    public final CopyOnWriteArrayList<Observer> f3147a = new CopyOnWriteArrayList<>();

    /* JADX DEBUG: Type inference failed for r0v2. Raw type applied. Possible types: Observer, ? super Observer */
    public final void a(Function1<? super Observer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "block");
        Iterator<Observer> it = this.f3147a.iterator();
        while (it.hasNext()) {
            function1.invoke((Observer) it.next());
        }
    }
}
