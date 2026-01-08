package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.viewmodel.MainTabAlbumSetViewModel;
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

/* compiled from: MainTabAlbumSetViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.MainTabAlbumSetViewModel$initAsync$1", f = "MainTabAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class w4c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MainTabAlbumSetViewModel this$0;

    /* compiled from: MainTabAlbumSetViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "initAsync, finished";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public w4c(MainTabAlbumSetViewModel mainTabAlbumSetViewModel, Continuation<? super w4c> continuation) {
        super(2, continuation);
        this.this$0 = mainTabAlbumSetViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new w4c(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            MainTabAlbumSetViewModel mainTabAlbumSetViewModel = this.this$0;
            com.oplus.gallery.framework.abilities.data.model.a<tf0<?>> aVar = mainTabAlbumSetViewModel.d;
            if (aVar != null) {
                aVar.unregisterContentChangedListener(mainTabAlbumSetViewModel.p);
            }
            MainTabAlbumSetViewModel mainTabAlbumSetViewModel2 = this.this$0;
            boolean isPositiveOrderFromSetting = mainTabAlbumSetViewModel2.isPositiveOrderFromSetting();
            if (mainTabAlbumSetViewModel2.m != isPositiveOrderFromSetting) {
                mainTabAlbumSetViewModel2.m = isPositiveOrderFromSetting;
                com.oplus.gallery.framework.abilities.data.model.a<tf0<?>> aVar2 = mainTabAlbumSetViewModel2.d;
                if (aVar2 != null) {
                    aVar2.setPositiveOrder(isPositiveOrderFromSetting);
                }
            }
            MainTabAlbumSetViewModel mainTabAlbumSetViewModel3 = this.this$0;
            mainTabAlbumSetViewModel3.d = new p4c(mainTabAlbumSetViewModel3.m);
            MainTabAlbumSetViewModel mainTabAlbumSetViewModel4 = this.this$0;
            com.oplus.gallery.framework.abilities.data.model.a<tf0<?>> aVar3 = mainTabAlbumSetViewModel4.d;
            if (aVar3 != null) {
                aVar3.registerContentChangedListener(mainTabAlbumSetViewModel4.p);
            }
            this.this$0.refresh(false, "setDataModel");
            kg8.c(this.this$0.getTag(), 3, a.INSTANCE);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((w4c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
