package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.view.KeyEvent;
import com.oplus.gallery.searchpage.a;
import com.oplus.gallery.searchpage.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class bzk implements DialogInterface.OnKeyListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2600a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bzk(Object obj, int i) {
        this.f2600a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        DialogInterface.OnCancelListener onCancelListener;
        int i2 = this.f2600a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                czk czk = (czk) obj;
                Intrinsics.checkNotNullParameter(czk, "this$0");
                if (i == 4 && keyEvent.getAction() == 1 && (onCancelListener = czk.e) != null) {
                    onCancelListener.onCancel(dialogInterface);
                }
                return false;
            case 1:
                Function0 function0 = (Function0) obj;
                if (i != 4 || keyEvent.getAction() != 1) {
                    return false;
                }
                if (function0 != null) {
                    function0.invoke();
                }
                dialogInterface.dismiss();
                return true;
            default:
                c cVar = (c) obj;
                Intrinsics.checkNotNullParameter(cVar, "this$0");
                if (i != 4 || keyEvent.getAction() != 1) {
                    return false;
                }
                c.a aVar = cVar.b;
                if (aVar != null) {
                    ((a) aVar).f15361a.R.H2();
                }
                dialogInterface.dismiss();
                cVar.f15364a = false;
                return true;
        }
    }
}
