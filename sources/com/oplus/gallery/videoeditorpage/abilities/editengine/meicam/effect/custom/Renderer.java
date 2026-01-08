package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom;

import android.util.Size;
import com.meicam.sdk.NvsCustomVideoFx;
import com.oplus.aiunit.vision.cy6;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.mz4;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data.FxConfigInfo;

/* loaded from: classes11.dex */
public class Renderer implements NvsCustomVideoFx.Renderer {
    private static final int MILLISECOND_TO_SECOND = 1000;
    private static final String TAG = "Renderer";
    private FxConfigInfo mConfigInfo;
    private cy6 mEffectRenderer;
    private String mPath;
    private ipa mTargetClip;

    /* loaded from: classes11.dex */
    public static class ClipAreaCache {
        int mContentAreaHeight;
        int mContentAreaWidth;
        ipa mCurrentClip = null;
    }

    public Renderer(String str) {
        this.mPath = str;
    }

    private ClipAreaCache getClipContentArea(ipa ipa, int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        ClipAreaCache clipAreaCache = new ClipAreaCache();
        clipAreaCache.mCurrentClip = ipa;
        if (ipa == null || i2 == 0) {
            StringBuilder sb = new StringBuilder("getClipContentArea failed,(videoClip == null):");
            if (ipa == null) {
                z = true;
            } else {
                z = false;
            }
            mz4.c(sb, z, TAG);
            return clipAreaCache;
        }
        Size G = ipa.G();
        if (G == null || G.getHeight() == 0 || G.getWidth() == 0) {
            StringBuilder sb2 = new StringBuilder("getClipContentArea getSize is null:");
            if (G == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            mz4.c(sb2, z2, TAG);
            return clipAreaCache;
        }
        double d = (double) i;
        double d2 = (double) i2;
        double width = ((double) G.getWidth()) / ((double) G.getHeight());
        if ((d / d2) - width < 0.0d) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            clipAreaCache.mContentAreaWidth = i;
            clipAreaCache.mContentAreaHeight = (int) (d / width);
        } else {
            clipAreaCache.mContentAreaHeight = i2;
            clipAreaCache.mContentAreaWidth = (int) (d2 * width);
        }
        return clipAreaCache;
    }

    private void setContentArea(long j, int i, int i2) {
        ClipAreaCache clipContentArea;
        ipa ipa = this.mTargetClip;
        if (ipa != null && (clipContentArea = getClipContentArea(ipa, i, i2)) != null) {
            cy6 cy6 = this.mEffectRenderer;
            int i3 = clipContentArea.mContentAreaWidth;
            int i4 = clipContentArea.mContentAreaHeight;
            cy6.z = i3;
            cy6.A = i4;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x000b, code lost:
        if (r0 == false) goto L_0x000d;
     */
    @Override // com.meicam.sdk.NvsCustomVideoFx.Renderer
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onRender(com.meicam.sdk.NvsCustomVideoFx.RenderContext r7) {
        /*
            r6 = this;
            com.oplus.aiunit.vision.cy6 r0 = r6.mEffectRenderer
            if (r0 == 0) goto L_0x000d
            int r0 = r0.f7691a
            if (r0 <= 0) goto L_0x000a
            r0 = 1
            goto L_0x000b
        L_0x000a:
            r0 = 0
        L_0x000b:
            if (r0 != 0) goto L_0x002e
        L_0x000d:
            com.oplus.aiunit.vision.cy6 r0 = new com.oplus.aiunit.vision.cy6
            java.lang.String r1 = r6.mPath
            r0.<init>(r1)
            r6.mEffectRenderer = r0
            r0.f()
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data.FxConfigInfo r0 = r6.mConfigInfo
            if (r0 == 0) goto L_0x002e
            boolean r0 = r0.isRepeat()
            if (r0 == 0) goto L_0x002e
            com.oplus.aiunit.vision.cy6 r0 = r6.mEffectRenderer
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data.FxConfigInfo r1 = r6.mConfigInfo
            long r1 = r1.getDuration()
            float r1 = (float) r1
            r0.t = r1
        L_0x002e:
            com.oplus.aiunit.vision.cy6 r0 = r6.mEffectRenderer
            com.meicam.sdk.NvsCustomVideoFx$VideoFrame r1 = r7.inputVideoFrame
            int r2 = r1.width
            int r1 = r1.height
            r0.d(r2, r1)
            com.oplus.aiunit.vision.cy6 r0 = r6.mEffectRenderer
            com.meicam.sdk.NvsCustomVideoFx$VideoFrame r1 = r7.inputVideoFrame
            int r1 = r1.texId
            r0.i = r1
            com.meicam.sdk.NvsCustomVideoFx$VideoFrame r1 = r7.outputVideoFrame
            int r1 = r1.texId
            r0.j = r1
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data.FxConfigInfo r0 = r6.mConfigInfo
            if (r0 == 0) goto L_0x0067
            boolean r0 = r0.isRepeat()
            if (r0 == 0) goto L_0x0067
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data.FxConfigInfo r0 = r6.mConfigInfo
            long r0 = r0.getDuration()
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r2
            long r2 = r7.effectTime
            long r4 = r7.effectStartTime
            long r2 = r2 - r4
            long r2 = java.lang.Math.floorMod(r2, r0)
            float r2 = (float) r2
            float r0 = (float) r0
            float r2 = r2 / r0
            goto L_0x0073
        L_0x0067:
            long r0 = r7.effectTime
            long r2 = r7.effectStartTime
            long r0 = r0 - r2
            float r0 = (float) r0
            long r4 = r7.effectEndTime
            long r4 = r4 - r2
            float r1 = (float) r4
            float r2 = r0 / r1
        L_0x0073:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onRender, progress : "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r1 = 0
            java.lang.String r3 = "Renderer"
            com.oplus.aiunit.vision.kg8.e(r3, r0, r1)
            com.oplus.aiunit.vision.cy6 r0 = r6.mEffectRenderer
            r0.s = r2
            long r0 = r7.effectTime
            com.meicam.sdk.NvsCustomVideoFx$VideoFrame r7 = r7.inputVideoFrame
            int r2 = r7.width
            int r7 = r7.height
            r6.setContentArea(r0, r2, r7)
            com.oplus.aiunit.vision.cy6 r6 = r6.mEffectRenderer
            r6.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.Renderer.onRender(com.meicam.sdk.NvsCustomVideoFx$RenderContext):void");
    }

    public Renderer setConfigInfo(FxConfigInfo fxConfigInfo) {
        this.mConfigInfo = fxConfigInfo;
        return this;
    }

    public Renderer setTargetClip(ipa ipa) {
        this.mTargetClip = ipa;
        return this;
    }

    @Override // com.meicam.sdk.NvsCustomVideoFx.Renderer
    public void onCleanup() {
    }

    @Override // com.meicam.sdk.NvsCustomVideoFx.Renderer
    public void onInit() {
    }

    @Override // com.meicam.sdk.NvsCustomVideoFx.Renderer
    public void onPreloadResources() {
    }
}
