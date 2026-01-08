package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import androidx.annotation.ColorInt;
import androidx.annotation.IdRes;
import androidx.appcompat.app.AlertDialog;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseAlertDialog.kt */
@SourceDebugExtension({"SMAP\nBaseAlertDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseAlertDialog.kt\ncom/oplus/gallery/foundation/ui/dialog/base/BaseAlertDialog\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,288:1\n215#2,2:289\n*S KotlinDebug\n*F\n+ 1 BaseAlertDialog.kt\ncom/oplus/gallery/foundation/ui/dialog/base/BaseAlertDialog\n*L\n150#1:289,2\n*E\n"})
/* loaded from: classes9.dex */
public abstract class tm1<T> {

    /* renamed from: a  reason: collision with root package name */
    public final pn1<?> f10411a;
    @JvmField
    public AlertDialog b;
    public final tm1<T>.a c;
    public final Lazy d = LazyKt.lazy(b.INSTANCE);

    /* compiled from: BaseAlertDialog.kt */
    /* loaded from: classes9.dex */
    public final class a implements DialogInterface.OnDismissListener {

        /* renamed from: a  reason: collision with root package name */
        public DialogInterface.OnDismissListener f10412a;

        public a(DialogInterface.OnDismissListener onDismissListener) {
            this.f10412a = onDismissListener;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            boolean z;
            tm1<T> tm1 = tm1.this;
            if (Intrinsics.areEqual(tm1.b, dialogInterface) || dialogInterface == null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                tm1.h(dialogInterface);
                DialogInterface.OnDismissListener onDismissListener = this.f10412a;
                if (onDismissListener != null) {
                    onDismissListener.onDismiss(dialogInterface);
                    return;
                }
                return;
            }
            kg8.e("BaseAlertDialog", "onDismiss: not callback " + dialogInterface, null);
        }
    }

    /* compiled from: BaseAlertDialog.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<HashMap<Integer, Integer>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final HashMap<Integer, Integer> invoke() {
            return new HashMap<>();
        }
    }

    public tm1(pn1<?> pn1) {
        Intrinsics.checkNotNullParameter(pn1, "builder");
        this.f10411a = pn1;
        tm1<T>.a aVar = new a(pn1.c);
        this.c = aVar;
        pn1.d().setOnDismissListener(aVar);
    }

    public final void a() {
        AlertDialog alertDialog = this.b;
        if (alertDialog != null) {
            alertDialog.cancel();
        }
    }

    public void b() {
        AlertDialog alertDialog = this.b;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    public final <V extends View> V c(@IdRes int i) {
        AlertDialog alertDialog = this.b;
        if (alertDialog != null) {
            return (V) alertDialog.findViewById(i);
        }
        return null;
    }

    public final Context d() {
        Context context;
        AlertDialog alertDialog = this.b;
        if (alertDialog != null) {
            context = alertDialog.getContext();
        } else {
            context = null;
        }
        if (context != null) {
            return context;
        }
        Context c = this.f10411a.c();
        Intrinsics.checkNotNullExpressionValue(c, "<get-context>(...)");
        return c;
    }

    public final Window e() {
        AlertDialog alertDialog = this.b;
        if (alertDialog != null) {
            return alertDialog.getWindow();
        }
        return null;
    }

    public final boolean f() {
        AlertDialog alertDialog = this.b;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return false;
        }
        return true;
    }

    public final void g() {
        for (Map.Entry entry : ((HashMap) this.d.getValue()).entrySet()) {
            i(((Number) entry.getKey()).intValue(), (Integer) entry.getValue());
        }
    }

    public void h(DialogInterface dialogInterface) {
        kg8.e("BaseAlertDialog", "onDismiss", null);
    }

    public final void i(int i, @ColorInt Integer num) {
        Button button;
        AlertDialog alertDialog = this.b;
        if (alertDialog != null && (button = alertDialog.getButton(i)) != null && num != null) {
            button.setTextColor(num.intValue());
            ((HashMap) this.d.getValue()).put(Integer.valueOf(i), num);
        }
    }

    public final void j(DialogInterface.OnDismissListener onDismissListener) {
        tm1<T>.a aVar = this.c;
        if (aVar != null) {
            aVar.f10412a = onDismissListener;
        }
        this.f10411a.c = onDismissListener;
    }

    public void k() {
        boolean z;
        Object obj;
        AlertDialog alertDialog;
        Window window;
        s6o.a();
        pn1<?> pn1 = this.f10411a;
        Context c = pn1.c();
        Intrinsics.checkNotNullExpressionValue(c, "<get-context>(...)");
        Activity b2 = pn1.b(c);
        boolean z2 = true;
        if (b2 == null || !b2.isFinishing()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (b2 == null || !b2.isDestroyed()) {
                z2 = false;
            }
            if (!z2) {
                AlertDialog alertDialog2 = this.b;
                if (alertDialog2 == null) {
                    try {
                        Result.Companion companion = Result.Companion;
                        AlertDialog show = pn1.d().show(null);
                        Boolean bool = pn1.d;
                        if (bool != null) {
                            show.setCanceledOnTouchOutside(bool.booleanValue());
                        }
                        Intrinsics.checkNotNullExpressionValue(show, "apply(...)");
                        this.b = show;
                        obj = Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                    if (r0 != null) {
                        jq.a("show: builder showInternal error: ", r0, "BaseAlertDialog", null);
                    }
                } else {
                    alertDialog2.show();
                }
                if (!(!csd.b(34) || (alertDialog = this.b) == null || (window = alertDialog.getWindow()) == null)) {
                    window.addFlags(Integer.MIN_VALUE);
                }
                g();
                return;
            }
        }
        kg8.K("BaseAlertDialog", "show: activity is destroyed:", null);
    }
}
