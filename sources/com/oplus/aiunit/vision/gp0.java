package com.oplus.aiunit.vision;

import android.net.Uri;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.albumsetpage.allalbum.ui.g;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AllAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class gp0 extends Lambda implements Function1<com.oplus.gallery.framework.abilities.data.model.a<?>, o9e> {
    final /* synthetic */ com.oplus.gallery.framework.abilities.data.model.a<?> $model;
    final /* synthetic */ int $typeIndex;
    final /* synthetic */ g $virtualBuilder;
    final /* synthetic */ AllAlbumSetViewModel this$0;

    /* compiled from: AllAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel$loadVirtualItem$2$listener$1$1", f = "AllAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ com.oplus.gallery.framework.abilities.data.model.a<?> $model;
        final /* synthetic */ int $typeIndex;
        final /* synthetic */ g $virtualBuilder;
        int label;
        final /* synthetic */ AllAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(AllAlbumSetViewModel allAlbumSetViewModel, com.oplus.gallery.framework.abilities.data.model.a<?> aVar, g gVar, int i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = allAlbumSetViewModel;
            this.$model = aVar;
            this.$virtualBuilder = gVar;
            this.$typeIndex = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, this.$model, this.$virtualBuilder, this.$typeIndex, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AllAlbumSetViewModel allAlbumSetViewModel = this.this$0;
                com.oplus.gallery.framework.abilities.data.model.a<?> aVar = this.$model;
                g gVar = this.$virtualBuilder;
                int i = this.$typeIndex;
                int i2 = AllAlbumSetViewModel.S;
                allAlbumSetViewModel.L(aVar, gVar, i, "onContentChanged");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gp0(com.oplus.gallery.framework.abilities.data.model.a<?> aVar, AllAlbumSetViewModel allAlbumSetViewModel, g gVar, int i) {
        super(1);
        this.$model = aVar;
        this.this$0 = allAlbumSetViewModel;
        this.$virtualBuilder = gVar;
        this.$typeIndex = i;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$0(AllAlbumSetViewModel allAlbumSetViewModel, g gVar, int i, com.oplus.gallery.framework.abilities.data.model.a aVar, Uri uri) {
        Intrinsics.checkNotNullParameter(allAlbumSetViewModel, "this$0");
        Intrinsics.checkNotNullParameter(gVar, "$virtualBuilder");
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        aVar.setPositiveOrder(allAlbumSetViewModel.isPositiveOrderFromSetting());
        Dispatchers dispatchers = Dispatchers.INSTANCE;
        int i2 = AllAlbumSetViewModel.S;
        Job unused = BuildersKt__Builders_commonKt.launch$default(allAlbumSetViewModel, allAlbumSetViewModel.getReloadTask(dispatchers), null, new a(allAlbumSetViewModel, aVar, gVar, i, null), 2, null);
    }

    public final o9e invoke(com.oplus.gallery.framework.abilities.data.model.a<?> aVar) {
        Intrinsics.checkNotNullParameter(aVar, "it");
        fp0 fp0 = new o9e(this.$virtualBuilder, this.$typeIndex) { // from class: com.oplus.aiunit.vision.fp0
            public final /* synthetic */ g b;
            public final /* synthetic */ int c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // com.oplus.aiunit.vision.o9e
            public final void onContentChanged(a aVar2, Uri uri) {
                gp0.invoke$lambda$0(AllAlbumSetViewModel.this, this.b, this.c, aVar2, uri);
            }
        };
        this.$model.registerContentChangedListener(fp0);
        return fp0;
    }
}
