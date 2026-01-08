package com.oplus.aiunit.vision;

import android.app.Application;
import android.os.Bundle;
import android.util.Pair;
import com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetAlbumSetViewModel;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.abilities.data.model.a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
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

/* compiled from: PersonPetAlbumSetViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.personpet.viewmodel.PersonPetAlbumSetViewModel$manualCreatePersonPetGroup$1", f = "PersonPetAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPersonPetAlbumSetViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PersonPetAlbumSetViewModel.kt\ncom/oplus/gallery/albumsetpage/personpet/viewmodel/PersonPetAlbumSetViewModel$manualCreatePersonPetGroup$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,172:1\n1#2:173\n*E\n"})
/* loaded from: classes8.dex */
public final class tze extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<fue> $paths;
    int label;
    final /* synthetic */ PersonPetAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tze(PersonPetAlbumSetViewModel personPetAlbumSetViewModel, List<fue> list, Continuation<? super tze> continuation) {
        super(2, continuation);
        this.this$0 = personPetAlbumSetViewModel;
        this.$paths = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new tze(this.this$0, this.$paths, continuation);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: androidx.lifecycle.MutableLiveData<java.lang.Integer> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        z0f z0f;
        wmc wmc;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            y45 y45 = y45.f12397a;
            a d = y45.d(new Bundle(), "/PersonPet/PersonPetGroupAlbumSet");
            Intrinsics.checkNotNull(d, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.data.model.PersonPetGroupAlbumSetModel");
            Application application = this.this$0.getApplication();
            List<fue> list = this.$paths;
            Intrinsics.checkNotNullParameter(application, "context");
            Intrinsics.checkNotNullParameter(list, "paths");
            wmc mediaSet = ((k1f) d).getMediaSet();
            Pair pair = null;
            if (mediaSet instanceof z0f) {
                z0f = (z0f) mediaSet;
            } else {
                z0f = null;
            }
            if (z0f != null) {
                Intrinsics.checkNotNullParameter(application, "context");
                Intrinsics.checkNotNullParameter(list, "paths");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (fue fue : list) {
                    MediaObject f = fue.f();
                    if (f instanceof wmc) {
                        wmc = (wmc) f;
                    } else {
                        wmc = null;
                    }
                    if (wmc instanceof uwe) {
                        Object obj2 = linkedHashMap.get(0);
                        if (obj2 == null) {
                            obj2 = new ArrayList();
                            linkedHashMap.put(0, obj2);
                        }
                        ((ArrayList) obj2).add(fue);
                    } else if (wmc instanceof l3f) {
                        Object obj3 = linkedHashMap.get(1);
                        if (obj3 == null) {
                            obj3 = new ArrayList();
                            linkedHashMap.put(1, obj3);
                        }
                        ((ArrayList) obj3).add(fue);
                    }
                }
                pair = e01.i().B(application, linkedHashMap);
            }
            if (pair != null) {
                this.this$0.c.postValue(pair.second);
            }
            fn0.h("manual", null, null, null, null, null, 62);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((tze) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
