package com.oplus.gallery.photopager;

import android.content.Context;
import com.oplus.aiunit.vision.axk;
import com.oplus.aiunit.vision.bwk;
import com.oplus.aiunit.vision.dm2;
import com.oplus.aiunit.vision.n85;
import com.oplus.aiunit.vision.pxk;
import com.oplus.aiunit.vision.rxk;
import com.oplus.gallery.photopager.PhotoPager;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;

/* compiled from: SlotScratch.kt */
@SourceDebugExtension({"SMAP\nSlotScratch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotScratch.kt\ncom/oplus/gallery/photopager/SlotScratch\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,343:1\n1#2:344\n1295#3,2:345\n*S KotlinDebug\n*F\n+ 1 SlotScratch.kt\ncom/oplus/gallery/photopager/SlotScratch\n*L\n216#1:345,2\n*E\n"})
/* loaded from: classes10.dex */
public final class e implements bwk {

    /* renamed from: a  reason: collision with root package name */
    public final Context f15193a;
    public final a b;
    public final int c;
    public Function4<? super Integer, ? super d, ? super Boolean, ? super Boolean, Unit> d;
    public final LinkedList e = new LinkedList();
    public final HashSet f = new HashSet();
    public final TreeMap<Integer, d> g = new TreeMap<>();
    public final dm2 h = new dm2(this, 3);

