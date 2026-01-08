package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.em8;
import com.oplus.tbl.exoplayer2.video.VideoRendererEventListener;
import com.oplus.tblplayer.IMediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class yl8 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f12598a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yl8(int i, long j, VideoRendererEventListener.EventDispatcher eventDispatcher) {
        this.d = eventDispatcher;
        this.b = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f12598a;
        int i2 = this.b;
        long j = this.c;
        Object obj = this.d;
        switch (i) {
            case 0:
                em8 em8 = (em8) obj;
                Intrinsics.checkNotNullParameter(em8, "this$0");
                IMediaPlayer iMediaPlayer = em8.g;
                if (iMediaPlayer != null) {
                    iMediaPlayer.seekTo(j);
                }
                kg8.c("GalleryPickerSurfaceController", 3, new em8.e(i2, j));
                return;
            default:
                ((VideoRendererEventListener.EventDispatcher) obj).lambda$droppedFrames$3(i2, j);
                return;
        }
    }

    public /* synthetic */ yl8(em8 em8, long j, int i) {
        this.d = em8;
        this.c = j;
        this.b = i;
    }
}
