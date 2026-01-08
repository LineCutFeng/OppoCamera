package com.oplus.gallery.photo_page.ui.section.thumblinesection;

import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qi8;
import com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ThumbLineWindowLoadingStrategy.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.ui.section.thumblinesection.ThumbLineWindowLoadingStrategy$ClimberWindowCallback$updateClimberState$2", f = "ThumbLineWindowLoadingStrategy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class h0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PhotoItemViewData $newViewData;
    final /* synthetic */ int $position;
    final /* synthetic */ PhotoItemViewData $slotViewData;
    final /* synthetic */ b $stateMachine;
    int label;
    final /* synthetic */ j0 this$0;

    /* compiled from: ThumbLineWindowLoadingStrategy.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ PhotoItemViewData $newViewData;
        final /* synthetic */ int $position;
        final /* synthetic */ PhotoItemViewData $slotViewData;
        final /* synthetic */ com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b $stateMachine;
        final /* synthetic */ j0 this$0;

        /* compiled from: ThumbLineWindowLoadingStrategy.kt */
        /* renamed from: com.oplus.gallery.photo_page.ui.section.thumblinesection.h0$a$a  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0868a extends Lambda implements Function0<String> {
            final /* synthetic */ PhotoItemViewData $newViewData;
            final /* synthetic */ int $position;
            final /* synthetic */ PhotoItemViewData $slotViewData;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0868a(int i, PhotoItemViewData photoItemViewData, PhotoItemViewData photoItemViewData2) {
                super(0);
                this.$position = i;
                this.$slotViewData = photoItemViewData;
                this.$newViewData = photoItemViewData2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[updateClimberState] position:");
                sb.append(this.$position);
                sb.append(" viewData changed from ");
                sb.append(this.$slotViewData.c);
                sb.append(" to ");
                PhotoItemViewData photoItemViewData = this.$newViewData;
                sb.append(photoItemViewData != null ? photoItemViewData.c : null);
                return sb.toString();
            }
        }

        /* compiled from: ThumbLineWindowLoadingStrategy.kt */
        /* loaded from: classes9.dex */
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b, Boolean> {
            public b(Object obj) {
                super(1, obj, j0.class, "shouldIgnoreReleaseContentWhenDataChanged", "shouldIgnoreReleaseContentWhenDataChanged(Lcom/oplus/gallery/photo_page/ui/section/thumblinesection/climber/ThumbLineClimberStateMachine;)Z", 0);
            }

            public final Boolean invoke(com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar) {
                Intrinsics.checkNotNullParameter(bVar, "p0");
                return Boolean.valueOf(j0.n((j0) this.receiver, bVar));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar, j0 j0Var, int i, PhotoItemViewData photoItemViewData, PhotoItemViewData photoItemViewData2) {
            super(0);
            this.$stateMachine = bVar;
            this.this$0 = j0Var;
            this.$position = i;
            this.$slotViewData = photoItemViewData;
            this.$newViewData = photoItemViewData2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            kg8.i("ThumbLineWindowLoadingStrategy", new C0868a(this.$position, this.$slotViewData, this.$newViewData), 2);
            com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar = this.$stateMachine;
            b bVar2 = new b(this.this$0);
            bVar.getClass();
            Intrinsics.checkNotNullParameter(bVar2, "<set-?>");
            bVar.m = bVar2;
            com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar3 = this.$stateMachine;
            bVar3.c(bVar3.f);
            com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b bVar4 = this.$stateMachine;
            b.a aVar = com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b.o;
            bVar4.getClass();
            b.a aVar2 = com.oplus.gallery.photo_page.ui.section.thumblinesection.climber.b.o;
            Intrinsics.checkNotNullParameter(aVar2, "<set-?>");
            bVar4.m = aVar2;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h0(b bVar, j0 j0Var, int i, PhotoItemViewData photoItemViewData, PhotoItemViewData photoItemViewData2, Continuation<? super h0> continuation) {
        super(2, continuation);
        this.$stateMachine = bVar;
        this.this$0 = j0Var;
        this.$position = i;
        this.$slotViewData = photoItemViewData;
        this.$newViewData = photoItemViewData2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new h0(this.$stateMachine, this.this$0, this.$position, this.$slotViewData, this.$newViewData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.b("ThumbLineWindowLoadingStrategy.updateClimberState.idEquals.not", new a(this.$stateMachine, this.this$0, this.$position, this.$slotViewData, this.$newViewData));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((h0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
