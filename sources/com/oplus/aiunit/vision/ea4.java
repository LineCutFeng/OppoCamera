package com.oplus.aiunit.vision;

import android.content.res.Resources;
import android.graphics.RectF;
import android.net.Uri;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.vision.ea4;
import com.oplus.aiunit.vision.pa4;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.collagepage.viewmodel.input.CollageInputArgumentViewModel;
import com.oplus.gallery.collagepage.viewmodel.menu.CollageFloatMenuRepository;
import com.oplus.gallery.collagepage.viewmodel.menu.CollageFloatMenuType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: CollageFloatActionBarViewModel.kt */
@SourceDebugExtension({"SMAP\nCollageFloatActionBarViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageFloatActionBarViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/menu/CollageFloatActionBarViewModel\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,332:1\n53#2:333\n55#2:337\n50#3:334\n55#3:336\n107#4:335\n1#5:338\n*S KotlinDebug\n*F\n+ 1 CollageFloatActionBarViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/menu/CollageFloatActionBarViewModel\n*L\n82#1:333\n82#1:337\n82#1:334\n82#1:336\n82#1:335\n*E\n"})
/* loaded from: classes8.dex */
public final class ea4 {
    public static final Lazy<Long> k = LazyKt.lazy(a.INSTANCE);
    public static final RectF l = new RectF();

    /* renamed from: a  reason: collision with root package name */
    public final CollageViewModel f3596a;
    public final Function1<Integer, Integer> b;
    public final Function1<Integer, u74> c;
    public final CollageFloatMenuRepository d;
    public final Function1<Integer, b71> e;
    public final Function1<Integer, Boolean> f;
    public final Function0<Integer> g;
    public final Function1<Integer, Boolean> h;
    public c i;
    public final StateFlow<b> j;

    /* compiled from: CollageFloatActionBarViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Long> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf((long) bq4.f("collage_support_edit_max_olive_duration", 0));
        }
    }

    /* compiled from: CollageFloatActionBarViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b {
        public static final b e = new b(false, CollectionsKt.emptyList(), new RectF(), new RectF());

        /* renamed from: a  reason: collision with root package name */
        public final boolean f3597a;
        public final List<oa4> b;
        public final RectF c;
        public final RectF d;

        public b(boolean z, List<oa4> list, RectF rectF, RectF rectF2) {
            Intrinsics.checkNotNullParameter(list, "items");
            Intrinsics.checkNotNullParameter(rectF, "limitedArea");
            Intrinsics.checkNotNullParameter(rectF2, "authorViewPosition");
            this.f3597a = z;
            this.b = list;
            this.c = rectF;
            this.d = rectF2;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f3597a == (bVar = (b) obj).f3597a && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c) && Intrinsics.areEqual(this.d, bVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int a2 = ra3.a(this.b, Boolean.hashCode(this.f3597a) * 31, 31);
            return this.d.hashCode() + ((this.c.hashCode() + a2) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("FloatActionBarState(isShow=");
            sb.append(this.f3597a);
            sb.append(", items=");
            sb.append(this.b);
            sb.append(", limitedArea=");
            sb.append(this.c);
            sb.append(", authorViewPosition=");
            return ou8.a(sb, this.d, ')');
        }
    }

