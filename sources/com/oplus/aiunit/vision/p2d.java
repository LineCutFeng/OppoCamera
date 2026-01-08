package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.m2d;
import com.oplus.aiunit.vision.tpi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ModelDownloadScanner.kt */
/* loaded from: classes9.dex */
public final class p2d implements tpi.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m2d f8321a;

    public p2d(m2d m2d) {
        this.f8321a = m2d;
    }

    @Override // com.oplus.aiunit.vision.tpi.b
    public final void a(HashMap<String, qpi> hashMap) {
        Intrinsics.checkNotNullParameter(hashMap, "modelInfoMap");
        m2d m2d = this.f8321a;
        m2d.getClass();
        ArrayList arrayList = new ArrayList();
        io7 io7 = new io7();
        Context context = m2d.f7021a;
        m2d.a aVar = m2d.b;
        arrayList.add(new jo7(context, io7, aVar));
        arrayList.add(new kib(context, new iib(context), aVar));
        arrayList.add(new w87(context, new u87(context), aVar));
        arrayList.add(new tbd(context, new sbd(), aVar));
        arrayList.add(new lgh(context, new kgh(context), aVar));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b3d b3d = (b3d) it.next();
            b3d.d.e = hashMap.get(b3d.m());
        }
        m2d.a(m2d, arrayList);
    }

    @Override // com.oplus.aiunit.vision.tpi.b
    public final void onFailure(int i) {
        mq.b("onFailure, code=", i, "GalleryScan.ModelDownloadScanner", 3);
    }
}
