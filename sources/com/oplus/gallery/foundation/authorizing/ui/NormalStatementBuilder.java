package com.oplus.gallery.foundation.authorizing.ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.statement.COUILinkMovementMethod;
import com.oplus.aiunit.vision.hb5;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.foundation.authorizing.R$id;
import com.oplus.gallery.foundation.authorizing.R$layout;
import com.oplus.gallery.foundation.authorizing.ui.NormalStatementBuilder;
import com.support.dialog.R$style;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: NormalStatementBuilder.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/foundation/authorizing/ui/NormalStatementBuilder;", "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", "libauthorizing_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public class NormalStatementBuilder extends COUIAlertDialogBuilder {
    public static final /* synthetic */ int f = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f13957a;
    public View b;
    public TextView c;
    public TextView d;
    public AlertDialog e;

    /* compiled from: NormalStatementBuilder.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $exception;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$exception = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return hb5.b(this.$exception, new StringBuilder("exception: "));
        }
    }

    public /* synthetic */ NormalStatementBuilder(Context context) {
        this(context, R$style.COUIAlertDialog_BottomWarning);
    }

    public final void a(CharSequence charSequence) {
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void b(CharSequence charSequence) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setVisibility(0);
            textView.setText(charSequence);
        }
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog create() {
        setView(this.b);
        setBlurBackgroundDrawable(false);
        AlertDialog create = super.create();
        this.e = create;
        if (create != null) {
            create.setCanceledOnTouchOutside(false);
            create.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.oplus.aiunit.vision.mld
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    int i = NormalStatementBuilder.f;
                    AlertDialog alertDialog = AlertDialog.this;
                    Intrinsics.checkNotNullParameter(alertDialog, "$this_apply");
                    Window window = alertDialog.getWindow();
                    if (window != null) {
                        window.setWindowAnimations(com.oplus.gallery.foundation.authorizing.R$style.Animation_COUI_Dialog_NoEnterAnimation);
                    }
                }
            });
        }
        AlertDialog alertDialog = this.e;
        Intrinsics.checkNotNull(alertDialog, "null cannot be cast to non-null type androidx.appcompat.app.AlertDialog");
        return alertDialog;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog show() {
        Activity activity;
        boolean z;
        Object obj;
        Context context = this.f13957a;
        AlertDialog alertDialog = null;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.m99constructorimpl(super.show());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r0 = Result.m102exceptionOrNullimpl(obj);
        if (r0 != null) {
            kg8.s("NormalStatementDialog", 3, null, new a(r0), 4);
        }
        if (!Result.m105isFailureimpl(obj)) {
            alertDialog = obj;
        }
        return alertDialog;
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public NormalStatementBuilder(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f13957a = context;
        View inflate = LayoutInflater.from(context).inflate(R$layout.dialog_normal_statement_view, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R$id.security_describe_message);
        COUILinkMovementMethod cOUILinkMovementMethod = COUILinkMovementMethod.INSTANCE;
        textView.setMovementMethod(cOUILinkMovementMethod);
        this.c = textView;
        TextView textView2 = (TextView) inflate.findViewById(R$id.security_details_link);
        textView2.setMovementMethod(cOUILinkMovementMethod);
        this.d = textView2;
        this.b = inflate;
    }
}
