package com.oplus.aiunit.vision;

import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.ViewModelKt;
import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.albumsetpage.picked.PickedAlbumSetType;
import com.oplus.gallery.albumsetpage.picked.viewmodel.PickedAlbumSetViewModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: PickedAlbumSetViewModel.kt */
/* loaded from: classes8.dex */
public final class x3h extends Lambda implements Function1<String, com.oplus.gallery.framework.abilities.data.model.a<wmc>> {
    final /* synthetic */ PickedAlbumSetType $albumSetType;
    final /* synthetic */ Bundle $bundle;
    final /* synthetic */ String $modelType;
    final /* synthetic */ PickedAlbumSetViewModel this$0;

    /* compiled from: PickedAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ com.oplus.gallery.framework.abilities.data.model.a<?> $model;
        final /* synthetic */ com.oplus.gallery.framework.abilities.data.model.a<wmc> $this_apply;
        final /* synthetic */ PickedAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PickedAlbumSetViewModel pickedAlbumSetViewModel, com.oplus.gallery.framework.abilities.data.model.a<?> aVar, com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar2) {
            super(0);
            this.this$0 = pickedAlbumSetViewModel;
            this.$model = aVar;
            this.$this_apply = aVar2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "loadAlbumSetModelData: onContentChanged isActive=" + this.this$0.p + " modelType=" + this.$model.getModelType() + ' ' + this.$this_apply;
        }
    }

    /* compiled from: PickedAlbumSetViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.albumsetpage.picked.viewmodel.PickedAlbumSetViewModel$loadAlbumSetModelData$model$1$1$listener$1$2", f = "PickedAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PickedAlbumSetType $albumSetType;
        final /* synthetic */ String $modelType;
        final /* synthetic */ com.oplus.gallery.framework.abilities.data.model.a<wmc> $this_apply;
        int label;
        final /* synthetic */ PickedAlbumSetViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar, PickedAlbumSetViewModel pickedAlbumSetViewModel, String str, PickedAlbumSetType pickedAlbumSetType, Continuation<? super b> continuation) {
            super(2, continuation);
            this.$this_apply = aVar;
            this.this$0 = pickedAlbumSetViewModel;
            this.$modelType = str;
            this.$albumSetType = pickedAlbumSetType;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.$this_apply, this.this$0, this.$modelType, this.$albumSetType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$this_apply.setPositiveOrder(this.this$0.isPositiveOrderFromSetting());
                PickedAlbumSetViewModel pickedAlbumSetViewModel = this.this$0;
                com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar = this.$this_apply;
                Intrinsics.checkNotNullExpressionValue(aVar, "$this_apply");
                pickedAlbumSetViewModel.I(aVar, this.$modelType, this.$albumSetType, "onContentChanged");
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public x3h(PickedAlbumSetViewModel pickedAlbumSetViewModel, String str, Bundle bundle, PickedAlbumSetType pickedAlbumSetType) {
        super(1);
        this.this$0 = pickedAlbumSetViewModel;
        this.$modelType = str;
        this.$bundle = bundle;
        this.$albumSetType = pickedAlbumSetType;
    }

    /* access modifiers changed from: private */
    public static final void invoke$lambda$1$lambda$0(PickedAlbumSetViewModel pickedAlbumSetViewModel, com.oplus.gallery.framework.abilities.data.model.a aVar, String str, PickedAlbumSetType pickedAlbumSetType, com.oplus.gallery.framework.abilities.data.model.a aVar2, Uri uri) {
        Intrinsics.checkNotNullParameter(pickedAlbumSetViewModel, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "$this_apply");
        Intrinsics.checkNotNullParameter(str, "$modelType");
        Intrinsics.checkNotNullParameter(pickedAlbumSetType, "$albumSetType");
        Intrinsics.checkNotNullParameter(aVar2, RequestData.TYPE_MODEL);
        kg8.c("PickedAlbumSetViewModel", 3, new a(pickedAlbumSetViewModel, aVar2, aVar));
        PickedAlbumSetViewModel.D(pickedAlbumSetViewModel, aVar2.getModelType(), true);
        if (pickedAlbumSetViewModel.p) {
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(pickedAlbumSetViewModel), Dispatchers.getIO(), null, new b(aVar, pickedAlbumSetViewModel, str, pickedAlbumSetType, null), 2, null);
        }
    }

    public final com.oplus.gallery.framework.abilities.data.model.a<wmc> invoke(String str) {
        com.oplus.gallery.framework.abilities.data.model.a<wmc> aVar;
        Intrinsics.checkNotNullParameter(str, "it");
        PickedAlbumSetViewModel pickedAlbumSetViewModel = this.this$0;
        String str2 = this.$modelType;
        Bundle bundle = this.$bundle;
        pickedAlbumSetViewModel.getClass();
        if (Intrinsics.areEqual(str2, "/PersonPet/PersonPetComplexSet")) {
            String tag = pickedAlbumSetViewModel.getTag();
            boolean isPositiveOrderFromSetting = pickedAlbumSetViewModel.isPositiveOrderFromSetting();
            Bundle bundle2 = new Bundle(bundle);
            bundle2.putBoolean("is_positive_order", pickedAlbumSetViewModel.isPositiveOrderFromSetting());
            Unit unit = Unit.INSTANCE;
            aVar = new mn4(tag, "/PersonPet/PersonPetComplexSet", false, isPositiveOrderFromSetting, y45.d(bundle, "/PersonPet/PersonPetGroupAlbumSet"), y45.d(bundle2, "/PersonPet/PersonPetAlbumSet"));
        } else {
            aVar = y45.d(bundle, str2);
        }
        PickedAlbumSetViewModel pickedAlbumSetViewModel2 = this.this$0;
        w3h w3h = new o9e(aVar, this.$modelType, this.$albumSetType) { // from class: com.oplus.aiunit.vision.w3h
            public final /* synthetic */ a b;
            public final /* synthetic */ String c;
            public final /* synthetic */ PickedAlbumSetType d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // com.oplus.aiunit.vision.o9e
            public final void onContentChanged(a aVar2, Uri uri) {
                x3h.invoke$lambda$1$lambda$0(PickedAlbumSetViewModel.this, this.b, this.c, this.d, aVar2, uri);
            }
        };
        aVar.registerContentChangedListener(w3h);
        ConcurrentHashMap<com.oplus.gallery.framework.abilities.data.model.a<wmc>, o9e> concurrentHashMap = pickedAlbumSetViewModel2.i;
        Intrinsics.checkNotNull(aVar);
        concurrentHashMap.put(aVar, w3h);
        return aVar;
    }
}
