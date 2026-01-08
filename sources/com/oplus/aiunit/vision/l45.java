package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.framework.abilities.data.model.a;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class l45 implements o9e {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m45 f6609a;

    public /* synthetic */ l45(m45 m45) {
        this.f6609a = m45;
    }

    @Override // com.oplus.aiunit.vision.o9e
    public final void onContentChanged(a aVar, Uri uri) {
        m45 m45 = this.f6609a;
        Intrinsics.checkNotNullParameter(m45, "this$0");
        Intrinsics.checkNotNullParameter(aVar, "<anonymous parameter 0>");
        Iterator it = m45.f.iterator();
        while (it.hasNext()) {
            ((o9e) it.next()).onContentChanged(m45.b, uri);
        }
    }
}
