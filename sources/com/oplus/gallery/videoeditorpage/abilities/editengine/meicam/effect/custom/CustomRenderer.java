package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom;

import com.meicam.sdk.NvsCustomVideoFx;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.v05;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.SLRectF;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class CustomRenderer implements NvsCustomVideoFx.Renderer {
    private static final int MILLISECOND_TO_SECOND = 1000;
    private static final String TAG = "CustomRenderer";
    private v05 mEffectRenderer;
    private HashMap<String, Float> mFloatParams;
    private String mPath;
    private SLRectF mSLRectF;
    private ipa mTargetClip;
    private int mEffectType = -1;
    private boolean mFill2Edge = false;
    private boolean mIsInverseRegion = false;

    public CustomRenderer(String str) {
        this.mPath = str;
    }

    @Override // com.meicam.sdk.NvsCustomVideoFx.Renderer
    public void onInit() {
        boolean z;
        v05 v05 = this.mEffectRenderer;
        if (v05 != null) {
            if (v05.f7691a > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return;
            }
        }
        v05 v052 = new v05();
        this.mEffectRenderer = v052;
        v052.v = this.mEffectType;
        v052.f();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0050, code lost:
        if (r0 == false) goto L_0x0052;
     */
    @Override // com.meicam.sdk.NvsCustomVideoFx.Renderer
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onRender(com.meicam.sdk.NvsCustomVideoFx.RenderContext r5) {
        /*
            r4 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onRender hasBuddyVideoFrame= "
            r0.<init>(r1)
            boolean r1 = r5.hasBuddyVideoFrame
            r0.append(r1)
            java.lang.String r1 = "; effectTime="
            r0.append(r1)
            long r1 = r5.effectTime
            r0.append(r1)
            java.lang.String r1 = "; effectStartTime="
            r0.append(r1)
            long r1 = r5.effectStartTime
            r0.append(r1)
            java.lang.String r1 = "; effectEndTime="
            r0.append(r1)
            long r1 = r5.effectEndTime
            r0.append(r1)
            java.lang.String r1 = "; inputTexId="
            r0.append(r1)
            com.meicam.sdk.NvsCustomVideoFx$VideoFrame r1 = r5.inputVideoFrame
            int r1 = r1.texId
            r0.append(r1)
            java.lang.String r1 = "; isUpsideDownTexture="
            r0.append(r1)
            com.meicam.sdk.NvsCustomVideoFx$VideoFrame r1 = r5.inputVideoFrame
            boolean r1 = r1.isUpsideDownTexture
            java.lang.String r2 = "CustomRenderer"
            r3 = 0
            com.oplus.aiunit.vision.k3c.a(r0, r1, r2, r3)
            com.oplus.aiunit.vision.v05 r0 = r4.mEffectRenderer
            if (r0 == 0) goto L_0x0052
            int r0 = r0.f7691a
            if (r0 <= 0) goto L_0x004f
            r0 = 1
            goto L_0x0050
        L_0x004f:
            r0 = 0
        L_0x0050:
            if (r0 != 0) goto L_0x0060
        L_0x0052:
            com.oplus.aiunit.vision.v05 r0 = new com.oplus.aiunit.vision.v05
            r0.<init>()
            r4.mEffectRenderer = r0
            int r1 = r4.mEffectType
            r0.v = r1
            r0.f()
        L_0x0060:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onRender, getMattingMaskCache texturesize :"
            r0.<init>(r1)
            com.meicam.sdk.NvsCustomVideoFx$VideoFrame r1 = r5.inputVideoFrame
            int r1 = r1.width
            r0.append(r1)
            java.lang.String r1 = "*"
            r0.append(r1)
            com.meicam.sdk.NvsCustomVideoFx$VideoFrame r1 = r5.inputVideoFrame
            int r1 = r1.height
            com.oplus.aiunit.vision.d3c.a(r0, r1, r2, r3)
            com.oplus.aiunit.vision.v05 r0 = r4.mEffectRenderer
            int r1 = r4.mEffectType
            r0.v = r1
            java.util.HashMap<java.lang.String, java.lang.Float> r1 = r4.mFloatParams
            boolean r2 = r4.mIsInverseRegion
            r0.x = r1
            r0.z = r2
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.SLRectF r1 = r4.mSLRectF
            boolean r2 = r4.mFill2Edge
            r0.w = r1
            r0.y = r2
            com.oplus.aiunit.vision.ipa r1 = r4.mTargetClip
            com.meicam.sdk.NvsCustomVideoFx$VideoFrame r2 = r5.inputVideoFrame
            boolean r2 = r2.isUpsideDownTexture
            android.util.Size r3 = r1.G()
            r0.k = r2
            r3.getWidth()
            r3.getHeight()
            r1.b0()
            r1.P()
            com.oplus.aiunit.vision.v05 r0 = r4.mEffectRenderer
            com.meicam.sdk.NvsCustomVideoFx$VideoFrame r1 = r5.inputVideoFrame
            int r2 = r1.width
            int r1 = r1.height
            r0.d(r2, r1)
            com.oplus.aiunit.vision.v05 r4 = r4.mEffectRenderer
            com.meicam.sdk.NvsCustomVideoFx$VideoFrame r0 = r5.inputVideoFrame
            int r0 = r0.texId
            r4.i = r0
            com.meicam.sdk.NvsCustomVideoFx$VideoFrame r5 = r5.outputVideoFrame
            int r5 = r5.texId
            r4.j = r5
            r4.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomRenderer.onRender(com.meicam.sdk.NvsCustomVideoFx$RenderContext):void");
    }

    public void setCutRectF(SLRectF sLRectF, boolean z) {
        this.mSLRectF = sLRectF;
        this.mFill2Edge = z;
    }

    public void setFloatParams(HashMap<String, Float> hashMap, boolean z) {
        this.mFloatParams = hashMap;
        this.mIsInverseRegion = z;
    }

    public CustomRenderer setTargetClip(ipa ipa, int i) {
        this.mTargetClip = ipa;
        this.mEffectType = i;
        return this;
    }

    @Override // com.meicam.sdk.NvsCustomVideoFx.Renderer
    public void onCleanup() {
    }

    @Override // com.meicam.sdk.NvsCustomVideoFx.Renderer
    public void onPreloadResources() {
    }
}
