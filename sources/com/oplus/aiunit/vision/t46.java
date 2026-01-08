package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.albumsetpage.shortcutedit.utils.EditGroupType;
import com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel;
import com.oplus.gallery.basebiz.uikit.AlbumViewData;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EditShortcutAlbumSetViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.shortcutedit.viewmodel.EditShortcutAlbumSetViewModel$changeShortcutAddStateAsync$2", f = "EditShortcutAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class t46 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ EditGroupType $clickType;
    final /* synthetic */ int $index;
    final /* synthetic */ View $itemView;
    final /* synthetic */ boolean $needAdd;
    final /* synthetic */ AlbumViewData $viewData;
    int label;
    final /* synthetic */ EditShortcutAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t46(EditShortcutAlbumSetViewModel editShortcutAlbumSetViewModel, EditGroupType editGroupType, AlbumViewData albumViewData, int i, boolean z, View view, Continuation<? super t46> continuation) {
        super(2, continuation);
        this.this$0 = editShortcutAlbumSetViewModel;
        this.$clickType = editGroupType;
        this.$viewData = albumViewData;
        this.$index = i;
        this.$needAdd = z;
        this.$itemView = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new t46(this.this$0, this.$clickType, this.$viewData, this.$index, this.$needAdd, this.$itemView, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00cb, code lost:
        if (r0 == false) goto L_0x00cd;
     */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x010d  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0113  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
        // Method dump skipped, instructions count: 446
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.t46.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((t46) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
