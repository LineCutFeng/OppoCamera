package com.oplus.aiunit.vision;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.Surface;
import android.view.TextureView;
import com.oplus.gallery.photo_page.ui.section.intelliRecommend.OliveSlowMotionRecommendDialog;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OliveSlowMotionRecommendDialog.kt */
/* loaded from: classes9.dex */
public final class f3e implements TextureView.SurfaceTextureListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OliveSlowMotionRecommendDialog f3948a;

    public f3e(OliveSlowMotionRecommendDialog oliveSlowMotionRecommendDialog) {
        this.f3948a = oliveSlowMotionRecommendDialog;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        AssetFileDescriptor assetFileDescriptor;
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        OliveSlowMotionRecommendDialog oliveSlowMotionRecommendDialog = this.f3948a;
        MediaPlayer mediaPlayer = oliveSlowMotionRecommendDialog.i;
        mediaPlayer.reset();
        mediaPlayer.setAudioStreamType(3);
        Resources resources = oliveSlowMotionRecommendDialog.f14392a.getResources();
        if (resources != null) {
            assetFileDescriptor = resources.openRawResourceFd(oliveSlowMotionRecommendDialog.b);
        } else {
            assetFileDescriptor = null;
        }
        if (assetFileDescriptor != null) {
            mediaPlayer.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        }
        mediaPlayer.setSurface(new Surface(surfaceTexture));
        mediaPlayer.prepareAsync();
        mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.oplus.aiunit.vision.c3e
            @Override // android.media.MediaPlayer.OnPreparedListener
            public final void onPrepared(MediaPlayer mediaPlayer2) {
                String str = OliveSlowMotionRecommendDialog.j;
                OliveSlowMotionRecommendDialog oliveSlowMotionRecommendDialog2 = OliveSlowMotionRecommendDialog.this;
                Intrinsics.checkNotNullParameter(oliveSlowMotionRecommendDialog2, "this$0");
                oliveSlowMotionRecommendDialog2.i.start();
            }
        });
        mediaPlayer.setOnErrorListener(new d3e());
        mediaPlayer.setLooping(true);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surface");
    }
}
