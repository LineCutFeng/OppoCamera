package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import androidx.annotation.MainThread;
import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.pe6;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.wp4;
import com.oplus.aiunit.vision.zd6;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateType;
import com.oplus.gallery.photoeditor.editingvvm.eliminate.passerby.PasserbyState;
import com.oplus.tblplayer.monitor.ErrorCode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: EliminateSheet.kt */
@SourceDebugExtension({"SMAP\nEliminateSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/EliminateSheet\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1027:1\n29#2:1028\n81#3:1029\n1549#4:1030\n1620#4,3:1031\n766#4:1034\n857#4,2:1035\n1549#4:1037\n1620#4,3:1038\n766#4:1041\n857#4,2:1042\n1549#4:1044\n1620#4,3:1045\n1#5:1048\n*S KotlinDebug\n*F\n+ 1 EliminateSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/EliminateSheet\n*L\n280#1:1028\n280#1:1029\n684#1:1030\n684#1:1031,3\n701#1:1034\n701#1:1035,2\n701#1:1037\n701#1:1038,3\n702#1:1041\n702#1:1042,2\n702#1:1044\n702#1:1045,3\n*E\n"})
/* loaded from: classes10.dex */
public final class y27 extends ljk {
    public int A;
    public boolean B;
    public g17 G;
    public o4b H;
    public i37 r;
    public Job y;
    public Job z;
    public final Lazy s = LazyKt.lazy(h.INSTANCE);
    public final Lazy t = LazyKt.lazy(i.INSTANCE);
    public final Lazy u = LazyKt.lazy(new f(this));
    public final Lazy v = LazyKt.lazy(new d(this));
    public final Lazy w = LazyKt.lazy(new g(this));
    public v37 x = new v37(EliminateState.INITIAL, null, null, 510);
    public final c C = new c(this);
    public final k D = new k(this);
    public final Lazy E = LazyKt.lazy(new l(this));
    public EliminateType F = EliminateType.AI;

    /* compiled from: EliminateSheet.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a();

        void b(PasserbyState passerbyState, xte xte, zte zte);

        void c();
    }

    /* compiled from: EliminateSheet.kt */
    @SourceDebugExtension({"SMAP\nEliminateSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/EliminateSheet$PasserbyDetector\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1027:1\n288#2,2:1028\n1549#2:1030\n1620#2,3:1031\n766#2:1034\n857#2,2:1035\n1549#2:1037\n1620#2,3:1038\n1559#2:1041\n1590#2,4:1042\n*S KotlinDebug\n*F\n+ 1 EliminateSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/EliminateSheet$PasserbyDetector\n*L\n919#1:1028,2\n938#1:1030\n938#1:1031,3\n940#1:1034\n940#1:1035,2\n940#1:1037\n940#1:1038,3\n965#1:1041\n965#1:1042,4\n*E\n"})
    /* loaded from: classes10.dex */
    public final class b {

        /* renamed from: a  reason: collision with root package name */
        public final a f12370a;
        public Job b;
        public final String c = "EliminateSheet.PasserbyDetector";
        public final /* synthetic */ y27 d;

        /* compiled from: EliminateSheet.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.EliminateSheet$PasserbyDetector$detect$1", f = "EliminateSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ y27 this$0;
            final /* synthetic */ b this$1;

            /* compiled from: EliminateSheet.kt */
            /* renamed from: com.oplus.aiunit.vision.y27$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0574a extends Lambda implements Function0<String> {
                final /* synthetic */ int $stackIndex;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0574a(int i) {
                    super(0);
                    this.$stackIndex = i;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "detect start stackIndex:" + this.$stackIndex;
                }
            }

