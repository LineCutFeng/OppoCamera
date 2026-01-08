package com.oplus.gallery.photo_page.viewmodel.funcRecommend.factory;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.cjj;
import com.oplus.aiunit.vision.e01;
import com.oplus.aiunit.vision.fw4;
import com.oplus.aiunit.vision.hg5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.p28;
import com.oplus.aiunit.vision.pl;
import com.oplus.aiunit.vision.qaa;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.rl;
import com.oplus.aiunit.vision.tt;
import com.oplus.aiunit.vision.w42;
import com.oplus.aiunit.vision.w52;
import com.oplus.aiunit.vision.y41;
import com.oplus.gallery.framework.abilities.scan.flaw.FlawDetectFlag;
import com.oplus.gallery.framework.abilities.scan.flaw.FlawDetectType;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.track.producttracker.tracker.IntelliFuncTrackDataHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.apache.commons.io.FileUtils;

/* compiled from: FlawFuncFactory.kt */
@SourceDebugExtension({"SMAP\nFlawFuncFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlawFuncFactory.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/factory/FlawFuncFactory\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,372:1\n29#2:373\n29#2:375\n81#3:374\n81#3:376\n*S KotlinDebug\n*F\n+ 1 FlawFuncFactory.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/factory/FlawFuncFactory\n*L\n172#1:373\n191#1:375\n172#1:374\n191#1:376\n*E\n"})
/* loaded from: classes8.dex */
public final class FlawFuncFactory extends pl {

    /* renamed from: a  reason: collision with root package name */
    public final PhotoViewModel f14602a;
    public qaa b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final FlawFuncFactory$lifecycleEventObserver$1 j = new FlawFuncFactory$lifecycleEventObserver$1(this);

    /* compiled from: FlawFuncFactory.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ FlawFuncFactory this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlawFuncFactory flawFuncFactory) {
            super(0);
            this.this$0 = flawFuncFactory;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            FlawFuncFactory flawFuncFactory = this.this$0;
            Lifecycle lifecycle = flawFuncFactory.f14602a.b;
            if (lifecycle != null) {
                lifecycle.addObserver(flawFuncFactory.j);
            }
        }
    }

    /* compiled from: FlawFuncFactory.kt */
    @SourceDebugExtension({"SMAP\nFlawFuncFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlawFuncFactory.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/factory/FlawFuncFactory$FlawFuncTask\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,372:1\n1855#2,2:373\n766#2:377\n857#2,2:378\n1603#2,9:380\n1855#2:389\n1856#2:391\n1612#2:392\n29#3:375\n81#4:376\n1#5:390\n*S KotlinDebug\n*F\n+ 1 FlawFuncFactory.kt\ncom/oplus/gallery/photo_page/viewmodel/funcRecommend/factory/FlawFuncFactory$FlawFuncTask\n*L\n288#1:373,2\n329#1:377\n329#1:378,2\n331#1:380,9\n331#1:389\n331#1:391\n331#1:392\n300#1:375\n300#1:376\n331#1:390\n*E\n"})
    /* loaded from: classes8.dex */
    public final class b extends rl {
        public final qlc e;
        public final Bitmap f;
        public final String g = "FlawFuncTask";
        public final List<FuncItem> h;
        public final /* synthetic */ FlawFuncFactory i;

