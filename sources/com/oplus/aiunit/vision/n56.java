package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel$updateMoreListData$1", f = "EditShortcutAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class n56 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ EditShortcutAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public n56(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel, Continuation<? super n56> continuation) {
        super(2, continuation);
        this.this$0 = editShortcutAlbumSetViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n56(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        apa apa;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            r56 r56 = this.this$0.getModel();
            if (r56 != null) {
                boolean z = false;
                if (bq4.e("feature_is_support_safe_box_album", false, 6) && bq4.d("show_safe_box_album", true, true)) {
                    z = true;
                }
                a<wmc> aVar = r56.b.get(EditGroupType.Shortcut);
                if (aVar instanceof apa) {
                    apa = (apa) aVar;
                } else {
                    apa = null;
                }
                if (apa != null) {
                    apa.updateSafeBoxStatus(z);
                }
            }
            EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel = this.this$0;
            editShortcutAlbumSetViewModel.refresh(editShortcutAlbumSetViewModel.getDiffEnable(), "updateMoreListData");
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((n56) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