            /* compiled from: EliminateSheet.kt */
            /* renamed from: com.oplus.aiunit.vision.y27$b$a$b  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0575b extends Lambda implements Function0<Unit> {
                final /* synthetic */ b this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0575b(b bVar) {
                    super(0);
                    this.this$0 = bVar;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    this.this$0.f12370a.c();
                }
            }

            /* compiled from: EliminateSheet.kt */
            /* loaded from: classes10.dex */
            public static final class c extends Lambda implements Function0<String> {
                final /* synthetic */ int $stackIndex;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public c(int i) {
                    super(0);
                    this.$stackIndex = i;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "detect result from cache stackIndex:" + this.$stackIndex;
                }
            }

            /* compiled from: EliminateSheet.kt */
            /* loaded from: classes10.dex */
            public static final class d extends Lambda implements Function2<PasserbyState, xte, Unit> {
                final /* synthetic */ Job $job;
                final /* synthetic */ int $stackIndex;
                final /* synthetic */ y27 this$0;
                final /* synthetic */ b this$1;

                /* compiled from: EliminateSheet.kt */
                @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.EliminateSheet$PasserbyDetector$detect$1$4$1", f = "EliminateSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.oplus.aiunit.vision.y27$b$a$d$a  reason: collision with other inner class name */
                /* loaded from: classes10.dex */
                public static final class C0576a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ PasserbyState $errorState;
                    final /* synthetic */ Job $job;
                    final /* synthetic */ xte $passerbyInfo;
                    final /* synthetic */ int $stackIndex;
                    int label;
                    final /* synthetic */ b this$0;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0576a(b bVar, PasserbyState passerbyState, xte xte, int i, Job job, Continuation<? super C0576a> continuation) {
                        super(2, continuation);
                        this.this$0 = bVar;
                        this.$errorState = passerbyState;
                        this.$passerbyInfo = xte;
                        this.$stackIndex = i;
                        this.$job = job;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0576a(this.this$0, this.$errorState, this.$passerbyInfo, this.$stackIndex, this.$job, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            b.a(this.this$0, this.$errorState, this.$passerbyInfo, false, this.$stackIndex, this.$job);
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((C0576a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public d(y27 y27, b bVar, int i, Job job) {
                    super(2);
                    this.this$0 = y27;
                    this.this$1 = bVar;
                    this.$stackIndex = i;
                    this.$job = job;
                }

                /* Return type fixed from 'java.lang.Object' to match base method */
                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(PasserbyState passerbyState, xte xte) {
                    invoke(passerbyState, xte);
                    return Unit.INSTANCE;
                }

                public final void invoke(PasserbyState passerbyState, xte xte) {
                    Job unused = BuildersKt__Builders_commonKt.launch$default(this.this$0.e0(), u1a.b(Dispatchers.INSTANCE), null, new C0576a(this.this$1, passerbyState, xte, this.$stackIndex, this.$job, null), 2, null);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(y27 y27, b bVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = y27;
                this.this$1 = bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.this$0, this.this$1, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                xte xte;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    int b = this.this$0.c0().b();
                    kg8.i(this.this$1.c, new C0574a(b), 2);
                    this.this$0.i0(new C0575b(this.this$1));
                    Job job = (Job) ((CoroutineScope) this.L$0).getCoroutineContext().get(Job.Key);
                    Unit unit = null;
                    if (job == null) {
                        kg8.o(this.this$1.c, "detect job is null", null);
                        return Unit.INSTANCE;
                    }
                    rv2<xte, xte> d2 = this.this$0.c0().d();
                    if (d2 != null) {
                        xte = d2.c(b);
                    } else {
                        xte = null;
                    }
                    if (xte != null) {
                        b bVar = this.this$1;
                        kg8.i(bVar.c, new c(b), 2);
                        b.a(bVar, null, xte, true, b, job);
                        unit = Unit.INSTANCE;
                    }
                    if (unit == null) {
                        b bVar2 = this.this$1;
                        d dVar = new d(this.this$0, bVar2, b, job);
                        y27 y27 = bVar2.d;
                        y27.m0(b, t37.INSTANCE, new a37(job, bVar2, y27, dVar, b));
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* compiled from: EliminateSheet.kt */
        /* renamed from: com.oplus.aiunit.vision.y27$b$b  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0577b extends Lambda implements Function0<Unit> {
            final /* synthetic */ Job $job;
            final /* synthetic */ xte $passerbyInfo;
            final /* synthetic */ zte $passerbyLayers;
            final /* synthetic */ PasserbyState $passerbyState;
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0577b(Job job, b bVar, PasserbyState passerbyState, xte xte, zte zte) {
                super(0);
                this.$job = job;
                this.this$0 = bVar;
                this.$passerbyState = passerbyState;
                this.$passerbyInfo = xte;
                this.$passerbyLayers = zte;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                if (Intrinsics.areEqual(this.$job, this.this$0.b)) {
                    this.this$0.f12370a.b(this.$passerbyState, this.$passerbyInfo, this.$passerbyLayers);
                }
            }
        }

        public b(y27 y27, l.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "listener");
            this.d = y27;
            this.f12370a = aVar;
        }

        public static final void a(b bVar, PasserbyState passerbyState, xte xte, boolean z, int i, Job job) {
            Bitmap bitmap;
            Bitmap bitmap2;
            sqj sqj;
            Object obj;
            boolean z2;
            boolean z3;
            Bitmap bitmap3;
            Bitmap bitmap4;
            Throwable th;
            ArrayList arrayList;
            byte[] bArr;
            xte xte2;
            int i2;
            bVar.getClass();
            Pair pair = null;
            if (passerbyState != null) {
                kg8.o("EliminateSheet", "[handlePasserbyResult]", null);
                bVar.c(passerbyState, null, null, job);
            } else if (xte == null) {
                bVar.c(PasserbyState.ERROR_UNKNOWN, null, null, job);
            } else {
                boolean areEqual = Intrinsics.areEqual(job, bVar.b);
                y27 y27 = bVar.d;
                String str = bVar.c;
                if (areEqual) {
                    List<vkb> list = xte.b;
                    if (!list.isEmpty()) {
                        Object g = y27.c0().g();
                        if (g == null) {
                            bitmap2 = y27.w(false);
                        } else {
                            xte f = y27.c0().f();
                            if (f != null) {
                                g = Integer.valueOf(f.c);
                            }
                            Ref.IntRef intRef = new Ref.IntRef();
                            int b = y27.c0().b() - 1;
                            for (int i3 = -1; i3 < b; i3 = -1) {
                                rv2<xte, xte> d = y27.c0().d();
                                if (d != null) {
                                    xte2 = d.c(b);
                                } else {
                                    xte2 = null;
                                }
                                if (xte2 == null || !(g instanceof Integer) || (i2 = xte2.c) != ((Number) g).intValue()) {
                                    intRef.element = b + 1;
                                    break;
                                }
                                g = Integer.valueOf(i2);
                                b--;
                            }
                            kg8.i("EliminateSheet", new h37(intRef), 2);
                            g4j c = y27.c0().e().c(intRef.element);
                            if (c != null) {
                                bitmap2 = c.c;
                            } else {
                                bitmap2 = null;
                            }
                        }
                        sqj sqj2 = xte.f12262a;
                        if (bitmap2 != null) {
                            long currentTimeMillis = System.currentTimeMillis();
                            List<vkb> list2 = list;
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                            for (vkb vkb : list2) {
                                arrayList2.add(Integer.valueOf(vkb.f11305a));
                            }
                            ArrayList arrayList3 = new ArrayList();
                            for (Iterator it = list2.iterator(); it.hasNext(); it = it) {
                                Object next = it.next();
                                if (!((vkb) next).g) {
                                    arrayList3.add(next);
                                }
                            }
                            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                            Iterator it2 = arrayList3.iterator();
                            while (it2.hasNext()) {
                                arrayList4.add(Integer.valueOf(((vkb) it2.next()).f11305a));
                            }
                            if (!arrayList4.isEmpty()) {
                                byte[] bArr2 = sqj2.b;
                                Bitmap bitmap5 = sqj2.f10041a;
                                bitmap3 = j17.b(bArr2, bitmap5.getWidth(), bitmap5.getHeight(), arrayList4, true);
                            } else {
                                kg8.K(str, "parseLayerInfo no all passerby mask", null);
                                bitmap3 = null;
                            }
                            byte[] bArr3 = sqj2.b;
                            Bitmap bitmap6 = sqj2.f10041a;
                            int width = bitmap6.getWidth();
                            int height = bitmap6.getHeight();
                            Intrinsics.checkNotNullParameter(bArr3, "maskArray");
                            Intrinsics.checkNotNullParameter(arrayList2, "selectedLayers");
                            if (arrayList2.isEmpty()) {
                                arrayList = null;
                                th = null;
                                bitmap4 = bitmap3;
                                sqj = sqj2;
                            } else {
                                long currentTimeMillis2 = System.currentTimeMillis();
                                int intValue = ((Number) CollectionsKt.maxOrThrow((Iterable<Double>) arrayList2)).intValue() + 1;
                                sqj = sqj2;
                                byte[] bArr4 = new byte[intValue];
                                byte[][] bArr5 = new byte[intValue];
                                Iterator it3 = arrayList2.iterator();
                                while (it3.hasNext()) {
                                    int intValue2 = ((Number) it3.next()).intValue();
                                    bArr4[intValue2] = -1;
                                    bArr5[intValue2] = new byte[bArr3.length];
                                }
                                bitmap4 = bitmap3;
                                int i4 = 0;
                                for (int length = bArr3.length; i4 < length; length = length) {
                                    byte b2 = bArr3[i4];
                                    if (b2 < intValue && (bArr = bArr5[b2]) != null) {
                                        bArr[i4] = bArr4[b2];
                                    }
                                    i4++;
                                }
                                List<byte[]> filterNotNull = ArraysKt.filterNotNull(bArr5);
                                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(filterNotNull, 10));
                                for (byte[] bArr6 : filterNotNull) {
                                    Bitmap.Config config = Bitmap.Config.ALPHA_8;
                                    Bitmap f2 = w42.f(width, height, config);
                                    if (f2 == null) {
                                        f2 = Bitmap.createBitmap(width, height, config);
                                        Intrinsics.checkNotNullExpressionValue(f2, "createBitmap(...)");
                                    }
                                    a42.e(f2, bArr6);
                                    arrayList.add(f2);
                                }
                                StringBuilder sb = new StringBuilder("splitAlpha8Layer cost time:");
                                kg8 kg8 = kg8.f6299a;
                                th = null;
                                wy5.a(currentTimeMillis2, sb, "ms", "EliminateMaskFilter", null);
                            }
                            if (arrayList != null) {
                                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                                Iterator it4 = arrayList.iterator();
                                int i5 = 0;
                                while (true) {
                                    if (!it4.hasNext()) {
                                        kg8.i(str, new c37(currentTimeMillis), 2);
                                        pair = new Pair(bitmap4, arrayList5);
                                        break;
                                    }
                                    Object next2 = it4.next();
                                    int i6 = i5 + 1;
                                    if (i5 < 0) {
                                        CollectionsKt.throwIndexOverflow();
                                    }
                                    vkb d2 = y27.d0().d(bitmap2, (Bitmap) next2);
                                    if (d2 == null) {
                                        kg8.o(str, "parseLayerInfo extractSelectedLayer null!", null);
                                        pair = null;
                                        break;
                                    }
                                    vkb vkb2 = new vkb(0, null, false, 127);
                                    vkb2.f11305a = ((Number) arrayList2.get(i5)).intValue();
                                    vkb2.c = d2.c;
                                    vkb2.b = d2.b;
                                    vkb2.d = d2.d;
                                    vkb2.e = d2.e;
                                    vkb2.f = list.get(i5).f;
                                    vkb2.g = list.get(i5).g;
                                    arrayList5.add(vkb2);
                                    i5 = i6;
                                }
                            } else {
                                kg8.o(str, "parseLayerInfo can't split layers", th);
                                pair = null;
                            }
                        } else {
                            kg8.o(str, "parseLayerInfo currentPasserbyOriginBitmap is null!", null);
                            sqj = sqj2;
                        }
                        if (pair == null) {
                            kg8.o(str, "handlePasserbyResult parse layer info error", null);
                            bVar.c(PasserbyState.ERROR_UNKNOWN, null, null, job);
                            return;
                        }
                        Bitmap bitmap7 = (Bitmap) pair.component1();
                        List list3 = (List) pair.component2();
                        Intrinsics.checkNotNullParameter(sqj, "segmentResult");
                        Intrinsics.checkNotNullParameter(list3, "layerInfoList");
                        xte xte3 = new xte(sqj, list3, xte.c);
                        Iterator<T> it5 = list.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                obj = null;
                                break;
                            }
                            obj = it5.next();
                            RectF rectF = ((vkb) obj).e;
                            if (rectF == null || rectF.isEmpty()) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            if (!z3) {
                                break;
                            }
                        }
                        if (obj != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z || z2) {
                            y27.c0().a(i, null, xte3);
                        }
                        bVar.c(PasserbyState.DETECT_SUCCESS, xte3, new zte(bitmap7, list3, !xte3.a().isEmpty()), job);
                        return;
                    }
                }
                kg8.i(str, new b37(i, job, bVar), 2);
                if (!z) {
                    bitmap = null;
                    y27.c0().a(i, null, xte);
                } else {
                    bitmap = null;
                }
                bVar.c(PasserbyState.DETECT_SUCCESS, xte, new zte(bitmap, CollectionsKt.emptyList(), false), job);
            }
        }

        @MainThread
        public final void b() {
            kg8.i(this.c, new z27(this), 2);
            Job job = this.b;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                this.f12370a.a();
                this.b = null;
            }
            y27 y27 = this.d;
            this.b = BuildersKt__Builders_commonKt.launch$default(y27.e0(), u1a.b(Dispatchers.INSTANCE), null, new a(y27, this, null), 2, null);
        }

        public final void c(PasserbyState passerbyState, xte xte, zte zte, Job job) {
            this.d.i0(new C0577b(job, this, passerbyState, xte, zte));
        }
    }

    /* compiled from: EliminateSheet.kt */
    @SourceDebugExtension({"SMAP\nEliminateSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/EliminateSheet$_eliminateListener$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1027:1\n1#2:1028\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class c implements g17 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ y27 f12371a;

        /* compiled from: EliminateSheet.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f12372a;

            static {
                int[] iArr = new int[EliminateState.values().length];
                try {
                    iArr[EliminateState.LAYER_RECOGNIZE_START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EliminateState.FINAL_RESULT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EliminateState.ERROR_PROCESS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EliminateState.CANCELED.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EliminateState.ERROR_SERVICE_BUSY.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[EliminateState.ERROR_NETWORK_UNAVAILABLE.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[EliminateState.ERROR_LOW_MEMORY.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[EliminateState.ERROR_HIGH_TEMPERATURE.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[EliminateState.ERROR_OVERLOAD.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[EliminateState.ERROR_POWER_SAVE_MODEL.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[EliminateState.ERROR_LOW_POWER.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[EliminateState.ERROR_REACH_DAY_LIMIT.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[EliminateState.ERROR_CONTENT_NOT_SUPPORT.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                f12372a = iArr;
            }
        }

        /* compiled from: EliminateSheet.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.EliminateSheet$_eliminateListener$1$onStateChange$1", f = "EliminateSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nEliminateSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EliminateSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/EliminateSheet$_eliminateListener$1$onStateChange$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1027:1\n29#2:1028\n81#3:1029\n*S KotlinDebug\n*F\n+ 1 EliminateSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/EliminateSheet$_eliminateListener$1$onStateChange$1\n*L\n166#1:1028\n166#1:1029\n*E\n"})
        /* loaded from: classes10.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ y27 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(y27 y27, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = y27;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, continuation);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v6, types: [com.oplus.gallery.framework.app.GalleryApplication] */
            /* JADX WARN: Type inference failed for: r1v12 */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                GalleryApplication galleryApplication;
                Object obj2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    Context applicationContext = this.this$0.b.v0().getApplicationContext();
                    Throwable th = null;
                    if (applicationContext instanceof GalleryApplication) {
                        galleryApplication = (GalleryApplication) applicationContext;
                    } else {
                        galleryApplication = th;
                    }
                    if (galleryApplication != 0) {
                        obj2 = galleryApplication.a(yla.class);
                    } else {
                        obj2 = th;
                    }
                    yla yla = (yla) obj2;
                    if (yla != null) {
                        try {
                            yla.V2();
                            Unit unit = Unit.INSTANCE;
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public c(y27 y27) {
            this.f12371a = y27;
        }

        @Override // com.oplus.aiunit.vision.g17
        public final void a(v37 v37) {
            d27 a2;
            Intrinsics.checkNotNullParameter(v37, "status");
            y27 y27 = this.f12371a;
            y27.k0(v37);
            boolean z = true;
            Bitmap bitmap = null;
            switch (a.f12372a[v37.f11082a.ordinal()]) {
                case 1:
                    if (y27.F == EliminateType.PASSERBY) {
                        n9a n9a = v37.b;
                        if (n9a == null || (a2 = n9a.a()) == null || a2.g) {
                            z = false;
                        }
                        if (z) {
                            Job unused = BuildersKt__Builders_commonKt.launch$default(y27.e0(), Dispatchers.getIO(), null, new b(y27, null), 2, null);
                            return;
                        }
                        return;
                    }
                    return;
                case 2:
                    y37.l = true;
                    y37.h = (int) (System.currentTimeMillis() - y37.k);
                    if (y37.c != -1) {
                        ynm.c(kom.b, "2006025014", "2006025", null, false, a47.INSTANCE, 12);
                    }
                    Bitmap bitmap2 = v37.c;
                    if (bitmap2 == null) {
                        kg8.e("EliminateSheet", "[onEliminateSuccess] error, result is null", null);
                        return;
                    } else if (!y27.g0()) {
                        PhotoEditorView photoEditorView = y27.d;
                        if (photoEditorView != null) {
                            photoEditorView.t();
                        }
                        Job unused2 = BuildersKt__Builders_commonKt.launch$default(y27.e0(), u1a.b(Dispatchers.INSTANCE), null, new l37(y27, bitmap2, null), 2, null);
                        return;
                    } else if (!v37.f) {
                        y27.l0(bitmap2);
                        return;
                    } else {
                        return;
                    }
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                    Bitmap f0 = y27.f0();
                    if (f0 != null) {
                        if (y27.o) {
                            bitmap = f0;
                        }
                        if (bitmap != null) {
                            y27.l0(bitmap);
                            y37.l = false;
                            y37.h = (int) (System.currentTimeMillis() - y37.k);
                            if (y37.c != -1) {
                                ynm.c(kom.b, "2006025014", "2006025", null, false, a47.INSTANCE, 12);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                case 13:
                    y27.a0(y27, v37);
                    return;
                default:
                    return;
            }
        }
    }

    /* compiled from: EliminateSheet.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<u37> {
        final /* synthetic */ y27 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(y27 y27) {
            super(0);
            this.this$0 = y27;
        }

        @Override // kotlin.jvm.functions.Function0
        public final u37 invoke() {
            Context t = this.this$0.t();
            Intrinsics.checkNotNullExpressionValue(t, "access$getContext(...)");
            return new u37(t, this.this$0.g0(), ((Boolean) this.this$0.t.getValue()).booleanValue());
        }
    }

    /* compiled from: EliminateSheet.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<Unit> {
        final /* synthetic */ v37 $value;
        final /* synthetic */ y27 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(y27 y27, v37 v37) {
            super(0);
            this.this$0 = y27;
            this.$value = v37;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            g17 g17 = this.this$0.G;
            if (g17 != null) {
                g17.a(this.$value);
            }
        }
    }

    /* compiled from: EliminateSheet.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<l9a> {
        final /* synthetic */ y27 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(y27 y27) {
            super(0);
            this.this$0 = y27;
        }

        @Override // kotlin.jvm.functions.Function0
        public final l9a invoke() {
            if (this.this$0.g0()) {
                Context t = this.this$0.t();
                Intrinsics.checkNotNullExpressionValue(t, "access$getContext(...)");
                rtl rtl = this.this$0.c.h;
                Intrinsics.checkNotNullExpressionValue(rtl, "getLoader(...)");
                Intrinsics.checkNotNullParameter(rtl, "<this>");
                return new ga(t, new stl(rtl));
            }
            rtl rtl2 = this.this$0.c.h;
            Intrinsics.checkNotNullExpressionValue(rtl2, "getLoader(...)");
            return new o2c(rtl2);
        }
    }

    /* compiled from: EliminateSheet.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<lb> {
        final /* synthetic */ y27 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(y27 y27) {
            super(0);
            this.this$0 = y27;
        }

        @Override // kotlin.jvm.functions.Function0
        public final lb invoke() {
            rtl rtl = this.this$0.c.h;
            Intrinsics.checkNotNullExpressionValue(rtl, "getLoader(...)");
            Intrinsics.checkNotNullParameter(rtl, "<this>");
            return new lb(new stl(rtl));
        }
    }

    /* compiled from: EliminateSheet.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<Boolean> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_ai_eliminate", false, 4));
        }
    }

    /* compiled from: EliminateSheet.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<Boolean> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_support_passers_eliminate", false, 6));
        }
    }

    /* compiled from: EliminateSheet.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.EliminateSheet$onCreate$2", f = "EliminateSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ y27 this$0;

        /* compiled from: EliminateSheet.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ y27 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(y27 y27) {
                super(0);
                this.this$0 = y27;
            }

            /* JADX WARNING: Removed duplicated region for block: B:26:0x007c  */
            /* JADX WARNING: Removed duplicated region for block: B:27:0x008f  */
            /* JADX WARNING: Removed duplicated region for block: B:35:0x00ae  */
            /* JADX WARNING: Removed duplicated region for block: B:56:0x01df A[ORIG_RETURN, RETURN] */
            @Override // kotlin.jvm.functions.Function0
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void invoke() {
                /*
                // Method dump skipped, instructions count: 480
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.y27.j.a.invoke():void");
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(y27 y27, Continuation<? super j> continuation) {
            super(2, continuation);
            this.this$0 = y27;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                y27 y27 = this.this$0;
                a aVar = new a(y27);
                if (y27.f0() != null) {
                    aVar.invoke();
                } else {
                    if (y27.r == null) {
                        y27.r = new i37(y27, aVar);
                    }
                    y27.c.a(y27.r);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: EliminateSheet.kt */
    /* loaded from: classes10.dex */
    public static final class k implements pe6.d {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ y27 f12373a;

        /* compiled from: EliminateSheet.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ y27 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(y27 y27) {
                super(0);
                this.this$0 = y27;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                u37 c0 = this.this$0.c0();
                c0.e().e();
                rv2<qre, qre> c = c0.c();
                if (c != null) {
                    c.e();
                }
                rv2<xte, xte> d = c0.d();
                if (d != null) {
                    d.e();
                }
            }
        }

        /* compiled from: EliminateSheet.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ y27 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(y27 y27) {
                super(0);
                this.this$0 = y27;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                u37 c0 = this.this$0.c0();
                c0.e().a();
                rv2<qre, qre> c = c0.c();
                if (c != null) {
                    c.a();
                }
                rv2<xte, xte> d = c0.d();
                if (d != null) {
                    d.a();
                }
            }
        }

        public k(y27 y27) {
            this.f12373a = y27;
        }

        @Override // com.oplus.aiunit.vision.pe6.d
        public final void a() {
            y27 y27 = this.f12373a;
            Job unused = BuildersKt__Builders_commonKt.launch$default(y27.e0(), u1a.b(Dispatchers.INSTANCE), null, new m37(y27, new b(y27), null), 2, null);
        }

        @Override // com.oplus.aiunit.vision.pe6.d
        public final void b() {
            y27 y27 = this.f12373a;
            Job unused = BuildersKt__Builders_commonKt.launch$default(y27.e0(), u1a.b(Dispatchers.INSTANCE), null, new m37(y27, new a(y27), null), 2, null);
        }
    }

    /* compiled from: EliminateSheet.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<b> {
        final /* synthetic */ y27 this$0;

        /* compiled from: EliminateSheet.kt */
        /* loaded from: classes10.dex */
        public static final class a implements a {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ y27 f12374a;

            /* compiled from: EliminateSheet.kt */
            /* renamed from: com.oplus.aiunit.vision.y27$l$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0578a extends Lambda implements Function0<String> {
                public static final C0578a INSTANCE = new C0578a();

                public C0578a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "onPasserbyDetectCancel";
                }
            }

            /* compiled from: EliminateSheet.kt */
            /* loaded from: classes10.dex */
            public static final class b extends Lambda implements Function0<String> {
                final /* synthetic */ PasserbyState $passerbyState;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(PasserbyState passerbyState) {
                    super(0);
                    this.$passerbyState = passerbyState;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "onPasserbyDetectEnd, state:" + this.$passerbyState;
                }
            }

            /* compiled from: EliminateSheet.kt */
            /* loaded from: classes10.dex */
            public static final class c extends Lambda implements Function0<String> {
                public static final c INSTANCE = new c();

                public c() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "onPasserbyDetectStart";
                }
            }

            public a(y27 y27) {
                this.f12374a = y27;
            }

            @Override // com.oplus.aiunit.vision.y27.a
            public final void a() {
                kg8.i("EliminateSheet", C0578a.INSTANCE, 2);
                y27.j0(this.f12374a, PasserbyState.DETECT_CANCEL, null, null, 14);
            }

            /* JADX WARNING: Removed duplicated region for block: B:51:0x0106  */
            /* JADX WARNING: Removed duplicated region for block: B:63:0x017e  */
            /* JADX WARNING: Removed duplicated region for block: B:65:0x0197  */
            /* JADX WARNING: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
            @Override // com.oplus.aiunit.vision.y27.a
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final void b(com.oplus.gallery.photoeditor.editingvvm.eliminate.passerby.PasserbyState r13, com.oplus.aiunit.vision.xte r14, com.oplus.aiunit.vision.zte r15) {
                /*
                // Method dump skipped, instructions count: 413
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.y27.l.a.b(com.oplus.gallery.photoeditor.editingvvm.eliminate.passerby.PasserbyState, com.oplus.aiunit.vision.xte, com.oplus.aiunit.vision.zte):void");
            }

            @Override // com.oplus.aiunit.vision.y27.a
            public final void c() {
                kg8.i("EliminateSheet", c.INSTANCE, 2);
                y27 y27 = this.f12374a;
                y27.A = y27.c0().b();
                y27.j0(y27, PasserbyState.DETECT_START, null, null, 14);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(y27 y27) {
            super(0);
            this.this$0 = y27;
        }

        @Override // kotlin.jvm.functions.Function0
        public final b invoke() {
            y27 y27 = this.this$0;
            return new b(y27, new a(y27));
        }
    }

    /* compiled from: EliminateSheet.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.EliminateSheet$runOnUIThread$1", f = "EliminateSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class m extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $block;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(Function0<Unit> function0, Continuation<? super m> continuation) {
            super(2, continuation);
            this.$block = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new m(this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$block.invoke();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((m) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: EliminateSheet.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.EliminateSheet$saveInternal$1", f = "EliminateSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class n extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ zd6.b $listener;
        int label;
        final /* synthetic */ y27 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(y27 y27, zd6.b bVar, Continuation<? super n> continuation) {
            super(2, continuation);
            this.this$0 = y27;
            this.$listener = bVar;
        }

        /* access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(y27 y27, zd6.b bVar, boolean z, Bitmap bitmap, yyl yyl) {
            y27.q(bVar, z);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(this.this$0, this.$listener, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            yyl yyl;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                l9a d0 = this.this$0.d0();
                Bitmap f0 = this.this$0.f0();
                Intrinsics.checkNotNullExpressionValue(f0, "access$getPostBitmap(...)");
                Bitmap h = d0.h(f0);
                if (h != null) {
                    yyl = new yyl(h);
                } else {
                    yyl = this.this$0.g;
                }
                y27 y27 = this.this$0;
                y27.Y(yyl, new db2(y27, this.$listener));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((n) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: EliminateSheet.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.EliminateSheet$waitPanoramicSegmentDetectInfo$2$1", f = "EliminateSheet.kt", i = {}, l = {756}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ Job $it;
        final /* synthetic */ Function2<Bitmap, qre, Unit> $onResult;
        final /* synthetic */ int $stackIndex;
        int label;
        final /* synthetic */ y27 this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function2<? super android.graphics.Bitmap, ? super com.oplus.aiunit.vision.qre, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(int i, Job job, y27 y27, Function2<? super Bitmap, ? super qre, Unit> function2, Bitmap bitmap, Continuation<? super o> continuation) {
            super(2, continuation);
            this.$stackIndex = i;
            this.$it = job;
            this.this$0 = y27;
            this.$onResult = function2;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new o(this.$stackIndex, this.$it, this.this$0, this.$onResult, this.$bitmap, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            qre qre;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                d3c.a(kj1.b(obj, "waitPanoramicSegmentDetectInfo waiting detect info, index:"), this.$stackIndex, "EliminateSheet", null);
                Job job = this.$it;
                this.label = 1;
                if (job.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            u37 c0 = this.this$0.c0();
            int i2 = this.$stackIndex;
            rv2<qre, qre> c = c0.c();
            if (c != null) {
                qre = c.c(i2);
            } else {
                qre = null;
            }
            this.$onResult.invoke(this.$bitmap, qre);
            this.this$0.z = null;
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public y27() {
        this.h = true;
        this.l = wp4.c.b;
        this.i = false;
        if (bi8.g0()) {
            d3c.a(new StringBuilder("[EliminateSheet] preview eraser length limit is "), this.l, "EliminateSheet", null);
        }
    }

    public static final void a0(y27 y27, v37 v37) {
        GalleryApplication galleryApplication;
        y27.getClass();
        if (v37.f11082a == EliminateState.ERROR_CONTENT_NOT_SUPPORT) {
            long g2 = bq4.g("eliminate_refuse_time", 0);
            Context t = y27.t();
            Intrinsics.checkNotNullExpressionValue(t, "getContext(...)");
            Context applicationContext = t.getApplicationContext();
            AutoCloseable autoCloseable = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = null;
            }
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(yla.class);
            }
            yla yla = (yla) autoCloseable;
            if (yla != null) {
                if (System.currentTimeMillis() > uam.f(g2) && g2 != 0) {
                    yla.d6(0);
                }
                int f2 = bq4.f("eliminate_refuse_count", 0);
                yla.d6(f2 + 1);
                yla.t6(System.currentTimeMillis());
                if (f2 == 50) {
                    yla.R7(System.currentTimeMillis() + ((long) ErrorCode.REASON_RD_NONE));
                } else if (f2 == 100) {
                    yla.R7(System.currentTimeMillis() + ((long) 3600000));
                } else if (f2 == 150) {
                    yla.R7(System.currentTimeMillis() + ((long) 604800000));
                }
                yla.close();
            }
        }
    }

    public static void j0(y27 y27, PasserbyState passerbyState, zte zte, List list, int i2) {
        if ((i2 & 2) != 0) {
            zte = null;
        }
        if ((i2 & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        y27.getClass();
        y27.i0(new o37(y27, passerbyState, zte, list, null));
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void F() {
        qlc qlc;
        super.F();
        d0().init();
        pe6 pe6 = this.e.h;
        Intrinsics.checkNotNull(pe6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.eliminate.EditorEliminateUIController");
        ((zg6) pe6).y = this.D;
        y37.b = 0;
        y37.d = 0;
        y37.e = 0;
        y37.c = 1;
        y37.f = false;
        y37.g = "";
        y37.h = 0;
        y37.k = 0;
        y37.i = false;
        y37.f12385a = null;
        y37.j = 0;
        y37.m = false;
        y37.n = new ArrayList();
        y37.o = false;
        y37.p = 0;
        MediaObject h2 = this.c.h();
        if (h2 instanceof qlc) {
            qlc = (qlc) h2;
        } else {
            qlc = null;
        }
        y37.f12385a = qlc;
        Job unused = BuildersKt__Builders_commonKt.launch$default(e0(), u1a.b(Dispatchers.INSTANCE), null, new j(this, null), 2, null);
        this.B = bq4.e("is_eliminate_all_passerby_used", false, 6);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void G() {
        super.G();
        i37 i37 = this.r;
        if (i37 != null) {
            this.c.m(i37);
        }
        u37 c0 = c0();
        c0.e().clear();
        rv2<qre, qre> c2 = c0.c();
        if (c2 != null) {
            c2.clear();
        }
        rv2<xte, xte> d2 = c0.d();
        if (d2 != null) {
            d2.clear();
        }
        d0().release();
        n9a n9a = this.x.b;
        if (n9a != null) {
            n9a.cancel();
        }
        this.G = null;
        CoroutineScopeKt.cancel$default(e0(), null, 1, null);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void K() {
        super.K();
        n9a n9a = this.x.b;
        if (n9a != null) {
            n9a.resume();
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void M() {
        super.M();
        b0();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final int T(zd6.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "listener");
        bVar.onPrepared();
        Job unused = BuildersKt__Builders_commonKt.launch$default(e0(), u1a.b(Dispatchers.INSTANCE), null, new n(this, bVar, null), 2, null);
        return 0;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void X() {
        this.e.H(c0().e().b(), c0().e().d());
        W();
    }

    public final void b0() {
        n9a n9a = this.x.b;
        if (n9a != null) {
            n9a.cancel();
        }
        Job job = this.z;
        if (job != null) {
            kg8.e("EliminateSheet", "[cancelEliminate] unnecessary to waiting detect info", null);
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            k0(new v37(EliminateState.CANCELED, null, null, 510));
            this.z = null;
        }
    }

    public final u37 c0() {
        return (u37) this.v.getValue();
    }

    public final l9a d0() {
        return (l9a) this.u.getValue();
    }

    public final lb e0() {
        return (lb) this.w.getValue();
    }

    public final Bitmap f0() {
        Bitmap g2 = c0().g();
        if (g2 == null) {
            return w(false);
        }
        return g2;
    }

    public final boolean g0() {
        return ((Boolean) this.s.getValue()).booleanValue();
    }

    public final void h0(int i2, Bitmap bitmap) {
        qlc qlc = y37.f12385a;
        y37.b = (long) (bitmap.getHeight() * bitmap.getWidth());
        y37.i = d0().f();
        this.y = d0().i(bitmap, new n37(this, i2));
    }

    public final void i0(Function0<Unit> function0) {
        Job unused = BuildersKt__Builders_commonKt.launch$default(e0(), tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new m(function0, null), 2, null);
    }

    public final void k0(v37 v37) {
        this.x = v37;
        kg8.e("EliminateSheet", "[currentEliminateStatus] status:" + v37, null);
        i0(new e(this, v37));
    }

    public final void l0(Bitmap bitmap) {
        e0().g(new i6n(this.g, bitmap), new na1.c() { // from class: com.oplus.aiunit.vision.x27
            @Override // com.oplus.aiunit.vision.na1.c
            public final void a(Object obj) {
                y27 y27 = y27.this;
                Intrinsics.checkNotNullParameter(y27, "this$0");
                y27.d.d0((yyl) obj);
            }
        });
    }

    public final void m0(int i2, Function0<Unit> function0, Function2<? super Bitmap, ? super qre, Unit> function2) {
        Bitmap bitmap;
        Unit unit;
        qre qre;
        boolean z;
        g4j c2 = c0().e().c(i2);
        Unit unit2 = null;
        if (c2 != null) {
            bitmap = c2.c;
        } else {
            bitmap = null;
        }
        if (bitmap == null) {
            kg8.o("EliminateSheet", "waitPanoramicSegmentDetectInfo peekPostBitmap is null, index:" + i2, null);
            function2.invoke(null, null);
        } else if (!g0()) {
            function2.invoke(bitmap, null);
        } else {
            Job job = this.y;
            if (job != null) {
                function0.invoke();
                this.z = BuildersKt__Builders_commonKt.launch$default(e0(), u1a.b(Dispatchers.INSTANCE), null, new o(i2, job, this, function2, bitmap, null), 2, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                rv2<qre, qre> c3 = c0().c();
                if (c3 != null) {
                    qre = c3.c(i2);
                } else {
                    qre = null;
                }
                if (qre != null) {
                    if (qre.f9136a != null || ((qre.e == 0 && qre.f == 0) || qre.b || qre.c)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        qre = null;
                    }
                    if (qre != null) {
                        function2.invoke(bitmap, qre);
                        unit2 = Unit.INSTANCE;
                    }
                }
                if (unit2 == null) {
                    h0(i2, bitmap);
                    m0(i2, function0, function2);
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "jc");
        yyl d2 = this.c.d();
        this.g = d2;
        this.d.d0(d2);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final Bitmap v() {
        return c0().g();
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final String x() {
        return "EliminateSheet";
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        return c0().e().b();
    }
}
