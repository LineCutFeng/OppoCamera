package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.appcompat.app.AlertDialog;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.gallery.photo_page.R$layout;
import com.oplus.gallery.photo_page.ui.PhotoFragment;
import com.oplus.gallery.photo_page.ui.section.details.PhotoDetailsPanelSection;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.IntelliFuncGuideDialogBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoDetailsPanelSection.kt */
/* loaded from: classes9.dex */
public final class xqf extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PhotoDetailsPanelSection this$0;

    /* compiled from: PhotoDetailsPanelSection.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function1<COUIAlertDialogBuilder, Unit> {
        final /* synthetic */ PhotoDetailsPanelSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoDetailsPanelSection photoDetailsPanelSection) {
            super(1);
            this.this$0 = photoDetailsPanelSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(COUIAlertDialogBuilder cOUIAlertDialogBuilder) {
            invoke(cOUIAlertDialogBuilder);
            return Unit.INSTANCE;
        }

        public final void invoke(COUIAlertDialogBuilder cOUIAlertDialogBuilder) {
            Intrinsics.checkNotNullParameter(cOUIAlertDialogBuilder, "builder");
            this.this$0.i = cOUIAlertDialogBuilder.show();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public xqf(PhotoDetailsPanelSection photoDetailsPanelSection) {
        super(1);
        this.this$0 = photoDetailsPanelSection;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool);
        return Unit.INSTANCE;
    }

    public final void invoke(Boolean bool) {
        AlertDialog alertDialog;
        Unit unit;
        Intrinsics.checkNotNull(bool);
        if (bool.booleanValue() && this.this$0.i == null) {
            Context requireContext = ((PhotoFragment) this.this$0.f13946a.w1()).requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            IntelliFuncGuideDialogBuilder intelliFuncGuideDialogBuilder = new IntelliFuncGuideDialogBuilder(requireContext);
            a aVar = new a(this.this$0);
            Intrinsics.checkNotNullParameter(aVar, "onCompleted");
            if (intelliFuncGuideDialogBuilder.b != null) {
                aVar.invoke((a) intelliFuncGuideDialogBuilder);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                new AsyncLayoutInflater(intelliFuncGuideDialogBuilder.f14388a).inflate(R$layout.photo_intelli_func_guide_dialog, null, new rq3(intelliFuncGuideDialogBuilder, new b5b(aVar, intelliFuncGuideDialogBuilder)));
            }
        } else if (!bool.booleanValue() && (alertDialog = this.this$0.i) != null) {
            alertDialog.dismiss();
        }
    }
}
