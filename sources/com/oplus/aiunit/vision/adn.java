package com.oplus.aiunit.vision;

import android.graphics.SurfaceTexture;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class adn implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ cdn f1882a;

    public /* synthetic */ adn(cdn cdn) {
        this.f1882a = cdn;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        cdn cdn = this.f1882a;
        Intrinsics.checkNotNullParameter(cdn, "this$0");
        if (cdn.w != null) {
            k8i<Boolean> k8i = cdn.h;
            if (k8i != null) {
                k8i.a(Boolean.TRUE);
            }
            if (cdn.o) {
                cdn.o = false;
                if (cdn.p) {
                    xpa xpa = cdn.c;
                    if (xpa != null) {
                        han.e(xpa, "PreviewVM/ShowOliveVideo", Boolean.TRUE);
                        return;
                    }
                    return;
                }
                kg8.b("VideoEditVM", 3, "videoPreviewTextureListener needShowVideoTexture is false");
            }
        }
    }
}
