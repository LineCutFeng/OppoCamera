package com.oplus.gallery.photo_page.ui.section.pagedecoration;

import com.oplus.aiunit.vision.e2h;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m1h;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.xeg;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* compiled from: PhotoTopMenuDecoration.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.pagedecoration.PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1", f = "PhotoTopMenuDecoration.kt", i = {}, l = {AnalyticsListener.EVENT_PLAYER_RELEASED}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPhotoTopMenuDecoration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoTopMenuDecoration.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,1782:1\n21#2:1783\n23#2:1787\n50#3:1784\n55#3:1786\n107#4:1785\n*S KotlinDebug\n*F\n+ 1 PhotoTopMenuDecoration.kt\ncom/oplus/gallery/photo_page/ui/section/pagedecoration/PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1\n*L\n1035#1:1783\n1035#1:1787\n1035#1:1784\n1035#1:1786\n1035#1:1785\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PhotoViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ m1h this$0;

    /* compiled from: PhotoTopMenuDecoration.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.pagedecoration.PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1$2", f = "PhotoTopMenuDecoration.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes9.dex */
    public static final class a extends SuspendLambda implements Function2<xeg, Continuation<? super Unit>, Object> {
        final /* synthetic */ CoroutineScope $$this$launchWhenStarted;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ m1h this$0;

        /* compiled from: PhotoTopMenuDecoration.kt */
        /* renamed from: com.oplus.gallery.photo_page.ui.section.pagedecoration.PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0846a extends Lambda implements Function0<String> {
            final /* synthetic */ xeg $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0846a(xeg xeg) {
                super(0);
                this.$it = xeg;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[updateTitle] new:" + this.$it.b;
            }
        }

        /* compiled from: PhotoTopMenuDecoration.kt */
        @DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.pagedecoration.PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1$2$2", f = "PhotoTopMenuDecoration.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes9.dex */
        public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ xeg $it;
            int label;
            final /* synthetic */ m1h this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(m1h m1h, xeg xeg, Continuation<? super b> continuation) {
                super(2, continuation);
                this.this$0 = m1h;
                this.$it = xeg;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.this$0, this.$it, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    m1h m1h = this.this$0;
                    xeg xeg = this.$it;
                    int i = m1h.F;
                    m1h.getClass();
                    qi8.b("PhotoTopMenuDecoration.updateTitle", new e2h(xeg, m1h));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(m1h m1h, CoroutineScope coroutineScope, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = m1h;
            this.$$this$launchWhenStarted = coroutineScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.this$0, this.$$this$launchWhenStarted, continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        public final Object invoke(xeg xeg, Continuation<? super Unit> continuation) {
            return ((a) create(xeg, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                xeg xeg = (xeg) this.L$0;
                kg8.z("PhotoTopMenuDecoration", null, new C0846a(xeg));
                this.this$0.l = xeg;
                Job unused = BuildersKt__Builders_commonKt.launch$default(this.$$this$launchWhenStarted, tfj.a(Dispatchers.INSTANCE), null, new b(this.this$0, xeg, null), 2, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1(PhotoViewModel photoViewModel, m1h m1h, Continuation<? super PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1> continuation) {
        super(2, continuation);
        this.$viewModel = photoViewModel;
        this.this$0 = m1h;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1 photoTopMenuDecoration$subscribeLiveDataFromViewModel$1 = new PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1(this.$viewModel, this.this$0, continuation);
        photoTopMenuDecoration$subscribeLiveDataFromViewModel$1.L$0 = obj;
        return photoTopMenuDecoration$subscribeLiveDataFromViewModel$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1$invokeSuspend$$inlined$filter$1 photoTopMenuDecoration$subscribeLiveDataFromViewModel$1$invokeSuspend$$inlined$filter$1 = new Flow<xeg>(FlowKt.filterNotNull(this.$viewModel.L().u)) { // from class: com.oplus.gallery.photo_page.ui.section.pagedecoration.PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1$invokeSuspend$$inlined$filter$1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Flow f14425a;

                {
                    this.f14425a = r1;
                }

                /* JADX DEBUG: Method arguments types fixed to match base method, original types: [kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation] */
                @Override // kotlinx.coroutines.flow.Flow
                public final Object collect(final FlowCollector<? super xeg> flowCollector, Continuation continuation) {
                    Object collect = this.f14425a.collect(new FlowCollector() { // from class: com.oplus.gallery.photo_page.ui.section.pagedecoration.PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1$invokeSuspend$$inlined$filter$1.2
                        /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
                        /* JADX WARNING: Removed duplicated region for block: B:14:0x0031  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /* Code decompiled incorrectly, please refer to instructions dump. */
                        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                            /*
                                r4 = this;
                                boolean r0 = r6 instanceof com.oplus.gallery.photo_page.ui.section.pagedecoration.PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1$invokeSuspend$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L_0x0013
                                r0 = r6
                                com.oplus.gallery.photo_page.ui.section.pagedecoration.PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1$invokeSuspend$$inlined$filter$1$2$1 r0 = (com.oplus.gallery.photo_page.ui.section.pagedecoration.PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1$invokeSuspend$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L_0x0013
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L_0x0018
                            L_0x0013:
                                com.oplus.gallery.photo_page.ui.section.pagedecoration.PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1$invokeSuspend$$inlined$filter$1$2$1 r0 = new com.oplus.gallery.photo_page.ui.section.pagedecoration.PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1$invokeSuspend$$inlined$filter$1$2$1
                                r0.<init>(r4, r6)
                            L_0x0018:
                                java.lang.Object r6 = r0.result
                                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L_0x0031
                                if (r2 != r3) goto L_0x0029
                                kotlin.ResultKt.throwOnFailure(r6)
                                goto L_0x004d
                            L_0x0029:
                                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                                r4.<init>(r5)
                                throw r4
                            L_0x0031:
                                kotlin.ResultKt.throwOnFailure(r6)
                                r6 = r5
                                com.oplus.aiunit.vision.xeg r6 = (com.oplus.aiunit.vision.xeg) r6
                                java.lang.String r6 = r6.b
                                java.lang.String r2 = ""
                                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r2)
                                r6 = r6 ^ r3
                                if (r6 == 0) goto L_0x004d
                                r0.label = r3
                                kotlinx.coroutines.flow.FlowCollector r4 = r2
                                java.lang.Object r4 = r4.emit(r5, r0)
                                if (r4 != r1) goto L_0x004d
                                return r1
                            L_0x004d:
                                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                                return r4
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.pagedecoration.PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1$invokeSuspend$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }, continuation);
                    if (collect == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                        return collect;
                    }
                    return Unit.INSTANCE;
                }
            };
            a aVar = new a(this.this$0, (CoroutineScope) this.L$0, null);
            this.label = 1;
            if (FlowKt.collectLatest(photoTopMenuDecoration$subscribeLiveDataFromViewModel$1$invokeSuspend$$inlined$filter$1, aVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PhotoTopMenuDecoration$subscribeLiveDataFromViewModel$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
