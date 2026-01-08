package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetGroupAlbumSetViewModel;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PersonPetGroupAlbumSetViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetGroupAlbumSetViewModel$refreshItemViewData$1", f = "PersonPetGroupAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPersonPetGroupAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetGroupAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/personpet/viewmodel/PersonPetGroupAlbumSetViewModel$refreshItemViewData$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,204:1\n1#2:205\n*E\n"})
/* loaded from: classes8.dex */
public final class m1f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ fue $path;
    int label;
    final /* synthetic */ PersonPetGroupAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m1f(PersonPetGroupAlbumSetViewModel personPetGroupAlbumSetViewModel, fue fue, Continuation<? super m1f> continuation) {
        super(2, continuation);
        this.this$0 = personPetGroupAlbumSetViewModel;
        this.$path = fue;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new m1f(this.this$0, this.$path, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object[] objArr = this.this$0.getReloadInfo().b;
            fue fue = this.$path;
            int length = objArr.length;
            int i = 0;
            while (true) {
                obj2 = null;
                if (i >= length) {
                    break;
                }
                Object obj3 = objArr[i];
                AlbumViewData albumViewData = (AlbumViewData) obj3;
                if (albumViewData != null) {
                    obj2 = albumViewData.getId();
                }
                if (Intrinsics.areEqual(obj2, fue.toString())) {
                    obj2 = obj3;
                    break;
                }
                i++;
            }
            AlbumViewData albumViewData2 = (AlbumViewData) obj2;
            if (albumViewData2 != null) {
                PersonPetGroupAlbumSetViewModel personPetGroupAlbumSetViewModel = this.this$0;
                boolean i2 = personPetGroupAlbumSetViewModel.d.i(this.$path);
                Bundle supportedAbilities = albumViewData2.getSupportedAbilities();
                if (supportedAbilities != null) {
                    supportedAbilities.putBoolean("isSelected", i2);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((m1f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
