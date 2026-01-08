package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel$special$$inlined$filter$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PhotoMenuControlViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel$subscribeSelfFlow$1", f = "PhotoMenuControlViewModel.kt", i = {}, l = {791}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class s5g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PhotoMenuControlViewModel this$0;

    /* compiled from: PhotoMenuControlViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoMenuControlViewModel f9766a;
        public final /* synthetic */ Ref.ObjectRef<uwc> b;

        public a(PhotoMenuControlViewModel photoMenuControlViewModel, Ref.ObjectRef<uwc> objectRef) {
            this.f9766a = photoMenuControlViewModel;
            this.b = objectRef;
        }

        /* JADX WARN: Type inference failed for: r10v1, types: [com.oplus.aiunit.vision.uwc, T] */
        /* JADX WARNING: Unknown variable types count: 1 */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                com.oplus.aiunit.vision.uwc r10 = (com.oplus.aiunit.vision.uwc) r10
                com.oplus.aiunit.vision.r5g r11 = new com.oplus.aiunit.vision.r5g
                r11.<init>(r10)
                java.lang.String r0 = "PhotoMenuControlViewModel"
                r1 = 3
                com.oplus.aiunit.vision.kg8.c(r0, r1, r11)
                kotlin.jvm.internal.Ref$ObjectRef<com.oplus.aiunit.vision.uwc> r11 = r9.b
                T r2 = r11.element
                com.oplus.aiunit.vision.uwc r2 = (com.oplus.aiunit.vision.uwc) r2
                com.oplus.gallery.photo_page.viewmodel.menucontrol.PhotoMenuControlViewModel r9 = r9.f9766a
                r9.getClass()
                if (r2 == 0) goto L_0x0034
                java.lang.Boolean r3 = r10.c
                java.lang.Boolean r2 = r2.c
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
                if (r2 != 0) goto L_0x0034
                java.lang.Boolean r2 = java.lang.Boolean.TRUE
                java.lang.Boolean r3 = r10.c
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
                if (r2 != 0) goto L_0x0034
                com.oplus.aiunit.vision.n6g r9 = com.oplus.aiunit.vision.n6g.INSTANCE
                com.oplus.aiunit.vision.kg8.c(r0, r1, r9)
                goto L_0x0082
            L_0x0034:
                com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r0 = r10.f11004a
                r1 = -1
                if (r0 == 0) goto L_0x003c
                int r2 = r0.b
                goto L_0x003d
            L_0x003c:
                r2 = r1
            L_0x003d:
                r3 = 1
                if (r2 != r1) goto L_0x0042
                r1 = r3
                goto L_0x0043
            L_0x0042:
                r1 = 0
            L_0x0043:
                r2 = 0
                if (r0 == 0) goto L_0x005b
                java.lang.String r0 = r0.c
                if (r0 == 0) goto L_0x005b
                com.oplus.gallery.photo_page.viewmodel.PhotoViewModel r4 = r9.c
                com.oplus.gallery.photo_page.viewmodel.dataloading.j r4 = r4.H()
                com.oplus.aiunit.vision.v2h r4 = com.oplus.aiunit.vision.e7j.i(r4)
                if (r4 == 0) goto L_0x005b
                com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData r0 = r4.b(r0)
                goto L_0x005c
            L_0x005b:
                r0 = r2
            L_0x005c:
                if (r1 == 0) goto L_0x005f
                goto L_0x0082
            L_0x005f:
                if (r0 == 0) goto L_0x0064
                java.lang.String r1 = r0.c
                goto L_0x0065
            L_0x0064:
                r1 = r2
            L_0x0065:
                if (r1 != 0) goto L_0x0068
                goto L_0x0082
            L_0x0068:
                kotlinx.coroutines.Job r1 = r9.l
                if (r1 == 0) goto L_0x006f
                kotlinx.coroutines.Job.DefaultImpls.cancel$default(r1, r2, r3, r2)
            L_0x006f:
                kotlinx.coroutines.CoroutineDispatcher r4 = kotlinx.coroutines.Dispatchers.getDefault()
                r5 = 0
                com.oplus.aiunit.vision.o6g r6 = new com.oplus.aiunit.vision.o6g
                r6.<init>(r0, r9, r2)
                r7 = 2
                r8 = 0
                r3 = r9
                kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r3, r4, r5, r6, r7, r8)
                r9.l = r0
            L_0x0082:
                r11.element = r10
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.s5g.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s5g(PhotoMenuControlViewModel photoMenuControlViewModel, Continuation<? super s5g> continuation) {
        super(2, continuation);
        this.this$0 = photoMenuControlViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new s5g(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            Ref.ObjectRef b = ou8.b(obj);
            PhotoMenuControlViewModel photoMenuControlViewModel = this.this$0;
            PhotoMenuControlViewModel$special$$inlined$filter$1 photoMenuControlViewModel$special$$inlined$filter$1 = photoMenuControlViewModel.Q;
            a aVar = new a(photoMenuControlViewModel, b);
            this.label = 1;
            if (photoMenuControlViewModel$special$$inlined$filter$1.collect(aVar, this) == coroutine_suspended) {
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
        return ((s5g) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
