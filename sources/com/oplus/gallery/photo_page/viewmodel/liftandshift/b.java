package com.oplus.gallery.photo_page.viewmodel.liftandshift;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Size;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.d3g;
import com.oplus.aiunit.vision.dic;
import com.oplus.aiunit.vision.e7j;
import com.oplus.aiunit.vision.f1g;
import com.oplus.aiunit.vision.isb;
import com.oplus.aiunit.vision.j21;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lyg;
import com.oplus.aiunit.vision.m2g;
import com.oplus.aiunit.vision.mpb;
import com.oplus.aiunit.vision.mrb;
import com.oplus.aiunit.vision.n1g;
import com.oplus.aiunit.vision.n2g;
import com.oplus.aiunit.vision.o2g;
import com.oplus.aiunit.vision.opb;
import com.oplus.aiunit.vision.osb;
import com.oplus.aiunit.vision.p1g;
import com.oplus.aiunit.vision.ppb;
import com.oplus.aiunit.vision.prb;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.q1g;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.rrb;
import com.oplus.aiunit.vision.srb;
import com.oplus.aiunit.vision.t0g;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tkb;
import com.oplus.aiunit.vision.tue;
import com.oplus.aiunit.vision.uam;
import com.oplus.aiunit.vision.umb;
import com.oplus.aiunit.vision.wr3;
import com.oplus.aiunit.vision.xsk;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.y41;
import com.oplus.aiunit.vision.yrb;
import com.oplus.aiunit.vision.zob;
import com.oplus.gallery.foundation.liftandshift.common.ThumbImageType;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSOperator;
import com.oplus.gallery.standard_lib.file.UriType;
import com.oplus.tbluniformeditor.plugins.imagereplace.constvalue.Const;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import org.apache.commons.io.FilenameUtils;

/* compiled from: PhotoLnSViewModel.kt */
@SourceDebugExtension({"SMAP\nPhotoLnSViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoLnSViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/PhotoLnSViewModel\n+ 2 Rect.kt\nandroidx/core/graphics/RectKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 6 Timing.kt\nkotlin/system/TimingKt\n*L\n1#1,1574:1\n344#2,3:1575\n344#2,3:1594\n1855#3,2:1578\n1855#3,2:1583\n1549#3:1591\n1620#3,2:1592\n1622#3:1597\n50#4:1580\n29#4:1581\n81#5:1582\n17#6,6:1585\n*S KotlinDebug\n*F\n+ 1 PhotoLnSViewModel.kt\ncom/oplus/gallery/photo_page/viewmodel/liftandshift/PhotoLnSViewModel\n*L\n685#1:1575,3\n1336#1:1594,3\n921#1:1578,2\n1149#1:1583,2\n1335#1:1591\n1335#1:1592,2\n1335#1:1597\n951#1:1580\n951#1:1581\n951#1:1582\n1315#1:1585,6\n*E\n"})
/* loaded from: classes8.dex */
public final class b extends lyg {
    public static final Lazy<String> D = LazyKt.lazy(a.INSTANCE);
    public final PhotoViewModel c;
    public final Function1<Integer, qlc> d;
    public final /* synthetic */ srb e;
    public Job f;
    public Deferred<opb> g;
    public Job h;
    public long i;
    public long j;
    public Long k;
    public final MutableLiveData<Boolean> l = new MutableLiveData<>();
    public final MutableLiveData<yrb> m = new MutableLiveData<>();
    public final MutableLiveData<tkb> n = new MutableLiveData<>();
    public final MutableLiveData<Boolean> o = new MutableLiveData<>();
    public final MutableLiveData<Boolean> p = new MutableLiveData<>();
    public final MutableLiveData<Boolean> q = new MutableLiveData<>();
    public final MutableLiveData<Boolean> r = new MutableLiveData<>();
    public final MutableLiveData<Boolean> s = new MutableLiveData<>(Boolean.FALSE);
    public final MutableLiveData<Boolean> t = new MutableLiveData<>();
    public final MutableLiveData<mrb> u = new MutableLiveData<>();
    public final MutableLiveData<Float> v = new MutableLiveData<>();
    public final Lazy w = LazyKt.lazy(m2g.INSTANCE);
    public final Lazy x = LazyKt.lazy(new d(this));
    public final Lazy y = LazyKt.lazy(new p1g(this));
    public final Lazy z = LazyKt.lazy(new q1g(this));
    public final Lazy A = LazyKt.lazy(new e(this));
    public final t0g B = new t0g(this);
    public final f1g C = new f1g(this);

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return OplusEnvironment.g() + y11.g.e;
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    /* renamed from: com.oplus.gallery.photo_page.viewmodel.liftandshift.b$b  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public /* synthetic */ class C0889b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14615a;

