package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import androidx.annotation.StyleRes;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.tm1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseAlertDialog.kt */
/* loaded from: classes9.dex */
public abstract class pn1<T extends tm1<?>> {

    /* renamed from: a  reason: collision with root package name */
    public final COUIAlertDialogBuilder f8573a;
    public final Lazy b;
    public DialogInterface.OnDismissListener c;
    public Boolean d;

    public pn1(@StyleRes int i, Context context, @StyleRes Integer num) {
        COUIAlertDialogBuilder cOUIAlertDialogBuilder;
        Intrinsics.checkNotNullParameter(context, "srcContext");
        if (num == null) {
            cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context, i);
        } else {
            cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context, num.intValue(), i);
        }
        this.f8573a = cOUIAlertDialogBuilder;
        this.b = LazyKt.lazy(new on1(this));
    }

    public static Activity b(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        return b(baseContext);
    }

    public abstract T a();

    public final Context c() {
        return (Context) this.b.getValue();
    }

    public COUIAlertDialogBuilder d() {
        return this.f8573a;
    }

    public final void e(boolean z) {
        d().setCancelable(z);
    }

    public final void f(boolean z) {
        this.d = Boolean.valueOf(z);
    }

    public final void g(DialogInterface.OnCancelListener onCancelListener) {
        d().setOnCancelListener(onCancelListener);
    }

    public pn1<T> h(DialogInterface.OnKeyListener onKeyListener) {
        d().setOnKeyListener(onKeyListener);
        return this;
    }

    public final void i(int i) {
        d().mo84setTitle(i);
    }

    public final void j(CharSequence charSequence) {
        d().mo85setTitle(charSequence);
    }
}
