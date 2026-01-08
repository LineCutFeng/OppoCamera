package com.oplus.aiunit.vision;

import com.android.providers.downloads.Downloads;
import com.oplus.gallery.photo_page.viewmodel.liftandshift.b;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* compiled from: PhotoLnSViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.PhotoLnSViewModel$launchLiftAndShiftInitialJob$1", f = "PhotoLnSViewModel.kt", i = {}, l = {483, Downloads.Impl.STATUS_FILE_ERROR}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class n1g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $needWaitFinal;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* compiled from: PhotoLnSViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ b f7409a;
        public final /* synthetic */ CoroutineScope b;

        /* compiled from: PhotoLnSViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.PhotoLnSViewModel$launchLiftAndShiftInitialJob$1$1", f = "PhotoLnSViewModel.kt", i = {0}, l = {486}, m = "emit", n = {"this"}, s = {"L$0"})
        /* renamed from: com.oplus.aiunit.vision.n1g$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0343a extends ContinuationImpl {
            Object L$0;
            int label;
            /* synthetic */ Object result;
            final /* synthetic */ a<T> this$0;

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: com.oplus.aiunit.vision.n1g$a<? super T> */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0343a(a<? super T> aVar, Continuation<? super C0343a> continuation) {
                super(continuation);
                this.this$0 = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return this.this$0.emit(null, this);
            }
        }

        public a(b bVar, CoroutineScope coroutineScope) {
            this.f7409a = bVar;
            this.b = coroutineScope;
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x0024  */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0036  */
        /* renamed from: a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object emit(com.oplus.aiunit.vision.jj5 r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.oplus.aiunit.vision.n1g.a.C0343a
                if (r0 == 0) goto L_0x0013
                r0 = r7
                com.oplus.aiunit.vision.n1g$a$a r0 = (com.oplus.aiunit.vision.n1g.a.C0343a) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L_0x0013
                int r1 = r1 - r2
                r0.label = r1
                goto L_0x0018
            L_0x0013:
                com.oplus.aiunit.vision.n1g$a$a r0 = new com.oplus.aiunit.vision.n1g$a$a
                r0.<init>(r5, r7)
            L_0x0018:
                java.lang.Object r7 = r0.result
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.label
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L_0x0036
                if (r2 != r4) goto L_0x002e
                java.lang.Object r5 = r0.L$0
                com.oplus.aiunit.vision.n1g$a r5 = (com.oplus.aiunit.vision.n1g.a) r5
                kotlin.ResultKt.throwOnFailure(r7)
                goto L_0x0056
            L_0x002e:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L_0x0036:
                kotlin.ResultKt.throwOnFailure(r7)
                if (r6 == 0) goto L_0x0044
                com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r6 = r6.b
                if (r6 == 0) goto L_0x0044
                com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData$ContentQuality r6 = r6.a()
                goto L_0x0045
            L_0x0044:
                r6 = r3
            L_0x0045:
                com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData$ContentQuality r7 = com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData.ContentQuality.HIGH
                if (r6 != r7) goto L_0x005b
                r0.L$0 = r5
                r0.label = r4
                com.oplus.gallery.photo_page.viewmodel.liftandshift.b r6 = r5.f7409a
                java.lang.Object r6 = com.oplus.gallery.photo_page.viewmodel.liftandshift.b.h(r6, r0)
                if (r6 != r1) goto L_0x0056
                return r1
            L_0x0056:
                kotlinx.coroutines.CoroutineScope r5 = r5.b
                kotlinx.coroutines.CoroutineScopeKt.cancel$default(r5, r3, r4, r3)
            L_0x005b:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.n1g.a.emit(com.oplus.aiunit.vision.jj5, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n1g(boolean z, b bVar, Continuation<? super n1g> continuation) {
        super(2, continuation);
        this.$needWaitFinal = z;
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        n1g n1g = new n1g(this.$needWaitFinal, this.this$0, continuation);
        n1g.L$0 = obj;
        return n1g;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            if (this.$needWaitFinal) {
                MutableStateFlow<jj5> mutableStateFlow = this.this$0.c.H().f;
                a aVar = new a(this.this$0, coroutineScope);
                this.label = 1;
                if (u38.b(mutableStateFlow, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                b bVar = this.this$0;
                this.label = 2;
                if (b.h(bVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i == 1 || i == 2) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((n1g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