        static {
            int[] iArr = new int[ThumbImageType.values().length];
            try {
                iArr[ThumbImageType.HIGH_DEFINITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f14615a = iArr;
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[collectSelectedResultItems] originLnsResults is null or empty";
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[composeSelectedSubjectsSync] selectedResultItems is empty.";
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[composeSelectedSubjectsSync] selectedConstraintSubjects is not valid.";
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ long $composeCostMills;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(long j) {
            super(0);
            this.$composeCostMills = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[composeSelectedSubjectsSync] composeCostMills: " + this.$composeCostMills;
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function3<ComposeResultCode, String, Bitmap, Unit> {
        final /* synthetic */ Continuation<Bitmap> $continuation;

        /* compiled from: PhotoLnSViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ ComposeResultCode $composeResultCode;
            final /* synthetic */ Bitmap $composedBitmap;
            final /* synthetic */ String $tip;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, ComposeResultCode composeResultCode, Bitmap bitmap) {
                super(0);
                this.$tip = str;
                this.$composeResultCode = composeResultCode;
                this.$composedBitmap = bitmap;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[composeSelectedSubjectsSync] fail, cause: " + this.$tip + ", isSuccess: " + this.$composeResultCode + ", composedBitmap: " + this.$composedBitmap;
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.coroutines.Continuation<? super android.graphics.Bitmap> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Continuation<? super Bitmap> continuation) {
            super(3);
            this.$continuation = continuation;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(ComposeResultCode composeResultCode, String str, Bitmap bitmap) {
            invoke(composeResultCode, str, bitmap);
            return Unit.INSTANCE;
        }

        public final void invoke(ComposeResultCode composeResultCode, String str, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(composeResultCode, "composeResultCode");
            if (composeResultCode != ComposeResultCode.COMPOSE_SUCCESS || bitmap == null) {
                this.$continuation.resumeWith(Result.m99constructorimpl(null));
                kg8.s("PhotoLnSViewModel", 3, null, new a(str, composeResultCode, bitmap), 4);
                return;
            }
            this.$continuation.resumeWith(Result.m99constructorimpl(bitmap));
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.PhotoLnSViewModel", f = "PhotoLnSViewModel.kt", i = {}, l = {1286, 1290}, m = "fetchContentLnS", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class h extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(b bVar, Continuation<? super h> continuation) {
            super(continuation);
            this.this$0 = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            b bVar = this.this$0;
            Lazy<String> lazy = b.D;
            return bVar.p(null, null, null, this);
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[fetchContentLnS] do content Lns.";
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.PhotoLnSViewModel$fetchContentLnS$3", f = "PhotoLnSViewModel.kt", i = {}, l = {VideoUtils.VIDEO_RESOLUTION_1280}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super opb>, Object> {
        final /* synthetic */ List<prb> $lnSRenderResults;
        final /* synthetic */ qlc $mediaItem;
        final /* synthetic */ isb $viewFrameExtractor;
        int label;
        final /* synthetic */ b this$0;

        /* compiled from: PhotoLnSViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Pair<? extends qlc, ? extends isb>> {
            final /* synthetic */ qlc $mediaItem;
            final /* synthetic */ isb $viewFrameExtractor;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(qlc qlc, isb isb) {
                super(0);
                this.$mediaItem = qlc;
                this.$viewFrameExtractor = isb;
            }

            /* Return type fixed from 'kotlin.Pair<com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.isb>' to match base method */
            @Override // kotlin.jvm.functions.Function0
            public final Pair<? extends qlc, ? extends isb> invoke() {
                return new Pair<>(this.$mediaItem, this.$viewFrameExtractor);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(b bVar, List<prb> list, qlc qlc, isb isb, Continuation<? super j> continuation) {
            super(2, continuation);
            this.this$0 = bVar;
            this.$lnSRenderResults = list;
            this.$mediaItem = qlc;
            this.$viewFrameExtractor = isb;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.this$0, this.$lnSRenderResults, this.$mediaItem, this.$viewFrameExtractor, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LnSOperator lnSOperator = (LnSOperator) this.this$0.A.getValue();
                LnSOperator.LnSActuatorType lnSActuatorType = LnSOperator.LnSActuatorType.CONTENT;
                a aVar = new a(this.$mediaItem, this.$viewFrameExtractor);
                List<prb> list = this.$lnSRenderResults;
                this.label = 1;
                obj = LnSOperator.c(lnSOperator, lnSActuatorType, aVar, list, null, this, 8);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super opb> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[fetchContentLnS] await.";
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.PhotoLnSViewModel", f = "PhotoLnSViewModel.kt", i = {}, l = {Const.CODE_INVALID_REPLACE_MAP_FORMAT}, m = "getSaveLnSResultItems", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class l extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(b bVar, Continuation<? super l> continuation) {
            super(continuation);
            this.this$0 = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            b bVar = this.this$0;
            Lazy<String> lazy = b.D;
            return bVar.t(null, false, this);
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<String> {
        final /* synthetic */ List<prb> $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(List<prb> list) {
            super(0);
            this.$it = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return dic.a(this.$it, new StringBuilder("[getSaveLnSResultItems] got 4K result from disk cache. List<LnSResultItem> size="));
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function0<String> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getSaveLnSResultItems] do second Lns.";
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.PhotoLnSViewModel$getSaveLnSResultItems$3$2", f = "PhotoLnSViewModel.kt", i = {}, l = {1229}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class o extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super opb>, Object> {
        final /* synthetic */ qlc $mediaItem;
        final /* synthetic */ List<prb> $renderResult;
        final /* synthetic */ b $this_run;
        final /* synthetic */ isb $viewFrameExtractor;
        int label;

        /* compiled from: PhotoLnSViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<Pair<? extends qlc, ? extends isb>> {
            final /* synthetic */ qlc $mediaItem;
            final /* synthetic */ isb $viewFrameExtractor;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(qlc qlc, isb isb) {
                super(0);
                this.$mediaItem = qlc;
                this.$viewFrameExtractor = isb;
            }

            /* Return type fixed from 'kotlin.Pair<com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.isb>' to match base method */
            @Override // kotlin.jvm.functions.Function0
            public final Pair<? extends qlc, ? extends isb> invoke() {
                return new Pair<>(this.$mediaItem, this.$viewFrameExtractor);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(b bVar, List<prb> list, qlc qlc, isb isb, Continuation<? super o> continuation) {
            super(2, continuation);
            this.$this_run = bVar;
            this.$renderResult = list;
            this.$mediaItem = qlc;
            this.$viewFrameExtractor = isb;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new o(this.$this_run, this.$renderResult, this.$mediaItem, this.$viewFrameExtractor, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LnSOperator lnSOperator = (LnSOperator) this.$this_run.A.getValue();
                LnSOperator.LnSActuatorType lnSActuatorType = LnSOperator.LnSActuatorType.CONTENT;
                a aVar = new a(this.$mediaItem, this.$viewFrameExtractor);
                List<prb> list = this.$renderResult;
                this.label = 1;
                obj = LnSOperator.c(lnSOperator, lnSActuatorType, aVar, list, null, this, 8);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super opb> continuation) {
            return ((o) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function1<opb, List<? extends prb>> {
        final /* synthetic */ Function1<String, List<prb>> $currentRenderResult;

        /* compiled from: PhotoLnSViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onSecondLnsJobResultGot] contentLnsJob has no data, renderCacheResult has no data either.";
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.String, ? extends java.util.List<com.oplus.aiunit.vision.prb>> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(Function1<? super String, ? extends List<prb>> function1) {
            super(1);
            this.$currentRenderResult = function1;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:6:0x000b, code lost:
            if (r0.isSucceed() == true) goto L_0x000f;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.util.List<com.oplus.aiunit.vision.prb> invoke(com.oplus.aiunit.vision.opb r4) {
            /*
                r3 = this;
                if (r4 == 0) goto L_0x000e
                com.oplus.gallery.foundation.liftandshift.data.LnSDetectStatus r0 = r4.f8153a
                if (r0 == 0) goto L_0x000e
                boolean r0 = r0.isSucceed()
                r1 = 1
                if (r0 != r1) goto L_0x000e
                goto L_0x000f
            L_0x000e:
                r1 = 0
            L_0x000f:
                if (r1 == 0) goto L_0x001a
                com.oplus.aiunit.vision.ppb r4 = r4.b
                if (r4 == 0) goto L_0x001a
                java.util.List<com.oplus.aiunit.vision.prb> r4 = r4.f8597a
                if (r4 == 0) goto L_0x001a
                return r4
            L_0x001a:
                kotlin.jvm.functions.Function1<java.lang.String, java.util.List<com.oplus.aiunit.vision.prb>> r3 = r3.$currentRenderResult
                java.lang.String r4 = "onSecondLnsJobResultGot"
                java.lang.Object r3 = r3.invoke(r4)
                java.util.List r3 = (java.util.List) r3
                if (r3 == 0) goto L_0x0028
                return r3
            L_0x0028:
                com.oplus.gallery.photo_page.viewmodel.liftandshift.b$p$a r3 = com.oplus.gallery.photo_page.viewmodel.liftandshift.b.p.a.INSTANCE
                r4 = 4
                java.lang.String r0 = "PhotoLnSViewModel"
                r1 = 3
                r2 = 0
                com.oplus.aiunit.vision.kg8.s(r0, r1, r2, r3, r4)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.liftandshift.b.p.invoke(com.oplus.aiunit.vision.opb):java.util.List");
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function0<String> {
        public static final q INSTANCE = new q();

        public q() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getSaveLnSResultItems] no need render result";
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class r extends Lambda implements Function1<String, List<? extends prb>> {
        final /* synthetic */ b this$0;

        /* compiled from: PhotoLnSViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ String $reasonFrom;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(0);
                this.$reasonFrom = str;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return q15.a(new StringBuilder("[getSaveLnSResultItems] currentRenderResult is null, from="), this.$reasonFrom, FilenameUtils.EXTENSION_SEPARATOR);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(b bVar) {
            super(1);
            this.this$0 = bVar;
        }

        public final List<prb> invoke(String str) {
            opb opb;
            ppb ppb;
            List<prb> list;
            Intrinsics.checkNotNullParameter(str, "reasonFrom");
            tkb value = this.this$0.n.getValue();
            if (value != null && (opb = value.c) != null && (ppb = opb.b) != null && (list = ppb.f8597a) != null) {
                return list;
            }
            kg8.s("PhotoLnSViewModel", 3, null, new a(str), 4);
            return null;
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.PhotoLnSViewModel$onDestroy$1", f = "PhotoLnSViewModel.kt", i = {}, l = {351}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class s extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(b bVar, Continuation<? super s> continuation) {
            super(2, continuation);
            this.this$0 = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new s(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                qi8.d("PhotoLnSViewModel.liftAndShift.recycle");
                b bVar = this.this$0;
                Lazy<String> lazy = b.D;
                umb r = bVar.r();
                this.label = 1;
                if (r.f10882a.f(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qi8.g();
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((s) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.PhotoLnSViewModel", f = "PhotoLnSViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3}, l = {1076, VideoUtils.VIDEO_RESOLUTION_1080, 1082, 1084}, m = "saveLnsResult", n = {"this", "savedDirectory", "savedFileName", "selectedSubIndexes", "uriType", "onResult", "cancelContentLoadingShow", "isAsyncSave", "this", "savedDirectory", "savedFileName", "uriType", "onResult", "cancelContentLoadingShow", "isAsyncSave", "this", "onResult", "cancelContentLoadingShow", "composedBitmap", "this", "onResult", "cancelContentLoadingShow"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "L$0", "L$1", "L$2", "L$4", "L$0", "L$1", "L$2"})
    /* loaded from: classes8.dex */
    public static final class t extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(b bVar, Continuation<? super t> continuation) {
            super(continuation);
            this.this$0 = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            b bVar = this.this$0;
            Lazy<String> lazy = b.D;
            return bVar.v(null, null, null, null, null, false, false, null, this);
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.PhotoLnSViewModel$saveLnsResult$2", f = "PhotoLnSViewModel.kt", i = {}, l = {1066}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class u extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ b this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(b bVar, Continuation<? super u> continuation) {
            super(2, continuation);
            this.this$0 = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new u(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(500, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.this$0.l.postValue(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((u) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class v<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f14616a;
        public final /* synthetic */ Function2<Bitmap, rrb, Unit> b;
        public final /* synthetic */ Bitmap c;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function2<? super android.graphics.Bitmap, ? super com.oplus.aiunit.vision.rrb, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        public v(Function0<Unit> function0, Function2<? super Bitmap, ? super rrb, Unit> function2, Bitmap bitmap) {
            this.f14616a = function0;
            this.b = function2;
            this.c = bitmap;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.f14616a.invoke();
            this.b.invoke(this.c, (rrb) obj);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class w extends Lambda implements Function0<String> {
        public static final w INSTANCE = new w();

        public w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "packLnsResultToBitmap failed, return null";
        }
    }

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class x extends Lambda implements Function0<Unit> {
        final /* synthetic */ long $startTime;
        final /* synthetic */ b this$0;

        /* compiled from: PhotoLnSViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ long $startTime;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j) {
                super(0);
                this.$startTime = j;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[saveLnsResult] cancelContentLoadingShow costTime=");
                long j = this.$startTime;
                kg8 kg8 = kg8.f6299a;
                return wr3.a(j, sb);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(b bVar, long j) {
            super(0);
            this.this$0 = bVar;
            this.$startTime = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.c("PhotoLnSViewModel", 3, new a(this.$startTime));
            Job job = this.this$0.h;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.this$0.l.postValue(Boolean.FALSE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(PhotoViewModel photoViewModel, d3g d3g) {
        super(photoViewModel);
        Intrinsics.checkNotNullParameter(photoViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(d3g, "mediaItemGetter");
        this.c = photoViewModel;
        this.d = d3g;
        this.e = new srb(photoViewModel.getContext());
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00d0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object h(com.oplus.gallery.photo_page.viewmodel.liftandshift.b r12, kotlin.coroutines.Continuation r13) {
        /*
            r12.getClass()
            boolean r0 = r13 instanceof com.oplus.gallery.photo_page.viewmodel.liftandshift.c
            if (r0 == 0) goto L_0x0016
            r0 = r13
            com.oplus.gallery.photo_page.viewmodel.liftandshift.c r0 = (com.oplus.gallery.photo_page.viewmodel.liftandshift.c) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            com.oplus.gallery.photo_page.viewmodel.liftandshift.c r0 = new com.oplus.gallery.photo_page.viewmodel.liftandshift.c
            r0.<init>(r12, r13)
        L_0x001b:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L_0x0041
            if (r2 == r5) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            kotlin.ResultKt.throwOnFailure(r13)
            goto L_0x00d9
        L_0x0031:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x0039:
            java.lang.Object r12 = r0.L$0
            com.oplus.gallery.photo_page.viewmodel.liftandshift.b r12 = (com.oplus.gallery.photo_page.viewmodel.liftandshift.b) r12
            kotlin.ResultKt.throwOnFailure(r13)
            goto L_0x0099
        L_0x0041:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.String r13 = "PhotoLnSViewModel.lnsInit"
            com.oplus.aiunit.vision.qi8.d(r13)
            java.lang.String r13 = "feature_is_support_lns"
            r2 = 6
            boolean r13 = com.oplus.aiunit.vision.bq4.e(r13, r4, r2)
            if (r13 == 0) goto L_0x00a2
            com.oplus.aiunit.vision.umb r13 = r12.r()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r2 = r12.c
            android.content.Context r2 = r2.getContext()
            r0.L$0 = r12
            r0.label = r5
            com.oplus.aiunit.vision.wmb r13 = r13.f10882a
            r13.getClass()
            com.oplus.aiunit.core.AIUnit$Companion r13 = com.oplus.aiunit.core.AIUnit.Companion
            android.content.Context r6 = r2.getApplicationContext()
            java.lang.String r7 = "getApplicationContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            boolean r6 = r13.isDeviceSupported(r6)
            android.content.Context r2 = r2.getApplicationContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r7)
            java.lang.String r7 = "image_matting"
            boolean r13 = r13.isUnitSupported(r2, r7)
            com.oplus.aiunit.vision.ymb r2 = new com.oplus.aiunit.vision.ymb
            r2.<init>(r6, r13)
            java.lang.String r7 = "LiftAndShiftImpl"
            com.oplus.aiunit.vision.kg8.i(r7, r2, r3)
            if (r6 == 0) goto L_0x0091
            if (r13 == 0) goto L_0x0091
            r13 = r5
            goto L_0x0092
        L_0x0091:
            r13 = r4
        L_0x0092:
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r13)
            if (r13 != r1) goto L_0x0099
            goto L_0x00de
        L_0x0099:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L_0x00a2
            r4 = r5
        L_0x00a2:
            if (r4 == 0) goto L_0x00d0
            kotlinx.coroutines.MainCoroutineDispatcher r13 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r7 = r13.getImmediate()
            r8 = 0
            com.oplus.aiunit.vision.l1g r9 = new com.oplus.aiunit.vision.l1g
            r13 = 0
            r9.<init>(r12, r13)
            r10 = 2
            r11 = 0
            r6 = r12
            kotlinx.coroutines.BuildersKt.launch$default(r6, r7, r8, r9, r10, r11)
            com.oplus.aiunit.vision.umb r2 = r12.r()
            com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r12 = r12.c
            android.content.Context r12 = r12.getContext()
            r0.L$0 = r13
            r0.label = r3
            com.oplus.aiunit.vision.wmb r13 = r2.f10882a
            java.lang.Object r12 = r13.c(r12, r0)
            if (r12 != r1) goto L_0x00d9
            goto L_0x00de
        L_0x00d0:
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r12 = r12.s
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r4)
            com.oplus.aiunit.vision.bd2.g(r12, r13)
        L_0x00d9:
            com.oplus.aiunit.vision.qi8.g()
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L_0x00de:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.liftandshift.b.h(com.oplus.gallery.photo_page.viewmodel.liftandshift.b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00c1  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object i(com.oplus.gallery.photo_page.viewmodel.liftandshift.b r15, com.oplus.aiunit.vision.isb r16, java.util.List r17, com.oplus.aiunit.vision.x1g.a r18, kotlin.coroutines.Continuation r19) {
        /*
        // Method dump skipped, instructions count: 243
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.liftandshift.b.i(com.oplus.gallery.photo_page.viewmodel.liftandshift.b, com.oplus.aiunit.vision.isb, java.util.List, com.oplus.aiunit.vision.x1g$a, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static Rect j(List list, Matrix matrix) {
        Intrinsics.checkNotNullParameter(list, "selectedSubs");
        Intrinsics.checkNotNullParameter(matrix, "imageMatrix");
        Rect rect = new Rect();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            RectF rectF = new RectF();
            matrix.mapRect(rectF, ((prb) it.next()).b);
            rect.union((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        }
        return rect;
    }

    public static List n(List list, List list2) {
        boolean z;
        List list3 = list;
        if (list3 == null || list3.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.s("PhotoLnSViewModel", 3, null, c.INSTANCE, 4);
            return CollectionsKt.emptyList();
        }
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            int intValue = ((Number) it.next()).intValue();
            if (intValue < size) {
                arrayList.add(list.get(intValue));
            }
        }
        return arrayList;
    }

    public static Object w(b bVar, isb isb, String str, List list, UriType uriType, boolean z, Function2 function2, Continuation continuation, int i2) {
        String str2;
        String str3;
        boolean z2;
        if ((i2 & 2) != 0) {
            str2 = (String) j21.d.getValue();
        } else {
            str2 = str;
        }
        if ((i2 & 4) != 0) {
            str3 = "LS" + uam.i() + ".png";
        } else {
            str3 = null;
        }
        if ((i2 & 64) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        return bVar.v(isb, str2, str3, list, uriType, z, z2, function2, continuation);
    }

    public static osb x(Rect rect, PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "touchPosition");
        Intrinsics.checkNotNullParameter(rect, "imageBoundingBoxOnScreen");
        int width = rect.width();
        int height = rect.height();
        if (width <= 0 || height <= 0) {
            kg8.H("PhotoLnSViewModel", 3, new n2g(width, height));
            return null;
        }
        float f2 = pointF.x;
        float f3 = (float) rect.left;
        if (f2 >= f3 && f2 <= ((float) rect.right)) {
            float f4 = pointF.y;
            float f5 = (float) rect.top;
            if (f4 >= f5 && f4 <= ((float) rect.bottom)) {
                return new osb((f2 - f3) / ((float) width), (f4 - f5) / ((float) height));
            }
        }
        kg8.H("PhotoLnSViewModel", 3, o2g.INSTANCE);
        return null;
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void b() {
        String str;
        PhotoViewModel photoViewModel = this.c;
        PhotoInputArgumentsViewModel.c value = photoViewModel.J().n.getValue();
        if (value != null) {
            str = value.C;
        } else {
            str = null;
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, tfj.b(Dispatchers.INSTANCE), null, new n1g(Intrinsics.areEqual(str, "camera"), this, null), 2, null);
        photoViewModel.M().f.observeForever(this.B);
    }

    public final void m(String str) {
        Intrinsics.checkNotNullParameter(str, "reason");
        Job job = this.f;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public final Object o(List<prb> list, Continuation<? super Bitmap> continuation) {
        boolean z;
        Rect rect;
        Rect rect2;
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(continuation));
        if (list.isEmpty()) {
            kg8.H("PhotoLnSViewModel", 3, d.INSTANCE);
            safeContinuation.resumeWith(Result.m99constructorimpl(null));
        } else {
            List<prb> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            for (prb prb : list2) {
                arrayList.add(new zob(prb.f8628a, tue.a(prb.b), 0, prb.c));
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                zob zob = (zob) it.next();
                if (!zob.b.isEmpty()) {
                    Rect rect3 = zob.b;
                    if (rect3.left >= 0) {
                        if (rect3.top < 0) {
                        }
                    }
                }
                z = false;
            }
            z = true;
            if (!z) {
                kg8.H("PhotoLnSViewModel", 3, e.INSTANCE);
                safeContinuation.resumeWith(Result.m99constructorimpl(null));
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                g gVar = new g(safeContinuation);
                Intrinsics.checkNotNullParameter(arrayList, "selectedConstraintSubjects");
                Intrinsics.checkNotNullParameter(gVar, "onComposeListener");
                this.e.getClass();
                Intrinsics.checkNotNullParameter(arrayList, "selectedConstraintSubjects");
                Intrinsics.checkNotNullParameter(gVar, "onComposeListener");
                if (arrayList.isEmpty()) {
                    gVar.invoke((g) ComposeResultCode.COMPOSE_FAIL, (ComposeResultCode) "selectedConstraintSubjects is empty", (String) null);
                } else {
                    Intrinsics.checkNotNullParameter(arrayList, "selectedSubjects");
                    if (arrayList.isEmpty()) {
                        rect = new Rect();
                    } else {
                        rect = new Rect();
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            Drawable drawable = (Drawable) it2.next();
                            if (drawable instanceof zob) {
                                rect2 = ((zob) drawable).b;
                            } else {
                                rect2 = drawable.getBounds();
                                Intrinsics.checkNotNullExpressionValue(rect2, "getBounds(...)");
                            }
                            rect.union(rect2);
                        }
                    }
                    if (rect.left < 0 || rect.top < 0 || rect.isEmpty()) {
                        gVar.invoke((g) ComposeResultCode.COMPOSE_FAIL, (ComposeResultCode) ("combinedConstraintRect: " + rect), (String) null);
                    } else {
                        Bitmap createBitmap = Bitmap.createBitmap(rect.width(), rect.height(), Bitmap.Config.ARGB_8888);
                        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
                        createBitmap.setHasAlpha(true);
                        Canvas canvas = new Canvas(createBitmap);
                        canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                        canvas.translate(-((float) rect.left), -((float) rect.top));
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            ((Drawable) it3.next()).draw(canvas);
                        }
                        gVar.invoke((g) ComposeResultCode.COMPOSE_SUCCESS, (ComposeResultCode) null, (Object) createBitmap);
                    }
                }
                kg8.c("PhotoLnSViewModel", 3, new f(System.currentTimeMillis() - currentTimeMillis));
            }
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.oplus.aiunit.vision.lyg, com.oplus.aiunit.vision.gla
    public final void onDestroy() {
        m("onDestroy");
        this.c.M().f.removeObserver(this.B);
        Deferred<opb> deferred = this.g;
        if (deferred != null) {
            Job.DefaultImpls.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
        }
        Job job = this.h;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, tfj.b(Dispatchers.INSTANCE), null, new s(this, null), 2, null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object p(com.oplus.aiunit.vision.qlc r14, com.oplus.aiunit.vision.isb r15, java.util.List<com.oplus.aiunit.vision.prb> r16, kotlin.coroutines.Continuation<? super com.oplus.aiunit.vision.opb> r17) {
        /*
            r13 = this;
            r6 = r13
            r0 = r17
            boolean r1 = r0 instanceof com.oplus.gallery.photo_page.viewmodel.liftandshift.b.h
            if (r1 == 0) goto L_0x0016
            r1 = r0
            com.oplus.gallery.photo_page.viewmodel.liftandshift.b$h r1 = (com.oplus.gallery.photo_page.viewmodel.liftandshift.b.h) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0016
            int r2 = r2 - r3
            r1.label = r2
            goto L_0x001b
        L_0x0016:
            com.oplus.gallery.photo_page.viewmodel.liftandshift.b$h r1 = new com.oplus.gallery.photo_page.viewmodel.liftandshift.b$h
            r1.<init>(r13, r0)
        L_0x001b:
            r7 = r1
            java.lang.Object r0 = r7.result
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 3
            java.lang.String r3 = "PhotoLnSViewModel"
            r4 = 2
            r9 = 1
            if (r1 == 0) goto L_0x003f
            if (r1 == r9) goto L_0x003b
            if (r1 != r4) goto L_0x0033
            kotlin.ResultKt.throwOnFailure(r0)
            goto L_0x008e
        L_0x0033:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x003b:
            kotlin.ResultKt.throwOnFailure(r0)
            goto L_0x0080
        L_0x003f:
            kotlin.ResultKt.throwOnFailure(r0)
            kotlinx.coroutines.Deferred<com.oplus.aiunit.vision.opb> r0 = r6.g
            r1 = 0
            if (r0 == 0) goto L_0x004e
            boolean r0 = r0.isActive()
            if (r0 != r9) goto L_0x004e
            r1 = r9
        L_0x004e:
            r0 = 0
            if (r1 != 0) goto L_0x0081
            com.oplus.gallery.photo_page.viewmodel.liftandshift.b$i r1 = com.oplus.gallery.photo_page.viewmodel.liftandshift.b.i.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r3, r2, r1)
            kotlinx.coroutines.Deferred<com.oplus.aiunit.vision.opb> r1 = r6.g
            if (r1 == 0) goto L_0x005d
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r1, r0, r9, r0)
        L_0x005d:
            kotlinx.coroutines.CoroutineDispatcher r10 = kotlinx.coroutines.Dispatchers.getIO()
            r11 = 0
            com.oplus.gallery.photo_page.viewmodel.liftandshift.b$j r12 = new com.oplus.gallery.photo_page.viewmodel.liftandshift.b$j
            r5 = 0
            r0 = r12
            r1 = r13
            r2 = r16
            r3 = r14
            r4 = r15
            r0.<init>(r1, r2, r3, r4, r5)
            r4 = 2
            r0 = r13
            r1 = r10
            r2 = r11
            r3 = r12
            kotlinx.coroutines.Deferred r0 = kotlinx.coroutines.BuildersKt.async$default(r0, r1, r2, r3, r4, r5)
            r7.label = r9
            java.lang.Object r0 = r0.await(r7)
            if (r0 != r8) goto L_0x0080
            return r8
        L_0x0080:
            return r0
        L_0x0081:
            kotlinx.coroutines.Deferred<com.oplus.aiunit.vision.opb> r1 = r6.g
            if (r1 == 0) goto L_0x0090
            r7.label = r4
            java.lang.Object r0 = r1.await(r7)
            if (r0 != r8) goto L_0x008e
            return r8
        L_0x008e:
            com.oplus.aiunit.vision.opb r0 = (com.oplus.aiunit.vision.opb) r0
        L_0x0090:
            com.oplus.gallery.photo_page.viewmodel.liftandshift.b$k r1 = com.oplus.gallery.photo_page.viewmodel.liftandshift.b.k.INSTANCE
            com.oplus.aiunit.vision.kg8.c(r3, r2, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.liftandshift.b.p(com.oplus.aiunit.vision.qlc, com.oplus.aiunit.vision.isb, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final qlc q() {
        return this.d.invoke(Integer.valueOf(e7j.g(this.c.H())));
    }

    public final umb r() {
        return (umb) this.y.getValue();
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00d0  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object t(com.oplus.aiunit.vision.isb r15, boolean r16, kotlin.coroutines.Continuation<? super java.util.List<com.oplus.aiunit.vision.prb>> r17) {
        /*
        // Method dump skipped, instructions count: 272
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.liftandshift.b.t(com.oplus.aiunit.vision.isb, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Size u(ThumbImageType thumbImageType, Size size) {
        int i2;
        int c2 = xsk.c(size);
        if (C0889b.f14615a[thumbImageType.ordinal()] == 1) {
            i2 = 4096;
        } else {
            i2 = VideoUtils.VIDEO_RESOLUTION_1280;
        }
        int min = Math.min(c2, i2);
        ((mpb) this.z.getValue()).getClass();
        Intrinsics.checkNotNullParameter(size, "originSize");
        if (min <= 0 || xsk.c(size) <= min) {
            return size;
        }
        float c3 = ((float) min) / ((float) xsk.c(size));
        return new Size((int) (((float) size.getWidth()) * c3), (int) (((float) size.getHeight()) * c3));
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002e  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00ba  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0133 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0134  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x013b  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0191 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0192  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0197  */
    @android.annotation.SuppressLint({"LongParameterList"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object v(com.oplus.aiunit.vision.isb r19, java.lang.String r20, java.lang.String r21, java.util.List<java.lang.Integer> r22, com.oplus.gallery.standard_lib.file.UriType r23, boolean r24, boolean r25, kotlin.jvm.functions.Function2<? super android.graphics.Bitmap, ? super com.oplus.aiunit.vision.rrb, kotlin.Unit> r26, kotlin.coroutines.Continuation<? super kotlin.Unit> r27) {
        /*
        // Method dump skipped, instructions count: 435
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.liftandshift.b.v(com.oplus.aiunit.vision.isb, java.lang.String, java.lang.String, java.util.List, com.oplus.gallery.standard_lib.file.UriType, boolean, boolean, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
