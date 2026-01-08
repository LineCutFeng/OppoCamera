package kotlin.reflect.full;

import kotlin.reflect.KType;
import kotlin.reflect.jvm.internal.impl.utils.DFS;

/* loaded from: classes4.dex */
class KClasses$$Lambda$0 implements DFS.Neighbors {
    public static final KClasses$$Lambda$0 INSTANCE = new KClasses$$Lambda$0();

    @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.Neighbors
    public Iterable getNeighbors(Object obj) {
        return KClasses.accessor$KClasses$lambda0((KType) obj);
    }
}
