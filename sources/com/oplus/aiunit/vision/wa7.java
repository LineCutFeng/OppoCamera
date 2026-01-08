package com.oplus.aiunit.vision;

import androidx.core.util.Pools;
import com.oplus.gallery.cobox.systems.rendering.TraverseOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: EntityDepthTraversal.kt */
@SourceDebugExtension({"SMAP\nEntityDepthTraversal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntityDepthTraversal.kt\ncom/oplus/gallery/cobox/systems/rendering/EntityDepthTraversal\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,227:1\n1855#2,2:228\n1855#2,2:230\n1855#2,2:232\n*S KotlinDebug\n*F\n+ 1 EntityDepthTraversal.kt\ncom/oplus/gallery/cobox/systems/rendering/EntityDepthTraversal\n*L\n96#1:228,2\n126#1:230,2\n137#1:232,2\n*E\n"})
/* loaded from: classes8.dex */
public final class wa7 {

    /* renamed from: a  reason: collision with root package name */
    public final Pools.SynchronizedPool<a> f11617a = new Pools.SynchronizedPool<>(100);
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public qa7 d;

    /* compiled from: EntityDepthTraversal.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public String f11618a;
        public int b;

        public a() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f11618a, aVar.f11618a) && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (this.f11618a.hashCode() * 31);
        }

        public final String toString() {
            String str = this.f11618a;
            int i = this.b;
            return "EntitySortingNode(entityName=" + str + ", entityDepth=" + i + ")";
        }

        public a(int i) {
            Intrinsics.checkNotNullParameter("", "entityName");
            this.f11618a = "";
            this.b = 0;
        }
    }

    /* compiled from: EntityDepthTraversal.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11619a;

        static {
            int[] iArr = new int[TraverseOrder.values().length];
            try {
                iArr[TraverseOrder.ASC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TraverseOrder.DESC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f11619a = iArr;
        }
    }

    /* compiled from: EntityDepthTraversal.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function1<a, Boolean> {
        final /* synthetic */ Ref.IntRef $movingDepth;
        final /* synthetic */ wa7 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(wa7 wa7, Ref.IntRef intRef) {
            super(1);
            this.this$0 = wa7;
            this.$movingDepth = intRef;
        }

        public final Boolean invoke(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "node");
            int i = aVar.b;
            boolean z = false;
            if (i == -1) {
                wa7 wa7 = this.this$0;
                wa7.getClass();
                try {
                    Pools.SynchronizedPool<a> synchronizedPool = wa7.f11617a;
                    Intrinsics.checkNotNullParameter("", "<set-?>");
                    aVar.f11618a = "";
                    aVar.b = 0;
                    synchronizedPool.release(aVar);
                } catch (IllegalStateException unused) {
                }
            } else {
                if (i == this.$movingDepth.element) {
                    this.this$0.c.add(aVar);
                }
                return Boolean.valueOf(z);
            }
            z = true;
            return Boolean.valueOf(z);
        }
    }

    public final void a(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            try {
                Pools.SynchronizedPool<a> synchronizedPool = this.f11617a;
                aVar.getClass();
                Intrinsics.checkNotNullParameter("", "<set-?>");
                aVar.f11618a = "";
                aVar.b = 0;
                synchronizedPool.release(aVar);
            } catch (IllegalStateException unused) {
            }
            it.remove();
        }
    }

    public final void b(Set<? extends ra7> set, TraverseOrder traverseOrder, Function1<? super ra7, Integer> function1, Function2<? super ra7, ? super Integer, Unit> function2) {
        if (this.d != null) {
            ArrayList arrayList = this.b;
            a(arrayList);
            for (ra7 ra7 : set) {
                a acquire = this.f11617a.acquire();
                if (acquire == null) {
                    acquire = new a(0);
                }
                String name = ra7.getName();
                Intrinsics.checkNotNullParameter(name, "<set-?>");
                acquire.f11618a = name;
                acquire.b = function1.invoke(ra7).intValue();
                arrayList.add(acquire);
            }
            ArrayList arrayList2 = this.c;
            a(arrayList2);
            Ref.IntRef intRef = new Ref.IntRef();
            while (!arrayList.isEmpty()) {
                arrayList.removeIf(new zyj(new c(this, intRef), 1));
                intRef.element++;
            }
            int i = b.f11619a[traverseOrder.ordinal()];
            if (i == 1) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    a aVar = (a) it.next();
                    if (aVar.b >= 0) {
                        qa7 qa7 = this.d;
                        if (qa7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("entityMgr");
                            qa7 = null;
                        }
                        x44 x44 = qa7.get(aVar.f11618a);
                        if (x44 != null) {
                            function2.invoke(x44, Integer.valueOf(aVar.b));
                        }
                    }
                }
            } else if (i == 2) {
                CollectionsKt.reverse(arrayList2);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    a aVar2 = (a) it2.next();
                    if (aVar2.b >= 0) {
                        qa7 qa72 = this.d;
                        if (qa72 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("entityMgr");
                            qa72 = null;
                        }
                        x44 x442 = qa72.get(aVar2.f11618a);
                        if (x442 != null) {
                            function2.invoke(x442, Integer.valueOf(aVar2.b));
                        }
                    }
                }
            }
        } else {
            throw new IllegalStateException("Should specify Entities of ECS before invoking this entity sorting method");
        }
    }
}
