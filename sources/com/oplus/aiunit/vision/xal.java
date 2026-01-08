package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentKt;
import androidx.fragment.app.FragmentManager;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.business_lib.selectionpage.SelectInputData;
import com.oplus.gallery.photoeditor.editingvvm.sticker.StickerSection;
import com.oplus.gallery.standard_lib.ui.panel.PanelDialog;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: StickerSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.sticker.StickerSection$enterAddStickerSelectDialog$1", f = "StickerSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class xal extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ StickerSection this$0;

    /* compiled from: StickerSection.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function2<String, Bundle, Unit> {
        final /* synthetic */ StickerSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(StickerSection stickerSection) {
            super(2);
            this.this$0 = stickerSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, Bundle bundle) {
            invoke(str, bundle);
            return Unit.INSTANCE;
        }

        public final void invoke(String str, Bundle bundle) {
            Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            this.this$0.c.Y().t();
            StickerSection stickerSection = this.this$0;
            doj doj = StickerSection.T;
            han.e(stickerSection.j, "StickerVM/OnSelectionFinished", bundle);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xal(StickerSection stickerSection, Continuation<? super xal> continuation) {
        super(2, continuation);
        this.this$0 = stickerSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new xal(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FragmentManager fragmentManager;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            FragmentActivity activity = this.this$0.c.Y().getActivity();
            if (activity != null) {
                fragmentManager = activity.getSupportFragmentManager();
            } else {
                fragmentManager = null;
            }
            Bundle createBundle = new SelectInputData(0, false, false, 0, 0, 0, 0, 0, 0, R$color.base_placeholder_night_color, 0, 0, 0, null, 0, null, null, null, null, BundleKt.bundleOf(TuplesKt.to("is_need_dismiss_anim", Boxing.boxBoolean(true))), "from_picture_editor", null, false, 0, 0, false, false, 132644341, null).createBundle();
            createBundle.putString("request_key", "saveAsStickerOperation.requestKey");
            PanelDialog panelDialog = (PanelDialog) k53.a(fragmentManager, createBundle, new pkh("router://main/selection_panel_dialog"), 8);
            if (panelDialog != null) {
                FragmentKt.setFragmentResultListener(panelDialog, "saveAsStickerOperation.requestKey", new a(this.this$0));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((xal) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
