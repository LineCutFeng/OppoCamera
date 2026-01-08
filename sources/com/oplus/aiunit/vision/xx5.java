package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.gallery.videoeditorpage.utlis.NetworkPermissionHelper;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class xx5 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12308a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xx5(Object obj, int i) {
        this.f12308a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f12308a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ay5 ay5 = (ay5) obj;
                Intrinsics.checkNotNullParameter(ay5, "this$0");
                Function0<Unit> function0 = ay5.c;
                if (function0 != null) {
                    function0.invoke();
                }
                h6i h6i = ay5.f;
                if (h6i != null) {
                    h6i.b();
                    return;
                }
                return;
            case 1:
                ae6 ae6 = (ae6) obj;
                ae6.getClass();
                dialogInterface.dismiss();
                vid.g(true);
                ae6.o();
                return;
            default:
                Function0 function02 = (Function0) obj;
                Lazy lazy = NetworkPermissionHelper.f15696a;
                NetworkPermissionHelper.a();
                if (function02 != null) {
                    function02.invoke();
                    return;
                }
                return;
        }
    }
}
