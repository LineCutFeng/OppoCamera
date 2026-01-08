package com.oplus.aiunit.vision;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.util.Rational;
import android.util.Size;
import com.meicam.sdk.NvsARFaceContext;
import com.meicam.sdk.NvsVideoClip;
import com.meicam.sdk.NvsVideoFx;
import com.oplus.aiunit.vision.cdn;
import com.oplus.aiunit.vision.cln;
import com.oplus.aiunit.vision.pgn;
import com.oplus.aiunit.vision.syn;
import com.oplus.aiunit.vision.ycn;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.foundation.opengl.transform.AxisAngleTransform;
import com.oplus.gallery.foundation.opengl.transform.Matrix;
import com.oplus.gallery.foundation.opengl2.texture.TexConfig;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.framework.abilities.editing.effect.AvEffect;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.base.SizeChangeFrom;
import com.oplus.gallery.photoeditor.editingvvm.olive.edit.engine.timeline.track.TrackType;
import com.oplus.gallery.photoeditor.editingvvm.preview.d;
import com.oplus.gallery.photoeditor.editingvvm.transform.Ratio;
import com.oplus.gallery.photoeditor.editingvvm.transform.RotateOrientation;
import com.oplus.gallery.videoeditor.utils.VideoResolutionType;
import com.oplus.gallery.videoeditorpage.resource.manager.filter.VideoFilterConstant;
import com.oplus.tblplayer.monitor.ErrorCode;
import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import com.oplus.tbluniformeditor.plugins.filter.data.Const;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.LongRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: VideoEditVM.kt */
@SourceDebugExtension({"SMAP\nVideoEditVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/vm/VideoEditVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 6 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1431:1\n1#2:1432\n46#3,3:1433\n1747#4,2:1436\n1747#4,3:1438\n1749#4:1441\n1855#4,2:1446\n800#4,11:1448\n1855#4,2:1459\n29#5:1442\n29#5:1444\n81#6:1443\n81#6:1445\n*S KotlinDebug\n*F\n+ 1 VideoEditVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/vm/VideoEditVM\n*L\n576#1:1433,3\n618#1:1436,2\n620#1:1438,3\n618#1:1441\n915#1:1446,2\n916#1:1448,11\n916#1:1459,2\n635#1:1442\n680#1:1444\n635#1:1443\n680#1:1445\n*E\n"})
/* loaded from: classes10.dex */
public final class cdn extends s96 {
    public static final List<Integer> U;
    public qg6 R;
    public Size S;
    public Job T;
    public ven f;
    public k8i<ioa> g;
    public k8i<Boolean> h;
    public k8i<RectF> i;
    public k8i<mpa> j;
    public k8i<Integer> k;
    public k8i<Boolean> l;
    public Integer m;
    public String n;
    public volatile boolean o;
    public volatile boolean p;
    public yde q;
    public volatile boolean r;
    public k8i<ryk> v;
    public jvd w;
    public final Lazy s = LazyKt.lazy(f.INSTANCE);
    public final Lazy t = LazyKt.lazy(new q(this));
    public final r u = new r(this);
    public final adn x = new adn(this);
    public final h y = new h(this);
    public final Lazy z = LazyKt.lazy(new b(this));
    public final s A = new s(this);
    public final j B = new j(this);
    public final c C = new c(this);
    public final m D = new m(this);
    public final e E = new e(this);
    public final d F = new d(this);
    public final g G = new g(this);
    public final k H = new k(this);
    public final l O = new l(this);
    public final n P = new n(this);
    public final i Q = new i(this);

    /* compiled from: VideoEditVM.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2744a;

        static {
            int[] iArr = new int[SizeChangeFrom.values().length];
            try {
                iArr[SizeChangeFrom.TRANSFORM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SizeChangeFrom.REMOVE_WATERMARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2744a = iArr;
        }
    }

    /* compiled from: VideoEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<mth> {
        final /* synthetic */ cdn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(cdn cdn) {
            super(0);
            this.this$0 = cdn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final mth invoke() {
            cdn cdn = this.this$0;
            List<Integer> list = cdn.U;
            xpa xpa = cdn.c;
            if (xpa != null) {
                return (mth) han.b(xpa, "PreviewVM/PreviewAnimationProperties");
            }
            return null;
        }
    }

    /* compiled from: VideoEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class c extends irk<gv, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ cdn f2745a;

        public c(cdn cdn) {
            this.f2745a = cdn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(gv gvVar) {
            gv gvVar2 = gvVar;
            Intrinsics.checkNotNullParameter(gvVar2, BusinessConstants.PARAM_ARG);
            cdn cdn = this.f2745a;
            if (!Intrinsics.areEqual(cdn.q, gvVar2)) {
                cdn.u(gvVar2);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: VideoEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class d extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ cdn f2746a;

        public d(cdn cdn) {
            this.f2746a = cdn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            e1b e1b;
            fgn fgn;
            boolean booleanValue = bool.booleanValue();
            cdn cdn = this.f2746a;
            if (booleanValue) {
                cdn.w(new Rational(30, 1), 2);
            } else {
                ven ven = cdn.f;
                if (!(ven == null || (e1b = ven.h) == null || (fgn = e1b.c.f4582a) == null)) {
                    cdn.w(fgn.d, 1);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: VideoEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class e extends irk<nwd, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ cdn f2747a;

        public e(cdn cdn) {
            this.f2747a = cdn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(nwd nwd) {
            int i;
            char c;
            opd opd;
            mpa mpa;
            qlc qlc;
            boolean z;
            boolean z2;
            nwd nwd2 = nwd;
            Intrinsics.checkNotNullParameter(nwd2, BusinessConstants.PARAM_ARG);
            cdn cdn = this.f2747a;
            cdn.getClass();
            boolean z3 = false;
            char c2 = 4;
            boolean e = bq4.e("feature_is_support_save_olive", false, 4);
            Function1<Boolean, Unit> function1 = nwd2.b;
            if (!e) {
                function1.invoke(Boolean.TRUE);
            } else {
                if (bi8.C()) {
                    i = R$array.picture3d_editor_array_support_olive_state_id;
                } else {
                    i = R$array.picture3d_editor_array_support_olive_remove_filter_state_id;
                }
                Application application = cdn.d;
                int[] b = ResourceUtils.b(i, application);
                Intrinsics.checkNotNullExpressionValue(b, "getResourceIdArrays(...)");
                List<Integer> list = ArraysKt.toList(b);
                int[] b2 = ResourceUtils.b(R$array.picture3d_editor_array_support_pro_xdr_state_id, application);
                Intrinsics.checkNotNullExpressionValue(b2, "getResourceIdArrays(...)");
                List<Integer> list2 = ArraysKt.toList(b2);
                int i2 = nwd2.f7812a;
                if (list.contains(Integer.valueOf(i2))) {
                    c = 2;
                } else {
                    c = 0;
                }
                if (!list2.contains(Integer.valueOf(i2))) {
                    c2 = 0;
                }
                int i3 = c | c2;
                xpa xpa = cdn.c;
                if (xpa != null) {
                    opd = (opd) han.b(xpa, "InputArgumentsVM/OLivePhotoDataSource");
                } else {
                    opd = null;
                }
                if (xpa != null) {
                    mpa = (mpa) han.b(xpa, "VideoEditVM/OliveVideoEngine");
                } else {
                    mpa = null;
                }
                if (xpa != null) {
                    qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem");
                } else {
                    qlc = null;
                }
                if ((i3 & 2) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (qlc == null || !vlc.r(qlc)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if ((z2 || cdn.f9810a.b.B(NvsARFaceContext.NvsARFaceContextDetectActionCallback.ACTION_TYPE_HAND_BLESS)) && (opd == null || mpa == null)) {
                        z3 = true;
                    }
                    if (!z3 || i2 == R$id.strategy_ai_assistant) {
                        function1.invoke(Boolean.TRUE);
                    } else {
                        function1.invoke(Boolean.FALSE);
                        if (xpa != null) {
                            han.e(xpa, "NotificationVM/NotificationAction", new NotificationAction.ToastAction(Integer.valueOf(R$string.picture3d_editor_olive_photo_error_hint_broken), null, null, 6));
                        }
                    }
                } else {
                    function1.invoke(Boolean.TRUE);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: VideoEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_save_olive", false, 4));
        }
    }

    /* compiled from: VideoEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class g extends n67<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ cdn f2748a;

        public g(cdn cdn) {
            this.f2748a = cdn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // com.oplus.aiunit.vision.n67
        public final Boolean b() {
            fgn fgn;
            Size size;
            Size c;
            ven ven = this.f2748a.f;
            if (ven == null) {
                return Boolean.FALSE;
            }
            e1b e1b = ven.h;
            if (e1b == null || (fgn = e1b.c.f4582a) == null || (size = fgn.b) == null) {
                return Boolean.FALSE;
            }
            if (e1b == null || (c = e1b.c()) == null) {
                return Boolean.FALSE;
            }
            return Boolean.valueOf(!Intrinsics.areEqual(size, c));
        }
    }

    /* compiled from: VideoEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<opd, Unit> {
        final /* synthetic */ cdn this$0;

