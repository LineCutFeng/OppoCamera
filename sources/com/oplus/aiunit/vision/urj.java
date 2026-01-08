package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionActivity;
import com.oplus.gallery.business_lib.api.IPictureEditorDM;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SelectionActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionActivity$dealSetWallpaper$1", f = "SelectionActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class urj extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Set<fue> $selectedItems;
    int label;
    final /* synthetic */ SelectionActivity this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public urj(Set<fue> set, SelectionActivity selectionActivity, Continuation<? super urj> continuation) {
        super(2, continuation);
        this.$selectedItems = set;
        this.this$0 = selectionActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new urj(this.$selectedItems, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            fue fue = (fue) CollectionsKt.last(this.$selectedItems);
            SelectionActivity.r0(this.this$0, CollectionsKt.listOf(fue));
            Uri d = j45.d(fue);
            if (d != null) {
                ((IPictureEditorDM) u6j.b.b(IPictureEditorDM.class, ga5.f4494a)).a(this.this$0, d);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((urj) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
