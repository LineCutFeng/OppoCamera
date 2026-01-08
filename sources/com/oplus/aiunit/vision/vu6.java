package com.oplus.aiunit.vision;

import com.meicam.sdk.NvsLiveWindow;
import com.oplus.gallery.videoeditorpage.video.business.transform.EditorTransformVM;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes11.dex */
public final /* synthetic */ class vu6 implements NvsLiveWindow.VideoFrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f11422a;
    public final /* synthetic */ EditorTransformVM b;
    public final /* synthetic */ Function0 c;

    public /* synthetic */ vu6(long j, EditorTransformVM editorTransformVM, EditorTransformVM.i.b bVar) {
        this.f11422a = j;
        this.b = editorTransformVM;
        this.c = bVar;
    }

    @Override // com.meicam.sdk.NvsLiveWindow.VideoFrameCallback
    public final void onVideoFrameRendered(NvsLiveWindow.VideoFrameInfo videoFrameInfo) {
        EditorTransformVM editorTransformVM = this.b;
        Intrinsics.checkNotNullParameter(editorTransformVM, "this$0");
        Function0 function0 = this.c;
        Intrinsics.checkNotNullParameter(function0, "$onFinish");
        kg8.c("EditorTransformVM", 3, new wv6(System.currentTimeMillis() - this.f11422a));
        ((rsh) editorTransformVM.c).i.set(true);
        editorTransformVM.f15834a.j0(null);
        function0.invoke();
    }
}
