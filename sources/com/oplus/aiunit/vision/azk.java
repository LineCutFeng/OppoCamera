package com.oplus.aiunit.vision;

import android.app.Dialog;
import android.content.DialogInterface;
import com.oplus.gallery.business_lib.template.editor.adapter.BaseRecyclerAdapter;
import com.oplus.gallery.searchpage.a;
import com.oplus.gallery.searchpage.c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class azk implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2161a;
    public final /* synthetic */ Object b;

    public /* synthetic */ azk(Object obj, int i) {
        this.f2161a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f2161a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                czk czk = (czk) obj;
                Intrinsics.checkNotNullParameter(czk, "this$0");
                DialogInterface.OnCancelListener onCancelListener = czk.e;
                if (onCancelListener != null) {
                    onCancelListener.onCancel(dialogInterface);
                    return;
                }
                return;
            case 1:
                mm9 mm9 = (mm9) obj;
                Intrinsics.checkNotNullParameter(mm9, "this$0");
                if (e8k.g()) {
                    kg8.K("HEIFImageTransformOperation", "createTransformDialog.onClick() isFastDoubleClick", null);
                }
                if (dialogInterface instanceof Dialog) {
                    Dialog dialog = (Dialog) dialogInterface;
                    if (dialog.isShowing()) {
                        kg8.e("HEIFImageTransformOperation", "createTransformDialog onClick cancel", null);
                        dialog.dismiss();
                        mm9.cancel();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                Function0 function0 = (Function0) obj;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            case 3:
                c cVar = (c) obj;
                Intrinsics.checkNotNullParameter(cVar, "this$0");
                c.a aVar = cVar.b;
                if (aVar != null) {
                    ((a) aVar).f15361a.R.H2();
                }
                cVar.f15364a = false;
                return;
            default:
                ae6 ae6 = (ae6) obj;
                ae6.getClass();
                dialogInterface.dismiss();
                ae6.u();
                te6 te6 = ae6.d;
                if (te6 == null) {
                    kg8.o("EditorBaseState", "controller is null!", null);
                    return;
                }
                BaseRecyclerAdapter baseRecyclerAdapter = te6.f;
                if (baseRecyclerAdapter == null) {
                    kg8.o("EditorBaseState", "adapter is null!", null);
                    return;
                } else {
                    baseRecyclerAdapter.notifyDataSetChanged();
                    return;
                }
        }
    }
}