        /* compiled from: FlawFuncFactory.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ p28 $flawResult;
            final /* synthetic */ long $scanTotalTime;
            final /* synthetic */ b this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar, p28 p28, long j) {
                super(0);
                this.this$0 = bVar;
                this.$flawResult = p28;
                this.$scanTotalTime = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "onDetect mediaId:" + this.this$0.e.F() + ", extTagFlags:" + this.this$0.e.u() + ", flawResult:" + this.$flawResult + ", cost:" + this.$scanTotalTime;
            }
        }

        /* compiled from: FlawFuncFactory.kt */
        /* renamed from: com.oplus.gallery.photo_page.viewmodel.funcRecommend.factory.FlawFuncFactory$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0884b extends Lambda implements Function0<p28> {
            final /* synthetic */ Bitmap $bmp;
            final /* synthetic */ List<Integer> $labelIds;
            final /* synthetic */ FlawFuncFactory this$0;
            final /* synthetic */ b this$1;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0884b(FlawFuncFactory flawFuncFactory, b bVar, List<Integer> list, Bitmap bitmap) {
                super(0);
                this.this$0 = flawFuncFactory;
                this.this$1 = bVar;
                this.$labelIds = list;
                this.$bmp = bitmap;
            }

            @Override // kotlin.jvm.functions.Function0
            public final p28 invoke() {
                FlawDetectType flawDetectType;
                qaa qaa = this.this$0.b;
                if (qaa == null) {
                    return null;
                }
                hg5 hg5 = new hg5(this.this$1.e, this.$labelIds, this.$bmp);
                ArrayList arrayList = new ArrayList();
                for (Object obj : this.this$1.h) {
                    if (((FuncItem) obj).f14600a == FuncItem.State.UNDETECTED) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    FuncItem funcItem = (FuncItem) it.next();
                    if (funcItem instanceof FuncItem.d) {
                        flawDetectType = FlawDetectType.DEREFLECTION;
                    } else if (funcItem instanceof FuncItem.c) {
                        flawDetectType = FlawDetectType.DEBLUR;
                    } else if (funcItem instanceof FuncItem.k) {
                        flawDetectType = FlawDetectType.PASSERBY;
                    } else if (funcItem instanceof FuncItem.h) {
                        flawDetectType = FlawDetectType.IMAGE_QUALITY_ENHANCE;
                    } else if (funcItem instanceof FuncItem.b) {
                        flawDetectType = FlawDetectType.BEST_TAKE;
                    } else {
                        flawDetectType = funcItem instanceof FuncItem.a ? FlawDetectType.AILIGHTING : null;
                    }
                    if (flawDetectType != null) {
                        arrayList2.add(flawDetectType);
                    }
                }
                return qaa.F6(hg5, arrayList2);
            }
        }

        public b(FlawFuncFactory flawFuncFactory, qlc qlc, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(qlc, "mediaItem");
            Intrinsics.checkNotNullParameter(bitmap, "bitmap");
            this.i = flawFuncFactory;
            this.e = qlc;
            this.f = bitmap;
            FuncItem.State state = FuncItem.State.UNDETECTED;
            this.h = CollectionsKt.listOf((Object[]) new FuncItem[]{new FuncItem.d(state), new FuncItem.c(state), new FuncItem.k(state), new FuncItem.h(state), new FuncItem.b(state), new FuncItem.a(state)});
        }

        public static FuncItem.State i(FlawDetectFlag flawDetectFlag) {
            if (flawDetectFlag == FlawDetectFlag.RECOMMEND) {
                return FuncItem.State.SUPPORTED;
            }
            return FuncItem.State.UNSUPPORTED;
        }

        @Override // com.oplus.aiunit.vision.s6f
        public final String a() {
            return this.g;
        }

        @Override // com.oplus.aiunit.vision.rl
        public final List<FuncItem> e() {
            return this.h;
        }

        @Override // com.oplus.aiunit.vision.rl
        public final boolean f() {
            boolean f = super.f();
            for (FuncItem funcItem : this.h) {
                if ((funcItem instanceof FuncItem.b) && funcItem.f14600a == FuncItem.State.SUPPORTED) {
                    f = false;
                }
            }
            return f;
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:18:0x0050 */
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:20:0x005a */
        /* JADX DEBUG: Multi-variable search result rejected for r7v2, resolved type: java.util.ArrayList */
        /* JADX DEBUG: Multi-variable search result rejected for r7v3, resolved type: java.util.List */
        /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: java.util.List */
        /* JADX DEBUG: Multi-variable search result rejected for r7v5, resolved type: java.util.List */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v7, types: [java.util.ArrayList] */
        @Override // com.oplus.aiunit.vision.rl
        public final List<FuncItem> g() {
            boolean z;
            FlawDetectFlag flawDetectFlag;
            FlawDetectFlag flawDetectFlag2;
            FlawDetectFlag flawDetectFlag3;
            FlawDetectFlag flawDetectFlag4;
            FlawDetectFlag flawDetectFlag5;
            FlawDetectFlag flawDetectFlag6;
            FlawDetectFlag flawDetectFlag7;
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            long currentTimeMillis = System.currentTimeMillis();
            qlc qlc = this.e;
            int K = qlc.K();
            Bitmap bitmap = this.f;
            Bitmap C = w52.C(bitmap, K, false);
            FlawFuncFactory flawFuncFactory = this.i;
            String str = null;
            if (flawFuncFactory.b == null) {
                Context applicationContext = flawFuncFactory.f14602a.getContext().getApplicationContext();
                if (applicationContext instanceof GalleryApplication) {
                    galleryApplication = (GalleryApplication) applicationContext;
                } else {
                    galleryApplication = null;
                }
                if (galleryApplication != null) {
                    autoCloseable = galleryApplication.a(qaa.class);
                } else {
                    autoCloseable = null;
                }
                flawFuncFactory.b = (qaa) autoCloseable;
            }
            Intrinsics.checkNotNull(C);
            List m = cjj.m(qlc.w());
            if (m == 0 || m.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                m = e01.i().A(C, qlc);
            }
            if (m == 0) {
                m = CollectionsKt.emptyList();
            }
            p28 p28 = (p28) qi8.b("flawDetect#" + qlc.z(), new C0884b(flawFuncFactory, this, m, C));
            if (!Intrinsics.areEqual(C, bitmap)) {
                w42.g(C);
            }
            FuncItem[] funcItemArr = new FuncItem[6];
            if (p28 != null) {
                flawDetectFlag = p28.c;
            } else {
                flawDetectFlag = null;
            }
            funcItemArr[0] = new FuncItem.d(i(flawDetectFlag));
            if (p28 != null) {
                flawDetectFlag2 = p28.f8320a;
            } else {
                flawDetectFlag2 = null;
            }
            funcItemArr[1] = new FuncItem.c(i(flawDetectFlag2));
            if (p28 != null) {
                flawDetectFlag3 = p28.b;
            } else {
                flawDetectFlag3 = null;
            }
            funcItemArr[2] = new FuncItem.k(i(flawDetectFlag3));
            if (p28 != null) {
                flawDetectFlag4 = p28.d;
            } else {
                flawDetectFlag4 = null;
            }
            funcItemArr[3] = new FuncItem.h(i(flawDetectFlag4));
            if (p28 != null) {
                flawDetectFlag5 = p28.e;
            } else {
                flawDetectFlag5 = null;
            }
            funcItemArr[4] = new FuncItem.b(i(flawDetectFlag5));
            if (p28 != null) {
                flawDetectFlag6 = p28.f;
            } else {
                flawDetectFlag6 = null;
            }
            funcItemArr[5] = new FuncItem.a(i(flawDetectFlag6));
            List<FuncItem> listOf = CollectionsKt.listOf((Object[]) funcItemArr);
            StringBuilder sb = new StringBuilder("FlawFuncTask, BestTake:");
            if (!(p28 == null || (flawDetectFlag7 = p28.e) == null)) {
                str = flawDetectFlag7.name();
            }
            sb.append(str);
            kg8.b("FlawFuncFactory", 3, sb.toString());
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            IntelliFuncTrackDataHelper.ScanType scanType = IntelliFuncTrackDataHelper.ScanType.FLAW;
            IntelliFuncTrackDataHelper.c(scanType);
            IntelliFuncTrackDataHelper.d(scanType, currentTimeMillis2);
            kg8.c(this.g, 3, new a(this, p28, currentTimeMillis2));
            return listOf;
        }
    }

    /* compiled from: FlawFuncFactory.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.funcRecommend.factory.FlawFuncFactory$release$1", f = "FlawFuncFactory.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ FlawFuncFactory this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(FlawFuncFactory flawFuncFactory, Continuation<? super c> continuation) {
            super(2, continuation);
            this.this$0 = flawFuncFactory;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                qaa qaa = this.this$0.b;
                if (qaa != null) {
                    qaa.close();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: FlawFuncFactory.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isSwitchOpen;
        final /* synthetic */ Ref.ObjectRef<FuncItem.State> $result;
        final /* synthetic */ int $shift;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.ObjectRef<FuncItem.State> objectRef, boolean z, int i) {
            super(0);
            this.$result = objectRef;
            this.$isSwitchOpen = z;
            this.$shift = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "getFromCache getFuncItemList toSupportState. scanData result: " + this.$result.element.name() + ", isSwitchOpen: " + this.$isSwitchOpen + ", shift: " + this.$shift;
        }
    }

    /* compiled from: FlawFuncFactory.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "toSupportState. Skip flaw detect while availMem less than 1G";
        }
    }

    /* compiled from: FlawFuncFactory.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ qlc $mediaItem;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(qlc qlc) {
            super(0);
            this.$mediaItem = qlc;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "toSupportState. Skip flaw detect while from camera. id=" + this.$mediaItem.F();
        }
    }

    public FlawFuncFactory(PhotoViewModel photoViewModel) {
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        this.f14602a = photoViewModel;
        fw4.d(new a(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00bd  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00c0  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0109  */
    @Override // com.oplus.aiunit.vision.pl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem> a(com.oplus.aiunit.vision.qlc r18) {
        /*
        // Method dump skipped, instructions count: 675
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.funcRecommend.factory.FlawFuncFactory.a(com.oplus.aiunit.vision.qlc):java.util.List");
    }

    @Override // com.oplus.aiunit.vision.pl
    public final rl b(Bitmap bitmap, qlc qlc) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return new b(this, qlc, bitmap);
    }

    @Override // com.oplus.aiunit.vision.pl
    public final void c() {
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new c(this, null), 2, null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v10, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v11, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v12, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10, types: [T, com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$State] */
    /* JADX WARN: Type inference failed for: r10v7, types: [T, com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$State] */
    /* JADX WARN: Type inference failed for: r10v11, types: [T, com.oplus.gallery.photo_page.viewmodel.funcRecommend.FuncItem$State] */
    public final FuncItem.State d(boolean z, boolean z2, qlc qlc, int i) {
        T t;
        String str;
        boolean z3;
        if (!z) {
            return FuncItem.State.UNSUPPORTED;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        long u = (qlc.u() >> i) & 3;
        if (u == 3) {
            t = FuncItem.State.SUPPORTED;
        } else if (u == 1) {
            t = FuncItem.State.UNSUPPORTED;
        } else {
            t = FuncItem.State.UNDETECTED;
        }
        objectRef.element = t;
        kg8.c("FlawFuncFactory", 3, new d(objectRef, z2, i));
        T t2 = objectRef.element;
        FuncItem.State state = FuncItem.State.UNDETECTED;
        if (t2 == state && !z2) {
            objectRef.element = FuncItem.State.UNSUPPORTED;
        }
        if (objectRef.element == state) {
            if (tt.c().availMem <= FileUtils.ONE_GB) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                objectRef.element = FuncItem.State.UNSUPPORTED;
                kg8.c("FlawFuncFactory", 3, e.INSTANCE);
            }
        }
        if (objectRef.element == state) {
            PhotoInputArgumentsViewModel.c value = this.f14602a.J().n.getValue();
            if (value != null) {
                str = value.C;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "camera")) {
                objectRef.element = FuncItem.State.UNSUPPORTED;
                if (i == 38) {
                    kg8.c("FlawFuncFactory", 3, new f(qlc));
                }
            }
        }
        return (FuncItem.State) objectRef.element;
    }
}