    /* compiled from: CollageFloatActionBarViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final RectF f3598a;
        public final RectF b;
        public final int c;
        public final boolean d;
        public final pa4 e;

        public c() {
            this(0);
        }

        public static c a(c cVar, RectF rectF, RectF rectF2, int i, boolean z, pa4 pa4, int i2) {
            if ((i2 & 1) != 0) {
                rectF = cVar.f3598a;
            }
            if ((i2 & 2) != 0) {
                rectF2 = cVar.b;
            }
            if ((i2 & 4) != 0) {
                i = cVar.c;
            }
            if ((i2 & 8) != 0) {
                z = cVar.d;
            }
            if ((i2 & 16) != 0) {
                pa4 = cVar.e;
            }
            cVar.getClass();
            Intrinsics.checkNotNullParameter(rectF, "preArea");
            Intrinsics.checkNotNullParameter(rectF2, "assetArea");
            Intrinsics.checkNotNullParameter(pa4, "downloadState");
            return new c(rectF, rectF2, i, z, pa4);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.areEqual(this.f3598a, cVar.f3598a) && Intrinsics.areEqual(this.b, cVar.b) && this.c == cVar.c && this.d == cVar.d && Intrinsics.areEqual(this.e, cVar.e)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return this.e.hashCode() + rd5.a(this.d, l65.a(this.c, (hashCode + (this.f3598a.hashCode() * 31)) * 31, 31), 31);
        }

        public final String toString() {
            return "InternalState(preArea=" + this.f3598a + ", assetArea=" + this.b + ", selectedLayoutSlot=" + this.c + ", isInReplacingPicture=" + this.d + ", downloadState=" + this.e + ')';
        }

        public c(RectF rectF, RectF rectF2, int i, boolean z, pa4 pa4) {
            Intrinsics.checkNotNullParameter(rectF, "preArea");
            Intrinsics.checkNotNullParameter(rectF2, "assetArea");
            Intrinsics.checkNotNullParameter(pa4, "downloadState");
            this.f3598a = rectF;
            this.b = rectF2;
            this.c = i;
            this.d = z;
            this.e = pa4;
        }

        public /* synthetic */ c(int i) {
            this(new RectF(), new RectF(), -1, false, new pa4.b());
        }
    }

    /* compiled from: CollageFloatActionBarViewModel.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3599a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[CollageFloatMenuType.values().length];
            try {
                iArr[CollageFloatMenuType.POP_OUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CollageFloatMenuType.REPLACE_PICTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f3599a = iArr;
            int[] iArr2 = new int[CollageInputArgumentViewModel.CollageType.values().length];
            try {
                iArr2[CollageInputArgumentViewModel.CollageType.LivePhoto.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[CollageInputArgumentViewModel.CollageType.Image.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            b = iArr2;
        }
    }

    /* compiled from: CollageFloatActionBarViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Integer $assetSlot;
        final /* synthetic */ String $cause;
        final /* synthetic */ int $layoutSlot;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i, Integer num, String str) {
            super(0);
            this.$layoutSlot = i;
            this.$assetSlot = num;
            this.$cause = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateMenuContext] layoutSlot=" + this.$layoutSlot + ", assetSlot = " + this.$assetSlot + ", cause: " + this.$cause;
        }
    }

    public ea4() {
        throw null;
    }

    public ea4(CollageViewModel collageViewModel, CollageViewModel.q.a aVar, CollageViewModel.q.b bVar, CollageViewModel.q.c cVar, CollageViewModel.q.d dVar, CollageViewModel.q.e eVar, CollageViewModel.q.f fVar) {
        CoroutineScope viewModelScope = ViewModelKt.getViewModelScope(collageViewModel);
        Resources resources = collageViewModel.getApplication().getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        CollageFloatMenuRepository collageFloatMenuRepository = new CollageFloatMenuRepository(viewModelScope, resources);
        Intrinsics.checkNotNullParameter(collageViewModel, "collageViewModel");
        Intrinsics.checkNotNullParameter(aVar, "queryUserAssetSlotByLayoutSlot");
        Intrinsics.checkNotNullParameter(bVar, "getCollageDataSource");
        Intrinsics.checkNotNullParameter(collageFloatMenuRepository, "menuRepository");
        Intrinsics.checkNotNullParameter(cVar, "getAssetFromSlot");
        Intrinsics.checkNotNullParameter(dVar, "isPopout");
        Intrinsics.checkNotNullParameter(eVar, "getPopoutLivePhotoAssetSize");
        Intrinsics.checkNotNullParameter(fVar, "isMotionPhoto");
        this.f3596a = collageViewModel;
        this.b = aVar;
        this.c = bVar;
        this.d = collageFloatMenuRepository;
        this.e = cVar;
        this.f = dVar;
        this.g = eVar;
        this.h = fVar;
        this.i = new c(0);
        this.j = FlowKt.stateIn(new Flow<b>(collageFloatMenuRepository.b, this) { // from class: com.oplus.gallery.collagepage.viewmodel.menu.CollageFloatActionBarViewModel$special$$inlined$map$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ Flow f13884a;
            public final /* synthetic */ ea4 b;

            {
                this.f13884a = r1;
                this.b = r2;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation] */
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(final FlowCollector<? super ea4.b> flowCollector, Continuation continuation) {
                final ea4 ea4 = this.b;
                Object collect = this.f13884a.collect(new FlowCollector() { // from class: com.oplus.gallery.collagepage.viewmodel.menu.CollageFloatActionBarViewModel$special$$inlined$map$1.2
                    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
                    /* JADX WARNING: Removed duplicated region for block: B:14:0x0032  */
                    /* JADX WARNING: Removed duplicated region for block: B:31:0x009c  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
                        /*
                            r10 = this;
                            boolean r0 = r12 instanceof com.oplus.gallery.collagepage.viewmodel.menu.CollageFloatActionBarViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L_0x0013
                            r0 = r12
                            com.oplus.gallery.collagepage.viewmodel.menu.CollageFloatActionBarViewModel$special$$inlined$map$1$2$1 r0 = (com.oplus.gallery.collagepage.viewmodel.menu.CollageFloatActionBarViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L_0x0013
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L_0x0018
                        L_0x0013:
                            com.oplus.gallery.collagepage.viewmodel.menu.CollageFloatActionBarViewModel$special$$inlined$map$1$2$1 r0 = new com.oplus.gallery.collagepage.viewmodel.menu.CollageFloatActionBarViewModel$special$$inlined$map$1$2$1
                            r0.<init>(r10, r12)
                        L_0x0018:
                            java.lang.Object r12 = r0.result
                            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L_0x0032
                            if (r2 != r3) goto L_0x002a
                            kotlin.ResultKt.throwOnFailure(r12)
                            goto L_0x00bd
                        L_0x002a:
                            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                            r10.<init>(r11)
                            throw r10
                        L_0x0032:
                            kotlin.ResultKt.throwOnFailure(r12)
                            java.util.List r11 = (java.util.List) r11
                            java.lang.Iterable r11 = (java.lang.Iterable) r11
                            java.util.ArrayList r12 = new java.util.ArrayList
                            r12.<init>()
                            java.util.Iterator r11 = r11.iterator()
                        L_0x0042:
                            boolean r2 = r11.hasNext()
                            if (r2 == 0) goto L_0x0059
                            java.lang.Object r2 = r11.next()
                            r4 = r2
                            com.oplus.aiunit.vision.oa4 r4 = (com.oplus.aiunit.vision.oa4) r4
                            com.oplus.aiunit.vision.qa4 r4 = r4.d
                            boolean r4 = r4.f8885a
                            if (r4 == 0) goto L_0x0042
                            r12.add(r2)
                            goto L_0x0042
                        L_0x0059:
                            com.oplus.aiunit.vision.ea4$b r11 = new com.oplus.aiunit.vision.ea4$b
                            boolean r2 = r12.isEmpty()
                            r2 = r2 ^ r3
                            r4 = 0
                            com.oplus.aiunit.vision.ea4 r5 = r1
                            if (r2 == 0) goto L_0x009d
                            com.oplus.gallery.collagepage.viewmodel.CollageViewModel r2 = r5.f3596a
                            kotlinx.coroutines.flow.MutableStateFlow<com.oplus.gallery.collagepage.viewmodel.CollageViewModel$FragmentState> r6 = r2.v
                            java.lang.Object r6 = r6.getValue()
                            com.oplus.gallery.collagepage.viewmodel.CollageViewModel$FragmentState r6 = (com.oplus.gallery.collagepage.viewmodel.CollageViewModel.FragmentState) r6
                            com.oplus.gallery.collagepage.viewmodel.CollageViewModel$FragmentState r7 = com.oplus.gallery.collagepage.viewmodel.CollageViewModel.FragmentState.DETAILS_MENU
                            r8 = 3
                            java.lang.String r9 = "CollageFloatActionBarViewModel"
                            if (r6 != r7) goto L_0x007f
                            com.oplus.aiunit.vision.la4 r2 = new com.oplus.aiunit.vision.la4
                            r2.<init>(r6)
                            com.oplus.aiunit.vision.kg8.c(r9, r8, r2)
                            goto L_0x0097
                        L_0x007f:
                            com.oplus.aiunit.vision.ae4 r2 = r2.K()
                            kotlinx.coroutines.flow.MutableStateFlow<com.oplus.aiunit.vision.ae4$a> r2 = r2.u
                            java.lang.Object r2 = r2.getValue()
                            com.oplus.aiunit.vision.ae4$a r2 = (com.oplus.aiunit.vision.ae4.a) r2
                            boolean r6 = r2 instanceof com.oplus.aiunit.vision.ae4.a.c
                            if (r6 == 0) goto L_0x0099
                            com.oplus.aiunit.vision.ma4 r6 = new com.oplus.aiunit.vision.ma4
                            r6.<init>(r2)
                            com.oplus.aiunit.vision.kg8.c(r9, r8, r6)
                        L_0x0097:
                            r2 = r4
                            goto L_0x009a
                        L_0x0099:
                            r2 = r3
                        L_0x009a:
                            if (r2 == 0) goto L_0x009d
                            r4 = r3
                        L_0x009d:
                            android.graphics.RectF r2 = new android.graphics.RectF
                            com.oplus.aiunit.vision.ea4$c r6 = r5.i
                            android.graphics.RectF r6 = r6.f3598a
                            r2.<init>(r6)
                            android.graphics.RectF r6 = new android.graphics.RectF
                            com.oplus.aiunit.vision.ea4$c r5 = r5.i
                            android.graphics.RectF r5 = r5.b
                            r6.<init>(r5)
                            r11.<init>(r4, r12, r2, r6)
                            r0.label = r3
                            kotlinx.coroutines.flow.FlowCollector r10 = r3
                            java.lang.Object r10 = r10.emit(r11, r0)
                            if (r10 != r1) goto L_0x00bd
                            return r1
                        L_0x00bd:
                            kotlin.Unit r10 = kotlin.Unit.INSTANCE
                            return r10
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.collagepage.viewmodel.menu.CollageFloatActionBarViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }, continuation);
                if (collect == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return collect;
                }
                return Unit.INSTANCE;
            }
        }, ViewModelKt.getViewModelScope(collageViewModel), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0, 0, 3, null), b.e);
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(collageViewModel), null, null, new ca4(this, null), 3, null);
        Job unused2 = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(collageViewModel), null, null, new da4(this, null), 3, null);
    }

    public final void a(String str) {
        boolean z;
        Integer num;
        b71 b71;
        u74 u74;
        qlc qlc;
        Uri uri;
        int i = this.i.c;
        Integer valueOf = Integer.valueOf(i);
        if (valueOf.intValue() > -1) {
            z = true;
        } else {
            z = false;
        }
        qyc qyc = null;
        if (!z) {
            valueOf = null;
        }
        Function1<Integer, Integer> function1 = this.b;
        if (valueOf != null) {
            num = function1.invoke(valueOf);
        } else {
            num = null;
        }
        if (num != null) {
            b71 = this.e.invoke(num);
        } else {
            b71 = null;
        }
        if (num != null) {
            u74 = this.c.invoke(num);
        } else {
            u74 = null;
        }
        if (u74 == null || (uri = u74.f10686a) == null) {
            qlc = null;
        } else {
            qlc = fwb.g(uri);
        }
        kg8.c("CollageFloatActionBarViewModel", 3, new e(i, num, str));
        if (b71 != null) {
            qyc = b71.getMetadata();
        }
        CollageViewModel collageViewModel = this.f3596a;
        na4 na4 = new na4(i, qyc, qlc, collageViewModel.M().b.getValue(), this.f.invoke(Integer.valueOf(i)).booleanValue(), this.g.invoke().intValue(), this.i.e, this.h.invoke(function1.invoke(Integer.valueOf(i))).booleanValue(), collageViewModel.A);
        CollageFloatMenuRepository collageFloatMenuRepository = this.d;
        collageFloatMenuRepository.getClass();
        Intrinsics.checkNotNullParameter(na4, "menuContext");
        collageFloatMenuRepository.f13886a.setValue(na4);
    }
}
