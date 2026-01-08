package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.standard_lib.file.utils.a;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SelectionAlbumPanelDialog.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.albums.ui.SelectionAlbumPanelDialog$dealCreateAlbum$1", f = "SelectionAlbumPanelDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class xrj extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $realAlbumName;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xrj(String str, Continuation<? super xrj> continuation) {
        super(2, continuation);
        this.$realAlbumName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xrj(this.$realAlbumName, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            zb0 q = zb0.q();
            String str = this.$realAlbumName;
            boolean z = z8d.d;
            ArrayList arrayList = new ArrayList();
            for (String str2 : OplusEnvironment.a()) {
                String h = oj5.k.h(str2, str);
                if (h != null) {
                    arrayList.add(Integer.valueOf(a.e(h)));
                }
            }
            Intrinsics.checkNotNullExpressionValue(arrayList, "getBucketIdList(...)");
            q.p(CollectionsKt.toSet(arrayList));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xrj) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
