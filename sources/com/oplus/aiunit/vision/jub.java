package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.business_lib.model.data.local.set.r;
import kotlin.jvm.functions.Function0;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class jub implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6055a;

    public /* synthetic */ jub(int i) {
        this.f6055a = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f6055a) {
            case 0:
                Uri[] uriArr = r.E;
                return "[getCoverCursorFromLocalMedia] coverOrder is empty";
            default:
                return "[enqueueForceFullSync] TYPE_FORCE_FULL";
        }
    }
}