    /* compiled from: SlotScratch.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a(dm2 dm2);

        void b(dm2 dm2);
    }

    /* compiled from: SlotScratch.kt */
    @SourceDebugExtension({"SMAP\nSlotScratch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotScratch.kt\ncom/oplus/gallery/photopager/SlotScratch$doCheckSlotHolderBindRequest$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,343:1\n1549#2:344\n1620#2,3:345\n125#3:348\n152#3,3:349\n*S KotlinDebug\n*F\n+ 1 SlotScratch.kt\ncom/oplus/gallery/photopager/SlotScratch$doCheckSlotHolderBindRequest$1\n*L\n207#1:344\n207#1:345,3\n208#1:348\n208#1:349,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ e this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(e eVar) {
            super(0);
            this.this$0 = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            HashSet hashSet = this.this$0.f;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(((axk) it.next()).k());
            }
            TreeMap<Integer, d> treeMap = this.this$0.g;
            ArrayList arrayList2 = new ArrayList(treeMap.size());
            for (Map.Entry<Integer, d> entry : treeMap.entrySet()) {
                arrayList2.add(entry.getKey().intValue() + ": " + entry.getValue().b);
            }
            return "[doCheckSlotHolderBindRequest] slotHolders=" + arrayList + ", photoSlots=" + arrayList2;
        }
    }

    /* compiled from: SlotScratch.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<axk, Boolean> {
        final /* synthetic */ e this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(e eVar) {
            super(1);
            this.this$0 = eVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:15:0x0036  */
        /* JADX WARNING: Removed duplicated region for block: B:16:0x0038  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean invoke(com.oplus.aiunit.vision.axk r6) {
            /*
                r5 = this;
                java.lang.String r0 = "slotHolder"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                com.oplus.gallery.photopager.e r5 = r5.this$0
                r5.getClass()
                com.oplus.gallery.photopager.d r0 = r6.k()
                r1 = 0
                r2 = 1
                if (r0 == 0) goto L_0x0025
                com.oplus.gallery.photopager.d r0 = r6.k()
                if (r0 == 0) goto L_0x001f
                int r0 = r0.b
                r3 = -1
                if (r0 != r3) goto L_0x001f
                r0 = r2
                goto L_0x0020
            L_0x001f:
                r0 = r1
            L_0x0020:
                if (r0 == 0) goto L_0x0023
                goto L_0x0025
            L_0x0023:
                r0 = r1
                goto L_0x0026
            L_0x0025:
                r0 = r2
            L_0x0026:
                java.util.TreeMap<java.lang.Integer, com.oplus.gallery.photopager.d> r5 = r5.g
                int r3 = r6.u()
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.Object r3 = r5.get(r3)
                if (r3 == 0) goto L_0x0038
                r3 = r2
                goto L_0x0039
            L_0x0038:
                r3 = r1
            L_0x0039:
                com.oplus.gallery.photopager.d r4 = r6.k()
                int r6 = r6.u()
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                java.lang.Object r5 = r5.get(r6)
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
                r5 = r5 ^ r2
                if (r3 == 0) goto L_0x0055
                if (r5 != 0) goto L_0x0054
                if (r0 == 0) goto L_0x0055
            L_0x0054:
                r1 = r2
            L_0x0055:
                java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photopager.e.c.invoke(com.oplus.aiunit.vision.axk):java.lang.Boolean");
        }
    }

    /* compiled from: SlotScratch.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<axk, Unit> {
        final /* synthetic */ e this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(e eVar) {
            super(1);
            this.this$0 = eVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(axk axk) {
            invoke(axk);
            return Unit.INSTANCE;
        }

        public final void invoke(axk axk) {
            Intrinsics.checkNotNullParameter(axk, "slotHolder");
            this.this$0.d("doCheckBindSlotHolderRequest", axk);
        }
    }

    /* compiled from: SlotScratch.kt */
    /* renamed from: com.oplus.gallery.photopager.e$e  reason: collision with other inner class name */
    /* loaded from: classes10.dex */
    public static final class C0977e extends Lambda implements Function1<axk, Unit> {
        final /* synthetic */ e this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0977e(e eVar) {
            super(1);
            this.this$0 = eVar;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(axk axk) {
            invoke(axk);
            return Unit.INSTANCE;
        }

        public final void invoke(axk axk) {
            Object obj;
            Intrinsics.checkNotNullParameter(axk, "slotHolder");
            e eVar = this.this$0;
            d dVar = eVar.g.get(Integer.valueOf(axk.u()));
            if (dVar != null) {
                Iterator it = eVar.f.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (Intrinsics.areEqual(((axk) obj).k(), dVar)) {
                        break;
                    }
                }
                axk axk2 = (axk) obj;
                if (axk2 != null) {
                    eVar.d("tryUnbindSlotHolderByPhotoSlot", axk2);
                }
            }
        }
    }

    public e(Context context, PhotoPager.h hVar, int i) {
        int max = Math.max(i, 16);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hVar, "scheduler");
        this.f15193a = context;
        this.b = hVar;
        this.c = max;
    }

    @Override // com.oplus.aiunit.vision.bwk
    public final void a(int i) {
        d dVar = this.g.get(Integer.valueOf(i));
        if (dVar != null) {
            dVar.n(true);
        }
    }

    @Override // com.oplus.aiunit.vision.bwk
    public final void b(int i) {
        d dVar = this.g.get(Integer.valueOf(i));
        if (dVar != null) {
            dVar.n(false);
        }
    }

    public final void c() {
        n85.b("SlotScratch", new b(this));
        for (axk axk : SequencesKt.onEach(SequencesKt.onEach(SequencesKt.filter(CollectionsKt.asSequence(this.f), new c(this)), new d(this)), new C0977e(this))) {
            d dVar = this.g.get(Integer.valueOf(axk.u()));
            if (dVar != null) {
                n85.b("SlotScratch", new pxk(dVar, axk));
                dVar.s = true;
                dVar.t = true;
                axk.A(dVar);
                Function4<? super Integer, ? super d, ? super Boolean, ? super Boolean, Unit> function4 = this.d;
                if (function4 != null) {
                    function4.invoke(Integer.valueOf(dVar.b), dVar, Boolean.valueOf(dVar.s), Boolean.valueOf(dVar.t));
                }
            }
        }
    }

    public final void d(String str, axk axk) {
        d k;
        if (axk != null && (k = axk.k()) != null) {
            n85.b("SlotScratch", new rxk(str, axk));
            axk.A(null);
            k.s = false;
            Function4<? super Integer, ? super d, ? super Boolean, ? super Boolean, Unit> function4 = this.d;
            if (function4 != null) {
                function4.invoke(Integer.valueOf(k.b), k, Boolean.valueOf(k.s), Boolean.valueOf(k.t));
            }
        }
    }
}
