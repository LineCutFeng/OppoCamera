package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom;

import android.util.Size;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.meicam.sdk.NvsCustomVideoFx;
import com.meicam.sdk.NvsTimelineVideoFx;
import com.oplus.aiunit.vision.brc;
import com.oplus.aiunit.vision.cy6;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.mz4;
import com.oplus.aiunit.vision.s6o;
import com.oplus.aiunit.vision.spa;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.zdb;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoFx;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data.FxConfigInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class CustomEffect extends BaseVideoFx implements IMeicamCustomerEffect {
    public static final String JSON_TYPE_NAME = "CustomEffect";
    private static final int MILLISECOND_TO_SECOND = 1000;
    private static final String TAG = "CustomEffect";
    @SerializedName("class_type")
    protected String mClassType = "CustomEffect";
    protected FxConfigInfo mConfigInfo;
    protected transient List<NvsTimelineVideoFx> mNvsVideoFxList;
    protected transient List<NvsCustomVideoFx.Renderer> mRendererList;
    private transient spa mTargetTrack;

    /* loaded from: classes11.dex */
    public static class ClipAreaCache {
        private int mContentAreaHeight;
        private int mContentAreaWidth;
        private ipa mCurrentClip;

        private ClipAreaCache() {
            this.mCurrentClip = null;
        }
    }

    public CustomEffect(String str, int i) {
        super(str, i);
    }

    /* access modifiers changed from: private */
    public ClipAreaCache getClipContentArea(ipa ipa, int i, int i2) {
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
            mz4.c(sb, z, "CustomEffect");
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
            mz4.c(sb2, z2, "CustomEffect");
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

    public void addNvsVideoFx(NvsTimelineVideoFx nvsTimelineVideoFx) {
        if (this.mNvsVideoFxList == null) {
            this.mNvsVideoFxList = new ArrayList();
        }
        this.mNvsVideoFxList.add(nvsTimelineVideoFx);
    }

    public List<NvsTimelineVideoFx> getNvsVideoFxList() {
        return this.mNvsVideoFxList;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.IMeicamCustomerEffect
    public List<NvsCustomVideoFx.Renderer> getRendererList() {
        if (this.mRendererList == null) {
            this.mRendererList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            sb.append(this.mName);
            FxConfigInfo fxConfigInfo = (FxConfigInfo) zdb.a(s6o.k(new File(vdo.a(sb, File.separator, "config"))), new TypeToken<FxConfigInfo>() { // from class: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomEffect.1
            });
            this.mConfigInfo = fxConfigInfo;
            if (fxConfigInfo != null) {
                for (int i = 0; i < this.mConfigInfo.getPassCount(); i++) {
                    this.mRendererList.add(new Renderer(this.mName + File.separator + BaseVideoFx.SHADER_PASS_DIR + i));
                }
            }
        }
        return this.mRendererList;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setInTime(long j) {
        List<NvsTimelineVideoFx> list = this.mNvsVideoFxList;
        if (list != null) {
            for (NvsTimelineVideoFx nvsTimelineVideoFx : list) {
                nvsTimelineVideoFx.changeInPoint(j);
            }
        }
        super.setInTime(j);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect, com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.IBaseClip
    public void setOutTime(long j) {
        List<NvsTimelineVideoFx> list = this.mNvsVideoFxList;
        if (list != null) {
            for (NvsTimelineVideoFx nvsTimelineVideoFx : list) {
                nvsTimelineVideoFx.changeOutPoint(j);
            }
        }
        super.setOutTime(j);
    }

    public void setTargetVideoTrack(spa spa) {
        this.mTargetTrack = spa;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0040 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomEffect clone() {
        /*
            r5 = this;
            com.oplus.aiunit.vision.dh6 r0 = com.oplus.aiunit.vision.dh6.b()
            com.google.gson.Gson r0 = r0.f
            r1 = 0
            java.lang.String r2 = r0.toJson(r5)     // Catch: Exception -> 0x0019
            java.lang.Class r3 = r5.getClass()     // Catch: Exception -> 0x0017
            java.lang.Object r0 = r0.fromJson(r2, r3)     // Catch: Exception -> 0x0017
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomEffect r0 = (com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomEffect) r0     // Catch: Exception -> 0x0017
            r1 = r0
            goto L_0x0033
        L_0x0017:
            r0 = move-exception
            goto L_0x001b
        L_0x0019:
            r0 = move-exception
            r2 = r1
        L_0x001b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "clone, json = "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = ", failed:"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "CustomEffect"
            com.oplus.aiunit.vision.kg8.o(r3, r2, r0)
        L_0x0033:
            if (r1 != 0) goto L_0x0040
            com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomEffect r0 = new com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomEffect
            java.lang.String r5 = r5.getName()
            r1 = 2
            r0.<init>(r5, r1)
            return r0
        L_0x0040:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomEffect.clone():com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomEffect");
    }

    /* loaded from: classes11.dex */
    public class Renderer implements NvsCustomVideoFx.Renderer {
        private cy6 mEffectRenderer;
        private String mPath;

        public Renderer(String str) {
            this.mPath = str;
        }

        private void setContentArea(long j, int i, int i2) {
            brc q3;
            ClipAreaCache clipContentArea;
            if (CustomEffect.this.mTargetTrack != null && ((BaseVideoTimelineEffect) CustomEffect.this).mTrackIndex == 0 && (q3 = CustomEffect.this.mTargetTrack.q3(j)) != null && (clipContentArea = CustomEffect.this.getClipContentArea(q3, i, i2)) != null) {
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
                if (r0 != 0) goto L_0x0032
            L_0x000d:
                com.oplus.aiunit.vision.cy6 r0 = new com.oplus.aiunit.vision.cy6
                java.lang.String r1 = r6.mPath
                r0.<init>(r1)
                r6.mEffectRenderer = r0
                r0.f()
                com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomEffect r0 = com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomEffect.this
                com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data.FxConfigInfo r0 = r0.mConfigInfo
                if (r0 == 0) goto L_0x0032
                boolean r0 = r0.isRepeat()
                if (r0 == 0) goto L_0x0032
                com.oplus.aiunit.vision.cy6 r0 = r6.mEffectRenderer
                com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomEffect r1 = com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomEffect.this
                com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data.FxConfigInfo r1 = r1.mConfigInfo
                long r1 = r1.getDuration()
                float r1 = (float) r1
                r0.t = r1
            L_0x0032:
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
                com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomEffect r0 = com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomEffect.this
                com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data.FxConfigInfo r0 = r0.mConfigInfo
                if (r0 == 0) goto L_0x006f
                boolean r0 = r0.isRepeat()
                if (r0 == 0) goto L_0x006f
                com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomEffect r0 = com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomEffect.this
                com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.data.FxConfigInfo r0 = r0.mConfigInfo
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
                goto L_0x007b
            L_0x006f:
                long r0 = r7.effectTime
                long r2 = r7.effectStartTime
                long r0 = r0 - r2
                float r0 = (float) r0
                long r4 = r7.effectEndTime
                long r4 = r4 - r2
                float r1 = (float) r4
                float r2 = r0 / r1
            L_0x007b:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "onRender, progress : "
                r0.<init>(r1)
                r0.append(r2)
                java.lang.String r0 = r0.toString()
                r1 = 0
                java.lang.String r3 = "CustomEffect"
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
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomEffect.Renderer.onRender(com.meicam.sdk.NvsCustomVideoFx$RenderContext):void");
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
}