        /* compiled from: VideoEditVM.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.vm.VideoEditVM$oliveDataSourceObserver$1$1", f = "VideoEditVM.kt", i = {0, 0}, l = {Constant.CODE_COMPLETE_RESULT_NULL}, m = "invokeSuspend", n = {"$this$launch", "subscribeTask"}, s = {"L$0", "L$1"})
        @SourceDebugExtension({"SMAP\nVideoEditVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/vm/VideoEditVM$oliveDataSourceObserver$1$1\n+ 2 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n*L\n1#1,1431:1\n45#2,4:1432\n*S KotlinDebug\n*F\n+ 1 VideoEditVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/vm/VideoEditVM$oliveDataSourceObserver$1$1\n*L\n352#1:1432,4\n*E\n"})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ opd $it;
            private /* synthetic */ Object L$0;
            Object L$1;
            int label;
            final /* synthetic */ cdn this$0;

            /* compiled from: VideoEditVM.kt */
            @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.vm.VideoEditVM$oliveDataSourceObserver$1$1$1", f = "VideoEditVM.kt", i = {0}, l = {1432}, m = "invokeSuspend", n = {"$this$withTimeoutOrNull"}, s = {"L$0"})
            @SourceDebugExtension({"SMAP\nVideoEditVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoEditVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/vm/VideoEditVM$oliveDataSourceObserver$1$1$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,1431:1\n314#2,11:1432\n*S KotlinDebug\n*F\n+ 1 VideoEditVM.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/edit/vm/VideoEditVM$oliveDataSourceObserver$1$1$1\n*L\n342#1:1432,11\n*E\n"})
            /* renamed from: com.oplus.aiunit.vision.cdn$h$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0128a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Ref.ObjectRef<dy2> $subscribeTask;
                private /* synthetic */ Object L$0;
                Object L$1;
                Object L$2;
                int label;
                final /* synthetic */ cdn this$0;

                /* compiled from: VideoEditVM.kt */
                @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.vm.VideoEditVM$oliveDataSourceObserver$1$1$1$1$1", f = "VideoEditVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.oplus.aiunit.vision.cdn$h$a$a$a  reason: collision with other inner class name */
                /* loaded from: classes10.dex */
                public static final class C0129a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ CancellableContinuation<Unit> $continuation;
                    final /* synthetic */ Ref.ObjectRef<dy2> $subscribeTask;
                    private /* synthetic */ Object L$0;
                    int label;
                    final /* synthetic */ cdn this$0;

                    /* compiled from: VideoEditVM.kt */
                    /* renamed from: com.oplus.aiunit.vision.cdn$h$a$a$a$a  reason: collision with other inner class name */
                    /* loaded from: classes10.dex */
                    public static final class C0130a extends Lambda implements Function1<com.oplus.gallery.photoeditor.editingvvm.preview.d, Unit> {
                        final /* synthetic */ CoroutineScope $$this$launch;
                        final /* synthetic */ CancellableContinuation<Unit> $continuation;
                        final /* synthetic */ Ref.ObjectRef<dy2> $subscribeTask;

                        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlinx.coroutines.CancellableContinuation<? super kotlin.Unit> */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                        public C0130a(CoroutineScope coroutineScope, CancellableContinuation<? super Unit> cancellableContinuation, Ref.ObjectRef<dy2> objectRef) {
                            super(1);
                            this.$$this$launch = coroutineScope;
                            this.$continuation = cancellableContinuation;
                            this.$subscribeTask = objectRef;
                        }

                        /* Return type fixed from 'java.lang.Object' to match base method */
                        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(com.oplus.gallery.photoeditor.editingvvm.preview.d dVar) {
                            invoke(dVar);
                            return Unit.INSTANCE;
                        }

