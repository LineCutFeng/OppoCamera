package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel$removeFromShortcutAsync$2", f = "EditShortcutAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class m56 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ AlbumViewData $viewData;
    int label;
    final /* synthetic */ EditShortcutAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m56(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel, int i, AlbumViewData albumViewData, Continuation<? super m56> continuation) {
        super(2, continuation);
        this.this$0 = editShortcutAlbumSetViewModel;
        this.$index = i;
        this.$viewData = albumViewData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new m56(this.this$0, this.$index, this.$viewData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Boolean bool;
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel = this.this$0;
            k66 k66 = editShortcutAlbumSetViewModel.m;
            if (k66 != null) {
                bool = Boxing.boxBoolean(k66.h(editShortcutAlbumSetViewModel.getContext(), EditGroupType.Shortcut, this.$index, this.$viewData));
            } else {
                bool = null;
            }
            MutableLiveData<m76> mutableLiveData = this.this$0.k;
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                z = false;
            }
            mutableLiveData.postValue(new m76(z, this.$viewData, null, null));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((m56) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
