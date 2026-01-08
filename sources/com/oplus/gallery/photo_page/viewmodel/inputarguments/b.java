package com.oplus.gallery.photo_page.viewmodel.inputarguments;

import android.content.Intent;
import android.os.Bundle;
import com.oplus.aiunit.vision.bd2;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.basebiz.transition.InvokeFrom;
import com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoInputArgumentsViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$collect$7", f = "PhotoInputArgumentsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bundle $bundle;
    final /* synthetic */ PhotoInputArgumentsViewModel.DataSource $dataSource;
    final /* synthetic */ PhotoInputArgumentsViewModel.c $feature;
    final /* synthetic */ Intent $intent;
    final /* synthetic */ InvokeFrom $invokeFrom;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PhotoInputArgumentsViewModel this$0;

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.inputarguments.PhotoInputArgumentsViewModel$collect$7$1$1", f = "PhotoInputArgumentsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PhotoInputArgumentsViewModel.f $previewShot;
        int label;
        final /* synthetic */ PhotoInputArgumentsViewModel this$0;

        /* compiled from: PhotoInputArgumentsViewModel.kt */
        /* renamed from: com.oplus.gallery.photo_page.viewmodel.inputarguments.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0885a extends Lambda implements Function0<String> {
            final /* synthetic */ PhotoInputArgumentsViewModel.f $previewShot;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0885a(PhotoInputArgumentsViewModel.f fVar) {
                super(0);
                this.$previewShot = fVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[collect] previewShot=" + this.$previewShot;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoInputArgumentsViewModel photoInputArgumentsViewModel, PhotoInputArgumentsViewModel.f fVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = photoInputArgumentsViewModel;
            this.$previewShot = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$previewShot, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                kg8.x("PhotoInputArgumentsViewModel", 3, new C0885a(this.$previewShot));
                bd2.f(this.this$0.g, this.$previewShot);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* renamed from: com.oplus.gallery.photo_page.viewmodel.inputarguments.b$b  reason: collision with other inner class name */
    /* loaded from: classes8.dex */
    public static final class C0886b extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoInputArgumentsViewModel.d $menu;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public C0886b(PhotoInputArgumentsViewModel.d dVar) {
            super(0);
            this.$menu = dVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[collect] menu=" + this.$menu;
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoInputArgumentsViewModel.b $exit;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(PhotoInputArgumentsViewModel.b bVar) {
            super(0);
            this.$exit = bVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[collect] exit=" + this.$exit;
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoInputArgumentsViewModel.e $outputTo;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PhotoInputArgumentsViewModel.e eVar) {
            super(0);
            this.$outputTo = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[collect] outputTo=" + this.$outputTo;
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $isSelfSplittingInstance;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z) {
            super(0);
            this.$isSelfSplittingInstance = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[collect] isSelfSplittingInstance=" + this.$isSelfSplittingInstance;
        }
    }

    /* compiled from: PhotoInputArgumentsViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ PhotoInputArgumentsViewModel.i $transitionThumbRegion;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(PhotoInputArgumentsViewModel.i iVar) {
            super(0);
            this.$transitionThumbRegion = iVar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[collect] transitionThumbRegion=" + this.$transitionThumbRegion;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b(PhotoInputArgumentsViewModel photoInputArgumentsViewModel, Bundle bundle, Intent intent, PhotoInputArgumentsViewModel.DataSource dataSource, PhotoInputArgumentsViewModel.c cVar, InvokeFrom invokeFrom, Continuation<? super b> continuation) {
        super(2, continuation);
        this.this$0 = photoInputArgumentsViewModel;
        this.$bundle = bundle;
        this.$intent = intent;
        this.$dataSource = dataSource;
        this.$feature = cVar;
        this.$invokeFrom = invokeFrom;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        b bVar = new b(this.this$0, this.$bundle, this.$intent, this.$dataSource, this.$feature, this.$invokeFrom, continuation);
        bVar.L$0 = obj;
        return bVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x00ef  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0139  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0154  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x020e  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0233  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0285  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x02f4  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x02f7  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r36) {
        /*
        // Method dump skipped, instructions count: 984
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.viewmodel.inputarguments.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
