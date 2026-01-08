package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.j45;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: ChangeNotifier.java */
/* loaded from: classes8.dex */
public final class u93 {

    /* renamed from: a  reason: collision with root package name */
    public final wmc f10704a;
    public final AtomicBoolean b = new AtomicBoolean(true);

    public u93(wmc wmc, Uri uri) {
        this.f10704a = wmc;
        j45.m(uri, this);
    }

    public final void a(Uri uri) {
        boolean j0 = bi8.j0();
        AtomicBoolean atomicBoolean = this.b;
        wmc wmc = this.f10704a;
        if (j0) {
            kg8.e("ChangeNotifier", "onChange mContentDirty.get=" + atomicBoolean.get() + " mMediaSet=" + wmc, null);
        }
        if (atomicBoolean.compareAndSet(false, true)) {
            wmc.W(uri);
        }
    }

    @ogl
    public void onChange(j45.a aVar) {
        if (bi8.j0()) {
            kg8.e("ChangeNotifier", "onChange: change dirty.", null);
        }
        a(null);
    }

    public u93(wmc wmc, Uri[] uriArr, boolean z) {
        this.f10704a = wmc;
        for (Uri uri : uriArr) {
            j45.m(uri, this);
        }
        if (z) {
            fh2.b.b(0, this);
        }
    }
}
