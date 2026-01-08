package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import com.oplus.gallery.foundation.database.album.entry.CoverItem;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AlbumViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.AlbumViewModel$setCover$1", f = "AlbumViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class cn0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $coverItemPath;
    int label;
    final /* synthetic */ AlbumViewModel this$0;

    /* compiled from: AlbumViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $coverItemPath;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$coverItemPath = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "setCover,coverItemPath=" + this.$coverItemPath;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cn0(String str, AlbumViewModel albumViewModel, Continuation<? super cn0> continuation) {
        super(2, continuation);
        this.$coverItemPath = str;
        this.this$0 = albumViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new cn0(this.$coverItemPath, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        qlc qlc;
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            kg8.c("AlbumViewModel", 3, new a(this.$coverItemPath));
            fue b = fue.b(this.$coverItemPath);
            Intrinsics.checkNotNullExpressionValue(b, "fromString(...)");
            MediaObject g = j45.g(b);
            if (g instanceof qlc) {
                qlc = (qlc) g;
            } else {
                qlc = null;
            }
            if (qlc == null) {
                return Unit.INSTANCE;
            }
            CoverItem coverItem = new CoverItem(qlc.z(), qlc.w(), qlc.p(), qlc.q(), true);
            AlbumViewModel albumViewModel = this.this$0;
            com.oplus.gallery.framework.abilities.data.model.a<qlc> model = albumViewModel.getModel();
            if (model != null) {
                z = model.setCoverItems(CollectionsKt.mutableListOf(coverItem));
            } else {
                z = false;
            }
            albumViewModel.p.postValue(Boxing.boxBoolean(z));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((cn0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
