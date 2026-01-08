package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import java.util.Collection;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoSharedMediaProxy.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.sharedmedia.PhotoSharedMediaProxy$trackPageSelectModelClick$1", f = "PhotoSharedMediaProxy.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPhotoSharedMediaProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSharedMediaProxy.kt\ncom/oplus/gallery/photo_page/viewmodel/sharedmedia/PhotoSharedMediaProxy$trackPageSelectModelClick$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,466:1\n1774#2,4:467\n1#3:471\n*S KotlinDebug\n*F\n+ 1 PhotoSharedMediaProxy.kt\ncom/oplus/gallery/photo_page/viewmodel/sharedmedia/PhotoSharedMediaProxy$trackPageSelectModelClick$1\n*L\n147#1:467,4\n*E\n"})
/* loaded from: classes8.dex */
public final class bug extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $button;
    final /* synthetic */ Set<fue> $selected;
    int label;
    final /* synthetic */ vtg this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bug(Set<fue> set, vtg vtg, String str, Continuation<? super bug> continuation) {
        super(2, continuation);
        this.$selected = set;
        this.this$0 = vtg;
        this.$button = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new bug(this.$selected, this.this$0, this.$button, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.d("PhotoShareAlbumProxy.trackPageSelectModelClick");
            Set<fue> set = this.$selected;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                int i2 = 0;
                for (fue fue : set) {
                    MediaObject g = j45.g(fue);
                    Intrinsics.checkNotNull(g, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
                    if (((qlc) g).G() == 3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z && (i2 = i2 + 1) < 0) {
                        CollectionsKt.throwCountOverflow();
                    }
                }
                i = i2;
            } else {
                i = 0;
            }
            int size = this.$selected.size() - i;
            SharedAlbumResponse a2 = this.this$0.a();
            if (a2 != null) {
                e01.l().j(String.valueOf(a2.getAlbumId()), a2.getType(), this.$button, size, i);
            }
            qi8.g();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((bug) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
