package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.DialogInterface;
import com.oplus.aiunit.vision.eo3;
import com.oplus.gallery.sharedalbumpage.ui.SharedAlbumMainFragment;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class nld implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7642a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nld(Object obj, int i) {
        this.f7642a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f7642a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                qld qld = (qld) obj;
                Intrinsics.checkNotNullParameter(qld, "this$0");
                d3a<qld> d3a = qld.i;
                if (d3a != null) {
                    d3a.a(qld);
                    return;
                }
                return;
            case 1:
                prk prk = (prk) obj;
                Intrinsics.checkNotNullParameter(prk, "this$0");
                prk.b();
                return;
            case 2:
                eo3.a.a((Activity) obj, dialogInterface, i);
                return;
            default:
                Function0 function0 = (Function0) obj;
                int i3 = SharedAlbumMainFragment.e0;
                vid.h(true);
                if (function0 != null) {
                    function0.invoke();
                }
                dialogInterface.dismiss();
                return;
        }
    }
}
