package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.photoeditor.editingvvm.watermark.dialog.CustomInfoEditDialogHelper;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class iwe implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5663a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iwe(Object obj, int i) {
        this.f5663a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f5663a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                mwe.c cVar = (mwe.c) obj;
                Intrinsics.checkNotNullParameter(cVar, "$positiveClick");
                cVar.b();
                return;
            case 1:
                ai5 ai5 = (ai5) obj;
                Intrinsics.checkNotNullParameter(ai5, "this$0");
                b3a<ai5> b3a = ai5.i;
                if (b3a != null) {
                    b3a.a(ai5);
                    return;
                }
                return;
            default:
                CustomInfoEditDialogHelper customInfoEditDialogHelper = (CustomInfoEditDialogHelper) obj;
                int i3 = CustomInfoEditDialogHelper.o;
                Intrinsics.checkNotNullParameter(customInfoEditDialogHelper, "this$0");
                CustomInfoEditDialogHelper.a aVar = customInfoEditDialogHelper.m;
                if (aVar != null) {
                    aVar.a();
                    return;
                }
                return;
        }
    }
}
