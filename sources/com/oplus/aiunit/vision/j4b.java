package com.oplus.aiunit.vision;

import android.view.Display;
import com.oplus.aiunit.vision.fel;
import com.oplus.aiunit.vision.jle;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.tbl.exoplayer2.video.VideoFrameReleaseHelper;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.function.IOConsumer;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOSpliterator;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class j4b implements fel.a, haa, bkl, VideoFrameReleaseHelper.DisplayHelper.Listener, IOFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Object f5745a;

    public /* synthetic */ j4b(Object obj) {
        this.f5745a = obj;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        return Boolean.valueOf(((IOSpliterator) this.f5745a).tryAdvance((IOConsumer) obj));
    }

    @Override // com.oplus.aiunit.vision.fel.a
    public final void b() {
        IntegratePermissionManager integratePermissionManager = (IntegratePermissionManager) this.f5745a;
        Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
        integratePermissionManager.n();
    }

    @Override // com.oplus.aiunit.vision.haa
    public final boolean check() {
        return jle.d4.invoke$lambda$0((jle) this.f5745a);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return eq.a((String) this.f5745a, " use ContentProviderClient from cache");
    }

    @Override // com.oplus.tbl.exoplayer2.video.VideoFrameReleaseHelper.DisplayHelper.Listener
    public final void onDefaultDisplayChanged(Display display) {
        VideoFrameReleaseHelper.a((VideoFrameReleaseHelper) this.f5745a, display);
    }
}
