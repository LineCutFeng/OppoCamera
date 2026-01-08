package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoSharedMediaProxy.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.sharedmedia.PhotoSharedMediaProxy$deleteSelectedFiles$1", f = "PhotoSharedMediaProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPhotoSharedMediaProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSharedMediaProxy.kt\ncom/oplus/gallery/photo_page/viewmodel/sharedmedia/PhotoSharedMediaProxy$deleteSelectedFiles$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,466:1\n1603#2,9:467\n1855#2:476\n1856#2:478\n1612#2:479\n1#3:477\n*S KotlinDebug\n*F\n+ 1 PhotoSharedMediaProxy.kt\ncom/oplus/gallery/photo_page/viewmodel/sharedmedia/PhotoSharedMediaProxy$deleteSelectedFiles$1\n*L\n135#1:467,9\n135#1:476\n135#1:478\n135#1:479\n135#1:477\n*E\n"})
/* loaded from: classes8.dex */
public final class ttg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Set<fue> $selected;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ttg(Set<fue> set, Continuation<? super ttg> continuation) {
        super(2, continuation);
        this.$selected = set;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ttg(this.$selected, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("PhotoShareAlbumProxy.deleteSelectedFiles");
            Set<fue> set = this.$selected;
            ArrayList arrayList = new ArrayList();
            for (fue fue : set) {
                String str = fue.b;
                if (str != null) {
                    arrayList.add(str);
                }
            }
            e01.k().h(arrayList);
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ttg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
