package com.oplus.gallery.cast_page.viewmodel;

import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.qlc;
import com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PresentationContentViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel$DataFocus$doCheckFocusHintFromModel$1", f = "PresentationContentViewModel.kt", i = {0}, l = {792}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes8.dex */
public final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $itemPath;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PresentationContentViewModel this$0;
    final /* synthetic */ PresentationContentViewModel.b this$1;

    /* compiled from: PresentationContentViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $itemPath;
        final /* synthetic */ PresentationContentViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, PresentationContentViewModel presentationContentViewModel) {
            super(0);
            this.$itemPath = str;
            this.this$0 = presentationContentViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doCheckFocusHintFromModel] can't find slot for itemPath(" + this.$itemPath + ") in model(" + this.this$0.n + ')';
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ PresentationContentViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PresentationContentViewModel presentationContentViewModel) {
            super(0);
            this.this$0 = presentationContentViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[doCheckFocusHintFromModel] slotFromModel not in range [0, ");
            int i = PresentationContentViewModel.X;
            sb.append(PresentationContentViewModel.Companion.c(this.this$0.u));
            sb.append("), schedule again");
            return sb.toString();
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ String $itemPath;
        final /* synthetic */ int $slotFromModel;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, int i) {
            super(0);
            this.$itemPath = str;
            this.$slotFromModel = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doCheckFocusHintFromModel] not changed, skip. itemPath=" + this.$itemPath + ", slot=" + this.$slotFromModel;
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    /* renamed from: com.oplus.gallery.cast_page.viewmodel.d$d  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0703d extends Lambda implements Function0<String> {
        final /* synthetic */ PresentationContentViewModel.e $focusHint;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0703d(PresentationContentViewModel.e eVar) {
            super(0);
            this.$focusHint = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[doCheckFocusHintFromModel] updating model focusHint=" + this.$focusHint;
        }
    }

    /* compiled from: PresentationContentViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.cast_page.viewmodel.PresentationContentViewModel$DataFocus$doCheckFocusHintFromModel$1$slotFromModel$1", f = "PresentationContentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
        final /* synthetic */ String $itemPath;
        int label;
        final /* synthetic */ PresentationContentViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(PresentationContentViewModel presentationContentViewModel, String str, Continuation<? super e> continuation) {
            super(2, continuation);
            this.this$0 = presentationContentViewModel;
            this.$itemPath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.this$0, this.$itemPath, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                PresentationContentViewModel presentationContentViewModel = this.this$0;
                String str = this.$itemPath;
                int i = PresentationContentViewModel.X;
                com.oplus.gallery.framework.abilities.data.model.a<qlc> aVar = presentationContentViewModel.n;
                int i2 = -1;
                if (aVar != null) {
                    fue b = fue.b(str);
                    Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
                    i2 = aVar.getIndexOfItem(b, -1);
                }
                return Boxing.boxInt(i2);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(PresentationContentViewModel presentationContentViewModel, PresentationContentViewModel.b bVar, String str, Continuation<? super d> continuation) {
        super(2, continuation);
        this.this$0 = presentationContentViewModel;
        this.this$1 = bVar;
        this.$itemPath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        d dVar = new d(this.this$0, this.this$1, this.$itemPath, continuation);
        dVar.L$0 = obj;
        return dVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00a3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
        // Method dump skipped, instructions count: 229
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.cast_page.viewmodel.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
