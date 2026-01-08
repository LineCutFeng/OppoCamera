package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.d4a;
import com.oplus.aiunit.vision.hb0;
import com.oplus.gallery.photoeditor.editingvvm.aihd.AihdStatus;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class gb0 implements d4a.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ hb0 f4500a;

    public /* synthetic */ gb0(hb0 hb0) {
        this.f4500a = hb0;
    }

    @Override // com.oplus.aiunit.vision.d4a.a
    public final void a(Object obj, String str) {
        hb0 hb0 = this.f4500a;
        Intrinsics.checkNotNullParameter(hb0, "this$0");
        Intrinsics.checkNotNullParameter(str, "<anonymous parameter 0>");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) obj).intValue();
        kg8.c("AihdVM", 3, new hb0.g(intValue));
        k8i<eb0> k8i = hb0.i;
        if (k8i != null) {
            k8i.a(new eb0(AihdStatus.STATUS_UPDATE_PROCESS, null, null, null, intValue, null, 93));
        }
    }
}
