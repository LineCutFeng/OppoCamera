package com.oplus.aiunit.vision;

import android.view.View;
import com.oplus.gallery.foundation.networkaccess.db.DownloadDb;
import com.oplus.gallery.photo_page.viewmodel.menucontrol.e;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class rt5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9613a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rt5(int i, Object obj, Object obj2, Object obj3) {
        this.f9613a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f9613a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i) {
            case 0:
                DownloadDb downloadDb = (DownloadDb) obj3;
                downloadDb.d().b((String) obj2);
                downloadDb.c().c(((tt7) obj).f());
                return;
            default:
                seg seg = (seg) obj3;
                View view = (View) obj2;
                e.d dVar = (e.d) obj;
                Intrinsics.checkNotNullParameter(seg, "this$0");
                Intrinsics.checkNotNullParameter(view, "$anchor");
                Intrinsics.checkNotNullParameter(dVar, "$textTips");
                seg.g(view, dVar);
                return;
        }
    }
}
