package com.oplus.aiunit.vision;

import android.net.Uri;
import com.android.providers.downloads.Downloads;
import com.oplus.aiunit.vision.dg4;
import com.oplus.aiunit.vision.qc4;
import com.oplus.aiunit.vision.ua4;
import com.oplus.aiunit.vision.ulh;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: CollageViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.CollageViewModel$collectData$1$2$1", f = "CollageViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nCollageViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/CollageViewModel$collectData$1$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1369:1\n1747#2,3:1370\n1#3:1373\n*S KotlinDebug\n*F\n+ 1 CollageViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/CollageViewModel$collectData$1$2$1\n*L\n772#1:1370,3\n*E\n"})
/* loaded from: classes8.dex */
public final class ph4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<u74> $dataSources;
    final /* synthetic */ boolean $isLivePhotoCollage;
    int label;
    final /* synthetic */ CollageViewModel this$0;

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "it's illegal to replace collage slots with empty data sources!";
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ CollageViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(CollageViewModel collageViewModel) {
            super(0);
            this.this$0 = collageViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return c21.b(new StringBuilder("[collectDataSource] isReplacing = "), this.this$0.H, ", some originalUri is empty, stop replace or import");
        }
    }

    /* compiled from: CollageViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ int[] $dirtySlots;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(int[] iArr) {
            super(0);
            this.$dirtySlots = iArr;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[collectDataSource] dirtySlots = ");
            String arrays = Arrays.toString(this.$dirtySlots);
            Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
            sb.append(arrays);
            return sb.toString();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ph4(CollageViewModel collageViewModel, List<u74> list, boolean z, Continuation<? super ph4> continuation) {
        super(2, continuation);
        this.this$0 = collageViewModel;
        this.$dataSources = list;
        this.$isLivePhotoCollage = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ph4(this.this$0, this.$dataSources, this.$isLivePhotoCollage, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean z2;
        boolean z3;
        Object obj2;
        vhh vhh;
        boolean z4;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!(!this.this$0.w.isEmpty()) || !this.$dataSources.isEmpty()) {
                CollageViewModel collageViewModel = this.this$0;
                collageViewModel.H = !collageViewModel.w.isEmpty();
                List<u74> list = this.$dataSources;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (u74 u74 : list) {
                        if (Intrinsics.areEqual(u74.f10686a, Uri.EMPTY)) {
                            z = true;
                            break;
                        }
                    }
                }
                z = false;
                if (z) {
                    kg8.s("CollageViewModel", 3, null, new b(this.this$0), 4);
                    CollageViewModel collageViewModel2 = this.this$0;
                    if (collageViewModel2.H) {
                        CollageViewModel.B(collageViewModel2);
                        o84 E = this.this$0.E();
                        dg4.a aVar = dg4.a.f3255a;
                        E.c(aVar);
                        this.this$0.J().b(aVar);
                    } else {
                        o84 E2 = collageViewModel2.E();
                        ua4.g gVar = ua4.g.f10720a;
                        E2.b(gVar);
                        this.this$0.J().a(gVar);
                    }
                    return Unit.INSTANCE;
                }
                CollageViewModel collageViewModel3 = this.this$0;
                int[] z5 = CollageViewModel.z(collageViewModel3.w, this.$dataSources, collageViewModel3);
                kg8.c("CollageViewModel", 3, new c(z5));
                if (z5.length == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (!z2) {
                    if (!this.this$0.w.isEmpty()) {
                        this.this$0.L().d(z5, true);
                        ae4 K = this.this$0.K();
                        K.getClass();
                        Intrinsics.checkNotNullParameter(z5, "targetSlots");
                        ArrayList arrayList = new ArrayList(z5.length);
                        for (int i : z5) {
                            arrayList.add(K.g.invoke(Integer.valueOf(i)));
                        }
                        Iterator it = arrayList.iterator();
                        while (true) {
                            boolean hasNext = it.hasNext();
                            cwc<vhh> cwc = K.r;
                            MutableStateFlow<Set<vhh>> mutableStateFlow = K.q;
                            if (hasNext) {
                                u74 u742 = (u74) it.next();
                                Iterator<T> it2 = mutableStateFlow.getValue().iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        obj2 = null;
                                        break;
                                    }
                                    obj2 = it2.next();
                                    vhh vhh2 = (vhh) obj2;
                                    if (!Intrinsics.areEqual(u742.f10686a, vhh2.a()) || u742.b != vhh2.e()) {
                                        z4 = false;
                                        continue;
                                    } else {
                                        z4 = true;
                                        continue;
                                    }
                                    if (z4) {
                                        break;
                                    }
                                }
                                vhh vhh3 = (vhh) obj2;
                                if (vhh3 != null) {
                                    Set<vhh> value = mutableStateFlow.getValue();
                                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
                                    for (vhh vhh4 : value) {
                                        if (Intrinsics.areEqual(vhh4, vhh3)) {
                                            Intrinsics.checkNotNullParameter(vhh4, "<this>");
                                            if (vhh4 instanceof eih) {
                                                vhh = eih.f((eih) vhh4, false, 0, true, 47);
                                            } else if (vhh4 instanceof gih) {
                                                vhh = gih.f((gih) vhh4, false, 0, true, Downloads.Impl.STATUS_HTTP_DATA_ERROR);
                                            } else {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            vhh4 = t28.b(vhh);
                                        }
                                        arrayList2.add(vhh4);
                                    }
                                    mutableStateFlow.setValue(CollectionsKt.toSet(arrayList2));
                                    String uri = vhh3.a().toString();
                                    Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
                                    cwc.b(vhh3, uri);
                                }
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj3 : mutableStateFlow.getValue()) {
                                    if (((vhh) obj3).b()) {
                                        arrayList3.add(obj3);
                                    }
                                }
                                ArrayList arrayList4 = new ArrayList();
                                Iterator it3 = arrayList3.iterator();
                                while (it3.hasNext()) {
                                    Object next = it3.next();
                                    String uri2 = ((vhh) next).a().toString();
                                    Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
                                    if (cwc.a(uri2) == null) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        arrayList4.add(next);
                                    }
                                }
                                Iterator it4 = arrayList4.iterator();
                                while (it4.hasNext()) {
                                    vhh vhh5 = (vhh) it4.next();
                                    mutableStateFlow.setValue(SetsKt.minus(mutableStateFlow.getValue(), vhh5));
                                    if (vhh5 instanceof eih) {
                                        ae4.j(K, ((eih) vhh5).f, vhh5);
                                    } else if (vhh5 instanceof gih) {
                                        ae4.j(K, ((gih) vhh5).h, vhh5);
                                        ae4.j(K, ((gih) vhh5).i, vhh5);
                                    }
                                }
                            }
                        }
                    }
                    qc4 J = this.this$0.J();
                    boolean z6 = !this.this$0.H;
                    MutableStateFlow<qc4.a> mutableStateFlow2 = J.b;
                    if (!Intrinsics.areEqual(mutableStateFlow2.getValue(), qc4.a.C0410a.f8911a)) {
                        mutableStateFlow2.setValue(new qc4.a.d(System.currentTimeMillis(), z6));
                    }
                    ((ec4) J.f8910a.j.getValue()).f3631a.setValue(Boolean.TRUE);
                    CollageViewModel collageViewModel4 = this.this$0;
                    ArrayList arrayList5 = collageViewModel4.x;
                    arrayList5.clear();
                    arrayList5.addAll(collageViewModel4.w);
                    CollageViewModel collageViewModel5 = this.this$0;
                    if (!collageViewModel5.H) {
                        k84 H = collageViewModel5.H();
                        if (H.b == Long.MAX_VALUE) {
                            H.b = System.currentTimeMillis();
                        }
                    }
                }
                CollageViewModel collageViewModel6 = this.this$0;
                collageViewModel6.A = this.$isLivePhotoCollage;
                collageViewModel6.w.clear();
                this.this$0.w.addAll(this.$dataSources);
                CollageViewModel collageViewModel7 = this.this$0;
                d0l d0l = collageViewModel7.O;
                if (d0l != null) {
                    Boxing.boxBoolean(collageViewModel7.N().d(d0l, collageViewModel7.w.size()));
                }
                CollageViewModel collageViewModel8 = this.this$0;
                collageViewModel8.L().e(z5, new ulh.d(collageViewModel8.w.size()));
                return Unit.INSTANCE;
            } else if (!bi8.f2380a) {
                kg8.s("CollageViewModel", 3, null, a.INSTANCE, 4);
                CollageViewModel.B(this.this$0);
                o84 E3 = this.this$0.E();
                dg4.a aVar2 = dg4.a.f3255a;
                E3.c(aVar2);
                this.this$0.J().b(aVar2);
                return Unit.INSTANCE;
            } else {
                throw new IllegalStateException("it's illegal to replace collage slots with empty data sources!");
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ph4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