                        public final void invoke(com.oplus.gallery.photoeditor.editingvvm.preview.d dVar) {
                            Intrinsics.checkNotNullParameter(dVar, "it");
                            if (CoroutineScopeKt.isActive(this.$$this$launch) && Intrinsics.areEqual(dVar, d.a.f14998a)) {
                                CancellableContinuation<Unit> cancellableContinuation = this.$continuation;
                                Result.Companion companion = Result.Companion;
                                cancellableContinuation.resumeWith(Result.m99constructorimpl(Unit.INSTANCE));
                                this.$subscribeTask.element = null;
                            }
                        }
                    }

                    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: kotlinx.coroutines.CancellableContinuation<? super kotlin.Unit> */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0129a(Ref.ObjectRef<dy2> objectRef, cdn cdn, CancellableContinuation<? super Unit> cancellableContinuation, Continuation<? super C0129a> continuation) {
                        super(2, continuation);
                        this.$subscribeTask = objectRef;
                        this.this$0 = cdn;
                        this.$continuation = cancellableContinuation;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0129a aVar = new C0129a(this.$subscribeTask, this.this$0, this.$continuation, continuation);
                        aVar.L$0 = obj;
                        return aVar;
                    }

                    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: T */
                    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: T */
                    /* JADX DEBUG: Multi-variable search result rejected for r3v8, resolved type: T */
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        T t;
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                            ResultKt.throwOnFailure(obj);
                            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                            Ref.ObjectRef<dy2> objectRef = this.$subscribeTask;
                            cdn cdn = this.this$0;
                            List<Integer> list = cdn.U;
                            xpa xpa = cdn.c;
                            if (xpa != null) {
                                t = han.j(xpa, "PreviewVM/PreviewAnimationState", new C0130a(coroutineScope, this.$continuation, objectRef));
                            } else {
                                t = 0;
                            }
                            objectRef.element = t;
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((C0129a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0128a(Ref.ObjectRef<dy2> objectRef, cdn cdn, Continuation<? super C0128a> continuation) {
                    super(2, continuation);
                    this.$subscribeTask = objectRef;
                    this.this$0 = cdn;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0128a aVar = new C0128a(this.$subscribeTask, this.this$0, continuation);
                    aVar.L$0 = obj;
                    return aVar;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                        Ref.ObjectRef<dy2> objectRef = this.$subscribeTask;
                        cdn cdn = this.this$0;
                        this.L$0 = coroutineScope;
                        this.L$1 = objectRef;
                        this.L$2 = cdn;
                        this.label = 1;
                        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(this), 1);
                        cancellableContinuationImpl.initCancellability();
                        Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new C0129a(objectRef, cdn, cancellableContinuationImpl, null), 2, null);
                        Object result = cancellableContinuationImpl.getResult();
                        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            DebugProbesKt.probeCoroutineSuspended(this);
                        }
                        if (result == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i == 1) {
                        cdn cdn2 = (cdn) this.L$2;
                        Ref.ObjectRef objectRef2 = (Ref.ObjectRef) this.L$1;
                        CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    return Unit.INSTANCE;
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0128a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* compiled from: VideoEditVM.kt */
            @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.vm.VideoEditVM$oliveDataSourceObserver$1$1$2", f = "VideoEditVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* loaded from: classes10.dex */
            public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Ref.ObjectRef<dy2> $subscribeTask;
                int label;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(Ref.ObjectRef<dy2> objectRef, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.$subscribeTask = objectRef;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.$subscribeTask, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        dy2 dy2 = this.$subscribeTask.element;
                        if (dy2 != null) {
                            dy2.cancel();
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(cdn cdn, opd opd, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = cdn;
                this.$it = opd;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.this$0, this.$it, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            /* JADX INFO: finally extract failed */
            /* JADX WARNING: Removed duplicated region for block: B:100:0x031d  */
            /* JADX WARNING: Removed duplicated region for block: B:135:0x03b1  */
            /* JADX WARNING: Removed duplicated region for block: B:136:0x03b4  */
            /* JADX WARNING: Removed duplicated region for block: B:170:0x0435  */
            /* JADX WARNING: Removed duplicated region for block: B:249:0x0566  */
            /* JADX WARNING: Removed duplicated region for block: B:252:0x0572  */
            /* JADX WARNING: Removed duplicated region for block: B:258:0x058e  */
            /* JADX WARNING: Removed duplicated region for block: B:271:0x05ad  */
            /* JADX WARNING: Removed duplicated region for block: B:296:0x03a5 A[SYNTHETIC] */
            /* JADX WARNING: Removed duplicated region for block: B:99:0x0314  */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public final java.lang.Object invokeSuspend(java.lang.Object r31) {
                /*
                // Method dump skipped, instructions count: 1506
                */
                throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cdn.h.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(cdn cdn) {
            super(1);
            this.this$0 = cdn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(opd opd) {
            invoke(opd);
            return Unit.INSTANCE;
        }

        public final void invoke(opd opd) {
            Intrinsics.checkNotNullParameter(opd, "it");
            cdn cdn = this.this$0;
            Job unused = BuildersKt__Builders_commonKt.launch$default(cdn, null, null, new a(cdn, opd, null), 3, null);
        }
    }

    /* compiled from: VideoEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class i extends irk<com.oplus.gallery.photoeditor.editingvvm.preview.b, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ cdn f2749a;

        public i(cdn cdn) {
            this.f2749a = cdn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        /* JADX WARNING: Removed duplicated region for block: B:60:0x00db  */
        /* JADX WARNING: Removed duplicated region for block: B:98:0x01ac  */
        @Override // com.oplus.aiunit.vision.irk
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Boolean b(com.oplus.gallery.photoeditor.editingvvm.preview.b r12) {
            /*
            // Method dump skipped, instructions count: 452
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cdn.i.b(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: VideoEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function1<xde, Unit> {
        final /* synthetic */ cdn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(cdn cdn) {
            super(1);
            this.this$0 = cdn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(xde xde) {
            invoke(xde);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Removed duplicated region for block: B:15:0x0039  */
        /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.xde r4) {
            /*
                r3 = this;
                java.lang.String r0 = "it"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                com.oplus.aiunit.vision.cdn r3 = r3.this$0
                java.util.List<java.lang.Integer> r0 = com.oplus.aiunit.vision.cdn.U
                r3.getClass()
                java.lang.String r0 = "feature_is_support_project_save"
                r1 = 0
                r2 = 4
                boolean r0 = com.oplus.aiunit.vision.bq4.e(r0, r1, r2)
                r1 = 3
                java.lang.String r2 = "VideoEditVM"
                if (r0 != 0) goto L_0x001f
                java.lang.String r4 = "getMemoRecords not support_project_save"
                com.oplus.aiunit.vision.kg8.b(r2, r1, r4)
                goto L_0x0036
            L_0x001f:
                boolean r0 = r4.b
                if (r0 != 0) goto L_0x0029
                java.lang.String r4 = "getMemoRecords not hasRecoverEffects"
                com.oplus.aiunit.vision.kg8.b(r2, r1, r4)
                goto L_0x0036
            L_0x0029:
                com.oplus.aiunit.vision.oa3 r4 = r4.c
                if (r4 == 0) goto L_0x0031
                java.util.List<com.oplus.aiunit.vision.yde> r4 = r4.b
                if (r4 != 0) goto L_0x0037
            L_0x0031:
                java.lang.String r4 = "getMemoRecords operatingMemo  recoverDataSource records is null"
                com.oplus.aiunit.vision.kg8.b(r2, r1, r4)
            L_0x0036:
                r4 = 0
            L_0x0037:
                if (r4 == 0) goto L_0x004a
                com.oplus.aiunit.vision.xpa r4 = r3.c
                if (r4 == 0) goto L_0x0044
                com.oplus.aiunit.vision.cdn$j r0 = r3.B
                java.lang.String r1 = "OperatingVM/OperatingMemo"
                r4.h(r1, r0)
            L_0x0044:
                r4 = 1
                java.lang.String r0 = "onOperatingMemoChanged"
                r3.q(r0, r4)
            L_0x004a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cdn.j.invoke(com.oplus.aiunit.vision.xde):void");
        }
    }

    /* compiled from: VideoEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function1<cee, Unit> {
        final /* synthetic */ cdn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(cdn cdn) {
            super(1);
            this.this$0 = cdn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(cee cee) {
            invoke(cee);
            return Unit.INSTANCE;
        }

        public final void invoke(cee cee) {
            syn syn;
            Intrinsics.checkNotNullParameter(cee, "it");
            cdn cdn = this.this$0;
            List<Integer> list = cdn.U;
            cdn.getClass();
            boolean areEqual = Intrinsics.areEqual(cee.b, "enterSubpage");
            yde yde = cee.f2759a;
            if (areEqual) {
                Intrinsics.checkNotNull(yde, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkRecord");
                syn syn2 = (syn) yde;
                cwc<Bitmap> cwc = syn.n;
                syn = syn.a.b(syn2.k, syn2.l, null);
            } else {
                Intrinsics.checkNotNull(yde, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkRecord");
                syn = (syn) yde;
            }
            cdn.A(syn);
        }
    }

    /* compiled from: VideoEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function1<syn, Unit> {
        final /* synthetic */ cdn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(cdn cdn) {
            super(1);
            this.this$0 = cdn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(syn syn) {
            invoke(syn);
            return Unit.INSTANCE;
        }

        public final void invoke(syn syn) {
            Intrinsics.checkNotNullParameter(syn, "it");
            cdn cdn = this.this$0;
            List<Integer> list = cdn.U;
            cdn.A(syn);
        }
    }

    /* compiled from: VideoEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class m extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ cdn f2750a;

        public m(cdn cdn) {
            this.f2750a = cdn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            boolean z;
            qlc qlc;
            boolean booleanValue = bool.booleanValue();
            cdn cdn = this.f2750a;
            xpa xpa = cdn.c;
            if (xpa == null || (qlc = (qlc) han.b(xpa, "InputArgumentsVM/MediaItem")) == null || vlc.r(qlc)) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                tqm o = cdn.o();
                if (booleanValue) {
                    cdn.y(o);
                }
                cdn.q = o;
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: VideoEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isAddWatermark;
        final /* synthetic */ boolean $isFrameTypeWatermark;
        final /* synthetic */ syn $record;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(boolean z, boolean z2, syn syn) {
            super(0);
            this.$isAddWatermark = z;
            this.$isFrameTypeWatermark = z2;
            this.$record = syn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[setWatermarkEffect] isAddWatermark=");
            sb.append(this.$isAddWatermark);
            sb.append(", isFrameType=");
            sb.append(this.$isFrameTypeWatermark);
            sb.append(", isAdd=");
            syn syn = this.$record;
            sb.append(syn != null ? Boolean.valueOf(syn.o()) : null);
            return sb.toString();
        }
    }

    /* compiled from: VideoEditVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.vm.VideoEditVM$setWatermarkEffect$2", f = "VideoEditVM.kt", i = {0}, l = {ErrorCode.REASON_DS_HTTP_INVALID_CONTENT}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    /* loaded from: classes10.dex */
    public static final class p extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $actionFlag;
        final /* synthetic */ syn $record;
        final /* synthetic */ int $recordHashCode;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ cdn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(cdn cdn, syn syn, int i, String str, Continuation<? super p> continuation) {
            super(2, continuation);
            this.this$0 = cdn;
            this.$record = syn;
            this.$recordHashCode = i;
            this.$actionFlag = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            p pVar = new p(this.this$0, this.$record, this.$recordHashCode, this.$actionFlag, continuation);
            pVar.L$0 = obj;
            return pVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            cln cln;
            CoroutineScope coroutineScope;
            Integer num;
            RectF rectF;
            cln.a aVar;
            m16 m16;
            zqn zqn;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                qg6 qg6 = this.this$0.R;
                if (qg6 == null || (zqn = (zqn) qg6.h.getValue()) == null) {
                    coroutineScope = coroutineScope2;
                    cln = null;
                    if (cln != null || !CoroutineScopeKt.isActive(coroutineScope)) {
                        kg8.b("VideoEditVM", 3, "[setWatermarkEffect] this job is canceled");
                        int i2 = this.$recordHashCode;
                        num = this.this$0.m;
                        if (num != null && i2 == num.intValue()) {
                            this.this$0.B(null);
                        }
                        return Unit.INSTANCE;
                    } else if (!Intrinsics.areEqual(this.this$0.n, this.$actionFlag)) {
                        kg8.G(3, "VideoEditVM", "[setWatermarkEffect] current action has been changed, skipping addWatermark.");
                        int i3 = this.$recordHashCode;
                        Integer num2 = this.this$0.m;
                        if (num2 != null && i3 == num2.intValue()) {
                            this.this$0.B(null);
                        }
                        return Unit.INSTANCE;
                    } else {
                        ven ven = this.this$0.f;
                        if (ven == null || (m16 = ven.g) == null) {
                            rectF = null;
                        } else {
                            rectF = m16.G0(cln);
                        }
                        if (cln instanceof cln.a) {
                            aVar = (cln.a) cln;
                        } else {
                            aVar = null;
                        }
                        if (aVar != null) {
                            cdn cdn = this.this$0;
                            int i4 = this.$recordHashCode;
                            cdn.getClass();
                            kg8.b("VideoEditVM", 3, "[updateVideoDisplayRect] videoDisplayRectF: " + rectF);
                            k8i<RectF> k8i = cdn.i;
                            if (k8i != null) {
                                k8i.a(rectF);
                            }
                            cdn.t(rectF);
                            Integer num3 = cdn.m;
                            if (num3 != null && i4 == num3.intValue()) {
                                cdn.B(null);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                } else {
                    syn syn = this.$record;
                    Size size = this.this$0.S;
                    this.L$0 = coroutineScope2;
                    this.label = 1;
                    Object a2 = zqn.a(syn, size, this);
                    if (a2 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    coroutineScope = coroutineScope2;
                    obj = a2;
                }
            } else if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cln = (cln) obj;
            if (cln != null) {
            }
            kg8.b("VideoEditVM", 3, "[setWatermarkEffect] this job is canceled");
            int i2 = this.$recordHashCode;
            num = this.this$0.m;
            if (num != null) {
                this.this$0.B(null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((p) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: VideoEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<gyk> {
        final /* synthetic */ cdn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(cdn cdn) {
            super(0);
            this.this$0 = cdn;
        }

        @Override // kotlin.jvm.functions.Function0
        public final gyk invoke() {
            return new gyk(this.this$0);
        }
    }

    /* compiled from: VideoEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class r extends irk<Boolean, Unit> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ cdn f2751a;

        public r(cdn cdn) {
            this.f2751a = cdn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // com.oplus.aiunit.vision.irk
        public final Unit b(Boolean bool) {
            ((gyk) this.f2751a.t.getValue()).a(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    /* compiled from: VideoEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function1<cee, Unit> {
        final /* synthetic */ cdn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(cdn cdn) {
            super(1);
            this.this$0 = cdn;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(cee cee) {
            invoke(cee);
            return Unit.INSTANCE;
        }

        /* JADX WARNING: Removed duplicated region for block: B:16:0x0049  */
        /* JADX WARNING: Removed duplicated region for block: B:17:0x0050  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x0071  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x0097  */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x00a8  */
        /* JADX WARNING: Removed duplicated region for block: B:46:0x00cf  */
        /* JADX WARNING: Removed duplicated region for block: B:49:0x00e0  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.cee r14) {
            /*
            // Method dump skipped, instructions count: 392
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cdn.s.invoke(com.oplus.aiunit.vision.cee):void");
        }
    }

    /* compiled from: VideoEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class t extends Lambda implements Function0<String> {
        final /* synthetic */ int $height;
        final /* synthetic */ int $width;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(int i, int i2) {
            super(0);
            this.$width = i;
            this.$height = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "updatePreviewTextureSize, width=" + this.$width + ", height=" + this.$height;
        }
    }

    /* compiled from: VideoEditVM.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.edit.vm.VideoEditVM$updatePreviewTextureSize$2$1", f = "VideoEditVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class u extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ mpa $videoEngine;
        final /* synthetic */ jvd $videoPreviewTexture;
        int label;
        final /* synthetic */ cdn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(jvd jvd, cdn cdn, mpa mpa, Continuation<? super u> continuation) {
            super(2, continuation);
            this.$videoPreviewTexture = jvd;
            this.this$0 = cdn;
            this.$videoEngine = mpa;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new u(this.$videoPreviewTexture, this.this$0, this.$videoEngine, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            k8i<ioa> k8i;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                SurfaceTexture m = this.$videoPreviewTexture.m();
                if (m != null) {
                    mpa mpa = this.$videoEngine;
                    jvd jvd = this.$videoPreviewTexture;
                    cdn cdn = this.this$0;
                    cbh Q = mpa.Q();
                    if (Q != null) {
                        Boxing.boxBoolean(Q.G0(m, 1));
                    }
                    adn adn = cdn.x;
                    SurfaceTexture m2 = jvd.m();
                    if (m2 != null) {
                        m2.setOnFrameAvailableListener(adn);
                    }
                }
                cdn cdn2 = this.this$0;
                jvd jvd2 = this.$videoPreviewTexture;
                if (!Intrinsics.areEqual(cdn2.w, jvd2)) {
                    jvd jvd3 = cdn2.w;
                    if (jvd3 != null) {
                        Job unused = BuildersKt__Builders_commonKt.launch$default(cdn2, null, null, new gdn(cdn2, jvd3, null), 3, null);
                    }
                    cdn2.w = jvd2;
                    cdn2.o = true;
                    if (!(jvd2 == null || (k8i = cdn2.g) == null)) {
                        k8i.a(jvd2);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((u) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        List createListBuilder = CollectionsKt.createListBuilder();
        createListBuilder.add(Integer.valueOf(R$id.strategy_editing_page));
        createListBuilder.add(Integer.valueOf(R$id.strategy_transform));
        createListBuilder.add(Integer.valueOf(R$id.strategy_adjustment));
        if (bq4.e("feature_is_support_photo_editor_watermark", false, 6)) {
            createListBuilder.add(Integer.valueOf(R$id.strategy_watermark_master));
            createListBuilder.add(Integer.valueOf(R$id.strategy_privacy_watermark_master));
            createListBuilder.add(Integer.valueOf(R$id.strategy_watermark_personalized_edit));
        }
        if (bi8.C()) {
            createListBuilder.add(Integer.valueOf(R$id.strategy_filter));
        }
        U = CollectionsKt.build(createListBuilder);
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cdn(EditingVM editingVM) {
        super(editingVM);
        Intrinsics.checkNotNullParameter(editingVM, "editingVM");
        kg8.b("VideoEditVM", 3, "init");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0048, code lost:
        if (r6 != false) goto L_0x004c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x003d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A(com.oplus.aiunit.vision.syn r12) {
        /*
        // Method dump skipped, instructions count: 238
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cdn.A(com.oplus.aiunit.vision.syn):void");
    }

    public final void B(Integer num) {
        boolean z;
        kg8.b("VideoEditVM", 3, "[updateOliveIsEditing] hashCode=" + num);
        this.m = num;
        k8i<Boolean> k8i = this.l;
        if (k8i != null) {
            if (num != null) {
                z = true;
            } else {
                z = false;
            }
            k8i.a(Boolean.valueOf(z));
        }
    }

    public final void C(int i2, int i3) {
        boolean z;
        ven ven = this.f;
        if (ven != null) {
            jvd jvd = this.w;
            boolean z2 = true;
            if (jvd == null || jvd.k != i2) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                if (jvd == null || jvd.j != i3) {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
            }
            kg8.c("VideoEditVM", 3, new t(i2, i3));
            e1b e1b = ven.h;
            if (e1b != null) {
                this.f9810a.B(new Runnable(this, i2, i3, ven) { // from class: com.oplus.aiunit.vision.bdn
                    public final /* synthetic */ cdn b;
                    public final /* synthetic */ int c;
                    public final /* synthetic */ int d;
                    public final /* synthetic */ mpa e;

                    {
                        this.b = r2;
                        this.c = r3;
                        this.d = r4;
                        this.e = r5;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        TexConfig texConfig;
                        fca fca = fca.this;
                        Intrinsics.checkNotNullParameter(fca, "$info");
                        cdn cdn = this.b;
                        Intrinsics.checkNotNullParameter(cdn, "this$0");
                        mpa mpa = this.e;
                        Intrinsics.checkNotNullParameter(mpa, "$videoEngine");
                        fgn y6 = fca.y6();
                        if (y6.e > 8) {
                            texConfig = TexConfig.RGBA_1010102;
                        } else {
                            texConfig = TexConfig.ARGB_8888;
                        }
                        cdn.getClass();
                        VideoResolutionType videoResolutionType = VideoResolutionType.R_2K;
                        int i4 = this.c;
                        int i5 = this.d;
                        double min = Math.min(((double) Math.min(videoResolutionType.getWidth(), videoResolutionType.getHeight())) / ((double) Math.min(i4, i5)), ((double) Math.max(videoResolutionType.getWidth(), videoResolutionType.getHeight())) / ((double) Math.max(i4, i5)));
                        Pair pair = new Pair(Integer.valueOf(tgc.a(Double.valueOf(((double) i4) * min))), Integer.valueOf(tgc.a(Double.valueOf(((double) i5) * min))));
                        jvd jvd2 = new jvd(((Number) pair.component1()).intValue(), ((Number) pair.component2()).intValue(), texConfig, y6.i);
                        jvd2.load();
                        Job unused = BuildersKt__Builders_commonKt.launch$default(cdn, Dispatchers.getMain(), null, new cdn.u(jvd2, cdn, mpa, null), 2, null);
                    }
                });
            }
        }
    }

    public final tqm o() {
        mth mth;
        int i2;
        int i3;
        kg8.b("VideoEditVM", 5, "generateTransformRecord");
        xpa xpa = this.c;
        if (xpa == null || (mth = (mth) han.b(xpa, "PreviewVM/PreviewAnimationProperties")) == null) {
            return new tqm(null, null, null, 0, 0, null, 0, false, null, 0, 0, false, null, null, 131071);
        }
        ftm ftm = (ftm) han.b(xpa, "TransformVM/UiState");
        if (ftm == null) {
            ftm = new ftm(null, null, null, 0, false, null, 0, false, 0, false, false, false, 65535);
        }
        Size size = (Size) han.b(xpa, "PreviewVM/SurfaceSize");
        Matrix matrix = mth.c.getDefault();
        RectF rectF = new RectF(mth.g.getDefault());
        RectF rectF2 = new RectF(mth.h);
        AxisAngleTransform compositeRotate = mth.d.getDefault().getCompositeRotate();
        RotateOrientation rotateOrientation = ftm.f;
        int i4 = ftm.g;
        Ratio ratio = ftm.i;
        List b2 = f3b.b(rectF);
        List b3 = f3b.b(rectF2);
        if (size != null) {
            i2 = size.getWidth();
        } else {
            i2 = 0;
        }
        if (size != null) {
            i3 = size.getHeight();
        } else {
            i3 = 0;
        }
        return new tqm(matrix, b2, b3, i2, i3, rotateOrientation, i4, ftm.e.isHorizontalMirror(), ratio, 0, 0, false, compositeRotate, null, 97408);
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        super.onCreate();
        xpa xpa = this.c;
        if (xpa != null) {
            han.l(xpa, "InputArgumentsVM/OLivePhotoDataSource", this.y);
            han.l(xpa, "WatermarkEditingVM/WatermarkRecordForSubpage", this.H);
            han.l(xpa, "OperatingVM/Record", this.A);
            if (p()) {
                han.l(xpa, "OperatingVM/OperatingMemo", this.B);
                han.l(xpa, "OperatingVM/WatermarkRecordRecoverEffect", this.O);
                han.l(xpa, "InputArgumentsVM/OriginWatermarkInfo", this.P);
            }
        }
        if (xpa != null) {
            xpa.o("VideoEditVM/SupportCheck", this.E);
            xpa.o("VideoEditVM/IsVideoChanged", this.G);
            xpa.o("VideoEditVM/ShouldToggleOliveVideoWhenLongPressed", this.Q);
            xpa.o("StickerVM/CheckPlayVideoFpsAndProxy", this.F);
            this.h = xpa.j(null, "PreviewVM/Invalidate");
            this.i = xpa.j(null, "WatermarkMasterVM/VideoDisplayRect");
            this.j = xpa.j(null, "VideoEditVM/OliveVideoEngine");
            this.g = xpa.j(null, "VideoEditVM/OliveVideoTexture");
            this.v = xpa.k("VideoEditVM/SlowMotion", this.u);
            this.k = xpa.j(null, "VideoEditVM/reapplyEffectState");
            this.l = xpa.j(null, "OliveVideoEditVM/IsEditing");
            if (p()) {
                xpa.o("TransformVM/OriginTransformRecord", this.D);
                xpa.o("AdjustmentVM/AdjustAuto", this.C);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.s96, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        m16 m16;
        super.onDestroy();
        ((gyk) this.t.getValue()).a(false);
        xpa xpa = this.c;
        if (xpa != null) {
            xpa.h("InputArgumentsVM/OLivePhotoDataSource", this.y);
            xpa.h("OperatingVM/Record", this.A);
            xpa.h("OperatingVM/OperatingMemo", this.B);
            xpa.h("OperatingVM/WatermarkRecordRecoverEffect", this.O);
            xpa.h("WatermarkEditingVM/WatermarkRecordForSubpage", this.H);
            xpa.h("InputArgumentsVM/OriginWatermarkInfo", this.P);
        }
        if (xpa != null) {
            xpa.b("TransformVM/OriginTransformRecord", this.D);
            xpa.b("AdjustmentVM/AdjustAuto", this.C);
            han.p(xpa, "PreviewVM/Invalidate", this.h);
            han.p(xpa, "WatermarkMasterVM/VideoDisplayRect", this.i);
            xpa.b("VideoEditVM/SupportCheck", this.E);
            xpa.b("VideoEditVM/IsVideoChanged", this.G);
            xpa.b("VideoEditVM/ShouldToggleOliveVideoWhenLongPressed", this.Q);
            han.p(xpa, "VideoEditVM/OliveVideoEngine", this.j);
            han.p(xpa, "OliveVideoEditVM/IsEditing", this.l);
            han.p(xpa, "VideoEditVM/OliveVideoTexture", this.g);
            xpa.b("StickerVM/CheckPlayVideoFpsAndProxy", this.F);
        }
        ven ven = this.f;
        if (ven != null) {
            m16 = ven.g;
        } else {
            m16 = null;
        }
        if (m16 != null) {
            m16.k = null;
        }
        if (ven != null) {
            ven.a();
        }
        this.f = null;
    }

    public final boolean p() {
        return ((Boolean) this.s.getValue()).booleanValue();
    }

    public final void q(String str, boolean z) {
        t6e t6e;
        c08 c08;
        gv gvVar;
        tqm tqm;
        syn syn;
        kg8.c("VideoEditVM", 3, new idn(z, str));
        k8i<Integer> k8i = this.k;
        if (k8i != null) {
            k8i.a(0);
        }
        xpa xpa = this.c;
        if (xpa != null) {
            t6e = (t6e) han.d(xpa, "OperatingVM/FindRecord", "OliveVideoEffect");
        } else {
            t6e = null;
        }
        x(t6e);
        A(null);
        if (xpa != null) {
            c08 = (c08) han.d(xpa, "OperatingVM/FindRecord", "FilterEffect");
        } else {
            c08 = null;
        }
        v(c08);
        if (xpa != null) {
            gvVar = (gv) han.d(xpa, "OperatingVM/FindRecord", "AdjustEffect");
        } else {
            gvVar = null;
        }
        u(gvVar);
        if (xpa != null) {
            tqm = (tqm) han.d(xpa, "OperatingVM/FindRecord", "TransformEffect");
        } else {
            tqm = null;
        }
        y(tqm);
        if (z) {
            if (xpa != null) {
                AvEffect.k0.f14113a.getClass();
                syn = (syn) han.d(xpa, "OperatingVM/FindRecord", AvEffect.k0.b);
            } else {
                syn = null;
            }
            if (syn == null) {
                r();
            } else {
                A(syn);
            }
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getIO(), null, new jdn(this, null), 2, null);
    }

    public final void r() {
        jsn jsn;
        jsn jsn2;
        w5f w5f;
        boolean z;
        syn syn;
        xpa xpa = this.c;
        if (xpa != null) {
            jsn = (jsn) han.b(xpa, "InputArgumentsVM/OriginWatermarkInfo");
        } else {
            jsn = null;
        }
        if (xpa == null || (jsn2 = (jsn) han.b(xpa, "OperatingVM/UpdateWatermarkEffect")) == null) {
            if (xpa != null) {
                jsn2 = (jsn) han.b(xpa, "OperatingVM/RecoverWatermarkEffect");
            } else {
                jsn2 = null;
            }
        }
        if (xpa == null || (w5f = (w5f) han.b(xpa, "InputArgumentsVM/PhoneInfo")) == null) {
            w5f = new w5f((String) null, false, false, false, false, 0, 127);
        }
        if (jsn2 == null || !jsn2.i()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            cwc<Bitmap> cwc = syn.n;
            syn = syn.a.a(jsn2, w5f, true);
        } else {
            cwc<Bitmap> cwc2 = syn.n;
            syn = syn.a.b(jsn, w5f, null);
        }
        A(syn);
    }

    public final void t(RectF rectF) {
        m16 m16;
        boolean z;
        ven ven;
        m16 m162;
        ven ven2 = this.f;
        if (ven2 != null && (m16 = ven2.g) != null) {
            float f2 = m16.k().f4366a;
            if (f2 == 1.0f) {
                z = true;
            } else {
                z = false;
            }
            if (!z && (ven = this.f) != null && (m162 = ven.g) != null) {
                m162.X(new ycn.d(rectF, f2));
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:90:0x0165, code lost:
        if (r1 != false) goto L_0x0169;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u(com.oplus.aiunit.vision.gv r5) {
        /*
        // Method dump skipped, instructions count: 388
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cdn.u(com.oplus.aiunit.vision.gv):void");
    }

    public final void v(c08 c08) {
        String str;
        zy7 zy7;
        efn efn;
        ven ven;
        m16 m16;
        win win;
        String str2;
        win win2 = null;
        if (c08 != null) {
            str = c08.j;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "800t.bin")) {
            if (this.r) {
                str2 = VideoFilterConstant.FxNameKey.BIN_800T_HDR;
            } else {
                str2 = VideoFilterConstant.FxNameKey.BIN_800T_SDR;
            }
            c08 = c08.o(c08, str2, false, 8189);
        }
        qg6 qg6 = this.R;
        if (qg6 != null && (zy7 = (zy7) qg6.e.getValue()) != null) {
            if (c08 == null) {
                efn = zy7.c;
            } else if (TextUtils.isEmpty(c08.j) || TextUtils.isEmpty(c08.i)) {
                efn = zy7.a(s18.a(c08));
            } else {
                efn = zy7.a(c08);
            }
            if (efn != null && (ven = this.f) != null && (m16 = ven.g) != null) {
                Intrinsics.checkNotNullParameter(efn, "effect");
                dfn dfn = (dfn) m16.g.getValue();
                dfn.getClass();
                kg8.c("VideoFilterEditorImp", 3, new cfn(efn));
                clm<?, ?> c2 = dfn.f3250a.c(TrackType.VIDEO);
                if (c2 instanceof win) {
                    win = (win) c2;
                } else {
                    win = null;
                }
                if (win == null) {
                    kg8.K("VideoFilterEditorImp", "getOrLog: videoTrack is null.", null);
                } else {
                    win2 = win;
                }
                if (win2 != null) {
                    Iterator<dcn> it = win2.iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        LinkedHashMap linkedHashMap = dfn.b;
                        if (hasNext) {
                            dcn next = it.next();
                            Object obj = linkedHashMap.get(next);
                            if (obj == null) {
                                obj = ((NvsVideoClip) next.f6256a).appendBuiltinFx(Const.NVE_INDEX_FX_LUT);
                                linkedHashMap.put(next, obj);
                            }
                            NvsVideoFx nvsVideoFx = (NvsVideoFx) obj;
                            if (nvsVideoFx != null) {
                                nvsVideoFx.setStringVal(Const.NVE_KEY_LUT_PATH, efn.f3668a);
                                nvsVideoFx.setFloatVal("Intensity", (double) efn.b);
                            }
                        } else {
                            e7c.f(win2, linkedHashMap);
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void w(Rational rational, int i2) {
        e1b e1b;
        fgn fgn;
        cbh cbh;
        SurfaceTexture surfaceTexture;
        m16 m16;
        ven ven = this.f;
        if (ven != null && (e1b = ven.h) != null && (fgn = e1b.c.f4582a) != null) {
            if (fgn.d.intValue() > 32) {
                kg8.b("VideoEditVM", 3, "[setMaxPlayResolution] changeVideoFps maxFps=" + rational);
                ven ven2 = this.f;
                if (!(ven2 == null || (m16 = ven2.g) == null)) {
                    m16.a(rational);
                }
            }
            if (xsk.c(fgn.b) >= 3840) {
                mq.b("[setMaxPlayResolution] change size level=", i2, "VideoEditVM", 3);
                ven ven3 = this.f;
                if (ven3 != null && (cbh = ven3.i) != null) {
                    jvd jvd = this.w;
                    if (jvd != null) {
                        surfaceTexture = jvd.m();
                    } else {
                        surfaceTexture = null;
                    }
                    cbh.G0(surfaceTexture, i2);
                }
            }
        }
    }

    public final pgn.a x(t6e t6e) {
        uzd uzd;
        pgn pgn;
        m16 m16;
        long j2;
        qg6 qg6 = this.R;
        if (qg6 == null || (uzd = (uzd) qg6.d.getValue()) == null) {
            return null;
        }
        boolean z = false;
        if (t6e == null) {
            pgn = new pgn(0);
        } else {
            boolean z2 = t6e.p;
            boolean z3 = !t6e.q;
            Long valueOf = Long.valueOf(t6e.s);
            if (valueOf.longValue() >= 0) {
                z = true;
            }
            if (!z) {
                valueOf = null;
            }
            if (valueOf != null) {
                j2 = valueOf.longValue();
            } else {
                j2 = uzd.f11038a.y6().f4127a;
            }
            LongRange longRange = new LongRange(t6e.r, j2);
            boolean z4 = t6e.t;
            String str = t6e.u;
            if (str == null) {
                str = "";
            }
            pgn pgn2 = new pgn(z2, z3, longRange, z4, str, t6e.v, new LongRange(t6e.w, t6e.x), new Size(t6e.y, t6e.z), t6e.A);
            if (bi8.J()) {
                kg8.b("OliveEffectConverter", 5, "convertToEffect, record = " + t6e + " , \n effect = " + pgn2);
            }
            pgn = pgn2;
        }
        ven ven = this.f;
        if (ven == null || (m16 = ven.g) == null) {
            return null;
        }
        return m16.n0(pgn);
    }

    public final void y(tqm tqm) {
        fqm fqm;
        boolean z;
        Size size;
        ven ven;
        m16 m16;
        m16 m162;
        Size size2;
        t90 t90;
        RectF rectF;
        if (tqm == null) {
            tqm = o();
        }
        qg6 qg6 = this.R;
        if (qg6 != null && (fqm = (fqm) qg6.g.getValue()) != null) {
            boolean z2 = false;
            AxisAngleTransform axisAngleTransform = tqm.x;
            if (axisAngleTransform == null || axisAngleTransform.getAxis().getValue() == null || tqm.j.isEmpty() || tqm.k.isEmpty() || tqm.l == 0 || tqm.m == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                tqm = vqm.a(tqm);
            }
            xpa xpa = fqm.f4244a;
            jsn jsn = (jsn) han.b(xpa, "InputArgumentsVM/OriginWatermarkInfo");
            Size size3 = fqm.b;
            if (jsn == null && (jsn = (jsn) han.b(xpa, "OperatingVM/RecoverWatermarkEffect")) == null) {
                size = size3;
            } else {
                if (!jsn.i() || (t90 = jsn.j) == null || (rectF = t90.g) == null) {
                    size2 = size3;
                } else {
                    size2 = new Size((int) rectF.width(), (int) rectF.height());
                }
                size = size2;
            }
            yin yin = null;
            if (size == null) {
                kg8.l("TransformEffectConverter", 3, "createTransformRecord,originNoWatermarkVideoSize is null", null);
            } else if (size3 == null) {
                kg8.l("TransformEffectConverter", 3, "createTransformRecord,originSize is null", null);
            } else {
                yin = new yin(tqm.i, tqm.j, tqm.k, size, size3);
            }
            if (yin != null) {
                ven ven2 = this.f;
                if (!(ven2 == null || (m162 = ven2.g) == null)) {
                    m162.t0(yin);
                }
                mth mth = (mth) this.z.getValue();
                if (mth != null) {
                    z2 = !g6e.a(new Size(mth.b(), mth.a()), w07.f(mth.g.a(), mth.c.a()));
                }
                if (z2 && (ven = this.f) != null && (m16 = ven.g) != null) {
                    m16.X(new ycn.a());
                }
            }
        }
    }

    public final boolean z(yde yde) {
        if (yde instanceof hnd) {
            A(null);
            v(null);
            u(null);
            y(null);
            x(null);
            r();
            return false;
        } else if (yde instanceof c08) {
            v((c08) yde);
            return false;
        } else if (yde instanceof gv) {
            u((gv) yde);
            return false;
        } else if (yde instanceof tqm) {
            y((tqm) yde);
            return false;
        } else if (yde instanceof t6e) {
            pgn.a x = x((t6e) yde);
            if (x != null) {
                return x.b;
            }
            return false;
        } else if (yde instanceof syn) {
            A((syn) yde);
            return false;
        } else if (yde instanceof sy) {
            for (yde yde2 : yde.m()) {
                z(yde2);
            }
            return false;
        } else if (!(yde instanceof l1e)) {
            return false;
        } else {
            ArrayList<t6e> arrayList = new ArrayList();
            for (Object obj : yde.m()) {
                if (obj instanceof t6e) {
                    arrayList.add(obj);
                }
            }
            while (true) {
                boolean z = false;
                for (t6e t6e : arrayList) {
                    pgn.a x2 = x(t6e);
                    if (x2 != null) {
                        if (z || x2.b) {
                            z = true;
                        }
                    }
                }
                return z;
            }
        }
    }

    /* compiled from: VideoEditVM.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function1<jsn, Unit> {
        final /* synthetic */ cdn this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(cdn cdn) {
            super(1);
            this.this$0 = cdn;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:7:0x0013, code lost:
            if (r0.isOnlyFrameWatermark() == true) goto L_0x0017;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke(com.oplus.aiunit.vision.jsn r10) {
            /*
                r9 = this;
                java.lang.String r0 = "watermarkInfo"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                com.oplus.aiunit.vision.v90 r0 = r10.k
                if (r0 == 0) goto L_0x0016
                com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle r0 = r0.d
                if (r0 == 0) goto L_0x0016
                boolean r0 = r0.isOnlyFrameWatermark()
                r1 = 1
                if (r0 != r1) goto L_0x0016
                goto L_0x0017
            L_0x0016:
                r1 = 0
            L_0x0017:
                boolean r0 = r10.j()
                if (r0 == 0) goto L_0x004b
                if (r1 == 0) goto L_0x004b
                com.oplus.aiunit.vision.cdn r0 = r9.this$0
                java.util.List<java.lang.Integer> r1 = com.oplus.aiunit.vision.cdn.U
                com.oplus.aiunit.vision.xpa r0 = r0.c
                if (r0 == 0) goto L_0x0031
                java.lang.String r1 = "InputArgumentsVM/PhoneInfo"
                java.lang.Object r0 = com.oplus.aiunit.vision.han.b(r0, r1)
                com.oplus.aiunit.vision.w5f r0 = (com.oplus.aiunit.vision.w5f) r0
                if (r0 != 0) goto L_0x003f
            L_0x0031:
                com.oplus.aiunit.vision.w5f r0 = new com.oplus.aiunit.vision.w5f
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r8 = 127(0x7f, float:1.78E-43)
                r1 = r0
                r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            L_0x003f:
                com.oplus.aiunit.vision.cwc<android.graphics.Bitmap> r1 = com.oplus.aiunit.vision.syn.n
                r1 = 0
                com.oplus.aiunit.vision.syn r10 = com.oplus.aiunit.vision.syn.a.b(r10, r0, r1)
                com.oplus.aiunit.vision.cdn r9 = r9.this$0
                r9.A(r10)
            L_0x004b:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.cdn.n.invoke(com.oplus.aiunit.vision.jsn):void");
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(jsn jsn) {
            invoke(jsn);
            return Unit.INSTANCE;
        }
    }
}
