package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import com.oplus.aiunit.vision.mwe;
import com.oplus.gallery.photo_page.ui.NotifyJumpToRecyclerFragment;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class kwe implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6496a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kwe(Object obj, int i) {
        this.f6496a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f6496a;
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
                dialogInterface.dismiss();
                c3a<ai5> c3a = ai5.k;
                if (c3a != null) {
                    c3a.a(ai5);
                    return;
                }
                return;
            default:
                NotifyJumpToRecyclerFragment notifyJumpToRecyclerFragment = (NotifyJumpToRecyclerFragment) obj;
                int i3 = NotifyJumpToRecyclerFragment.E;
                Intrinsics.checkNotNullParameter(notifyJumpToRecyclerFragment, "this$0");
                notifyJumpToRecyclerFragment.q2();
                return;
        }
    }
}
