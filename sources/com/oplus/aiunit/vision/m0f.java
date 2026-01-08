package com.oplus.aiunit.vision;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetDetailAlbumViewModel;
import com.oplus.gallery.business_lib.api.IScanDM;
import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PersonPetDetailAlbumViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetDetailAlbumViewModel$manualDisbandPersonPetGroup$1", f = "PersonPetDetailAlbumViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class m0f extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ PersonPetDetailAlbumViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m0f(PersonPetDetailAlbumViewModel personPetDetailAlbumViewModel, Continuation<? super m0f> continuation) {
        super(2, continuation);
        this.this$0 = personPetDetailAlbumViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new m0f(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        z0f z0f;
        int i;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            y45 y45 = y45.f12397a;
            a d = y45.d(new Bundle(), "/PersonPet/PersonPetGroupAlbumSet");
            Intrinsics.checkNotNull(d, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.model.PersonPetGroupAlbumSetModel");
            Application application = this.this$0.getApplication();
            fue b = fue.b(this.this$0.J());
            Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
            Intrinsics.checkNotNullParameter(application, "context");
            Intrinsics.checkNotNullParameter(b, "path");
            wmc mediaSet = ((k1f) d).getMediaSet();
            if (mediaSet instanceof z0f) {
                z0f = (z0f) mediaSet;
            } else {
                z0f = null;
            }
            boolean z = false;
            if (z0f != null) {
                Intrinsics.checkNotNullParameter(application, "context");
                Intrinsics.checkNotNullParameter(b, "path");
                IScanDM i2 = e01.i();
                String str = b.b;
                Intrinsics.checkNotNullExpressionValue(str, "getSuffix(...)");
                i = i2.d(CollectionsKt.listOf(Long.valueOf(Long.parseLong(str))), application);
            } else {
                i = 0;
            }
            if (i > 0) {
                k1f.f6125a = true;
            }
            PersonPetDetailAlbumViewModel personPetDetailAlbumViewModel = this.this$0;
            u1f u1f = u1f.f10616a;
            personPetDetailAlbumViewModel.B = u1f.d(MapsKt.emptyMap(), MapsKt.emptyMap()).size();
            MutableLiveData<Boolean> mutableLiveData = this.this$0.w;
            if (i > 0) {
                z = true;
            }
            mutableLiveData.postValue(Boxing.boxBoolean(z));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((m0f) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
