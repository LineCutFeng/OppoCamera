package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.vision.czk;
import com.oplus.aiunit.vision.jle;
import com.oplus.aiunit.vision.tj7;
import com.oplus.aiunit.vision.y18;
import com.oplus.gallery.videoeditorpage.video.business.track.view.PipSelector;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class uj3 implements CloudDataType.CloudDataTypeAction, czk.a, by2, haa, PipSelector.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f10832a;

    public /* synthetic */ uj3(Object obj) {
        this.f10832a = obj;
    }

    @Override // com.oplus.aiunit.vision.by2
    public final void a() {
        tj7.f fVar = (tj7.f) this.f10832a;
        Intrinsics.checkNotNullParameter(fVar, "$finishListener");
        y18.a.a(fVar, false, 0, 6);
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.y5.invoke$lambda$0((jle) this.f10832a);
    }

    @Override // com.heytap.cloudkit.libsync.service.CloudDataType.CloudDataTypeAction
    public final void forEach(CloudDataType cloudDataType) {
        ((CloudIOScheduler) this.f10832a).deleteAllImpl(cloudDataType);
    }
}
