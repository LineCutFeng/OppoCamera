package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.h6n;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CardCaseAlbumViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.cardcase.viewmodel.CardCaseAlbumViewModel$ignoreUnselectedPaths$1", f = "CardCaseAlbumViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class l53 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<fue> $unselectedPaths;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l53(List<fue> list, Continuation<? super l53> continuation) {
        super(2, continuation);
        this.$unselectedPaths = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new l53(this.$unselectedPaths, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            b63 b63 = b63.f2224a;
            List<fue> list = this.$unselectedPaths;
            b63.getClass();
            Intrinsics.checkNotNullParameter(list, "blacklist");
            s6o.b();
            ArrayList arrayList = new ArrayList();
            Iterator<fue> it = list.iterator();
            while (true) {
                qlc qlc = null;
                if (!it.hasNext()) {
                    break;
                }
                MediaObject f = it.next().f();
                if (f instanceof qlc) {
                    qlc = (qlc) f;
                }
                if (qlc != null) {
                    arrayList.add(qlc);
                }
            }
            if (!arrayList.isEmpty()) {
                StringBuilder a2 = wdo.a("media_id IN (");
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    a2.append(((qlc) it2.next()).F());
                    a2.append(",");
                }
                try {
                    Result.Companion companion = Result.Companion;
                    int lastIndexOf = a2.lastIndexOf(",");
                    if (lastIndexOf > 0) {
                        a2.deleteCharAt(lastIndexOf);
                    }
                    a2.append(")");
                    h6n.a aVar = new h6n.a();
                    aVar.f6623a = 0;
                    aVar.b = 0;
                    aVar.g = a2.toString();
                    aVar.f = new z53();
                    new h6n(aVar).a();
                    kg8.e("CardCaseDataOperationApi", "updateCardCaseType, size: " + arrayList.size(), null);
                    obj2 = Result.m99constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                }
                Throwable r6 = Result.m102exceptionOrNullimpl(obj2);
                if (r6 != null) {
                    kg8.K("CardCaseDataOperationApi", "updateCardCaseType: ", r6);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((l53) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
