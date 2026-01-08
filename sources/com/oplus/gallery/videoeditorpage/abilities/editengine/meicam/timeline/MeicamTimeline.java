package com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Size;
import androidx.annotation.NonNull;
import com.google.gson.Gson;
import com.meicam.sdk.NvsAudioClip;
import com.meicam.sdk.NvsAudioTrack;
import com.meicam.sdk.NvsCustomVideoFx;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsTimelineCaption;
import com.meicam.sdk.NvsTimelineCompoundCaption;
import com.meicam.sdk.NvsTimelineVideoFx;
import com.meicam.sdk.NvsTrackVideoFx;
import com.meicam.sdk.NvsVideoClip;
import com.meicam.sdk.NvsVideoResolution;
import com.meicam.sdk.NvsVideoTrack;
import com.meishe.libait.AiAdjust;
import com.meishe.libait.AitInfo;
import com.meishe.libait.NvsImageContentInfo;
import com.oplus.aiunit.vision.a42;
import com.oplus.aiunit.vision.al2;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.brc;
import com.oplus.aiunit.vision.d61;
import com.oplus.aiunit.vision.d6a;
import com.oplus.aiunit.vision.dfi;
import com.oplus.aiunit.vision.dh6;
import com.oplus.aiunit.vision.dwi;
import com.oplus.aiunit.vision.gl4;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.hl4;
import com.oplus.aiunit.vision.hx2;
import com.oplus.aiunit.vision.ikn;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.k85;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lec;
import com.oplus.aiunit.vision.m13;
import com.oplus.aiunit.vision.mpc;
import com.oplus.aiunit.vision.o89;
import com.oplus.aiunit.vision.ogc;
import com.oplus.aiunit.vision.okn;
import com.oplus.aiunit.vision.opc;
import com.oplus.aiunit.vision.poa;
import com.oplus.aiunit.vision.ppc;
import com.oplus.aiunit.vision.pqj;
import com.oplus.aiunit.vision.s6o;
import com.oplus.aiunit.vision.spa;
import com.oplus.aiunit.vision.sqc;
import com.oplus.aiunit.vision.t3a;
import com.oplus.aiunit.vision.tgn;
import com.oplus.aiunit.vision.tj4;
import com.oplus.aiunit.vision.tqc;
import com.oplus.aiunit.vision.u3a;
import com.oplus.aiunit.vision.w7n;
import com.oplus.aiunit.vision.xrc;
import com.oplus.aiunit.vision.y3l;
import com.oplus.aiunit.vision.yk4;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoFx;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.base.BaseVideoTimelineEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.BaseCaption;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.caption.MeicamCaption;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.storyboard.MeicamBackgroundStoryboard;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.custom.CustomEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.opmerge.OpMergeEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.sticker.MeicamStickerEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.timeline.MeicamTimelineEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.track.BaseVideoTrackEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.track.MeicamTrackEffect;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.transition.BaseTransition;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.transition.MeicamVideoTransition;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.watermark.BaseWaterMark;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.IImageGrabListener;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.video.business.cover.EditorCoverHelper;
import com.oplus.tbluniformeditor.plugins.filter.data.Const;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class MeicamTimeline implements ITimeline {
    private static final float CAPTION_FONT_SIZE_BASE = 64.0f;
    private static final int DEFAULT_RATIONAL_NUM = 1;
    private static final int LEFT_BOTTOM_INDEX = 3;
    private static final int RECT_LEFT_TOP_X_INDEX = 0;
    private static final int RECT_LEFT_TOP_Y_INDEX = 1;
    private static final int RECT_RIGHT_TOP_X_INDEX = 2;
    private static final float SCREEN_SIZE_BASE = 1080.0f;
    private static final String TAG = "MeicamTimeline";
    private String mCoverFilePath;
    private int mFps;
    private int mHeight;
    private float mMaxSpeederValue;
    private String mMusicPath;
    private float mNodeFps;
    private transient NvsTimeline mNvsTimeline;
    private int mOriginalHeight;
    private int mOriginalWidth;
    private dfi mRatioOption;
    private String mResolution;
    private int mSrcFileFps;
    private long mTimelineDuration;
    private int mWidth;
    private int mMusicId = -1;
    private int mMusicPointType = -1;
    private volatile boolean mNeedTrimMusic = true;
    private String mAiCaptionStyleId = "";
    private boolean mSkipAudio = false;
    private boolean mNeedChangeTimeline = false;
    private boolean mNeedAdaptationResolution = false;
    private boolean mIsNeedPicMove = true;
    private EditorCoverHelper.CoverMode mCoverMode = EditorCoverHelper.CoverMode.DEFAULT_COVER;
    private Long mCoverTimestamp = 0L;
    private List<xrc> mVideoTrackList = new ArrayList();
    private List<opc> mAudioTrackList = new ArrayList();
    private List<BaseCaption> mCaptionList = new ArrayList();
    private List<BaseVideoTimelineEffect> mEffectList = new ArrayList();
    private List<BaseVideoFx> mVideoFxList = new ArrayList();
    private List<BaseVideoFx> mFilterFxList = new ArrayList();
    private List<BaseWaterMark> mWatermarkList = new ArrayList();

    private void addCustomEffectListToNvs(BaseVideoFx baseVideoFx) {
        boolean z = false;
        if (!(baseVideoFx instanceof CustomEffect)) {
            StringBuilder sb = new StringBuilder("addEffectToNvsObject, meicamTimelineEffect is null:");
            if (baseVideoFx == null) {
                z = true;
            }
            sb.append(z);
            kg8.n(TAG, sb.toString());
            return;
        }
        CustomEffect customEffect = (CustomEffect) baseVideoFx;
        customEffect.setTargetVideoTrack(getVideoTrack(0));
        List<NvsCustomVideoFx.Renderer> rendererList = customEffect.getRendererList();
        if (rendererList != null) {
            for (NvsCustomVideoFx.Renderer renderer : rendererList) {
                ((CustomEffect) baseVideoFx).addNvsVideoFx(this.mNvsTimeline.addCustomTimelineVideoFx(baseVideoFx.getInTime(), baseVideoFx.getOutTime() - baseVideoFx.getInTime(), renderer));
            }
        }
    }

    private void addEffectToNvsObject(MeicamTimelineEffect meicamTimelineEffect) {
        NvsTimelineVideoFx nvsTimelineVideoFx;
        float f;
        if (meicamTimelineEffect == null) {
            kg8.n(TAG, "addEffectToNvsObject, meicamTimelineEffect is null");
        } else if (this.mNvsTimeline != null) {
            int type = meicamTimelineEffect.getType();
            if (type == 0) {
                nvsTimelineVideoFx = this.mNvsTimeline.addPackagedTimelineVideoFx(meicamTimelineEffect.getInTime(), meicamTimelineEffect.getOutTime() - meicamTimelineEffect.getInTime(), meicamTimelineEffect.getInstalledName());
            } else if (type != 1) {
                if (type != 2) {
                    kg8.n(TAG, "appendEffect , type not found");
                } else {
                    kg8.d(TAG, "addEffectToNvsObject BaseVideoClipEffect.TYPE_CUSTOMER_FX");
                    List<NvsCustomVideoFx.Renderer> rendererList = ((OpMergeEffect) meicamTimelineEffect).getRendererList();
                    if (rendererList != null && rendererList.size() > 0) {
                        nvsTimelineVideoFx = this.mNvsTimeline.addCustomTimelineVideoFx(meicamTimelineEffect.getInTime(), meicamTimelineEffect.getOutTime() - meicamTimelineEffect.getInTime(), rendererList.get(0));
                    }
                }
                nvsTimelineVideoFx = null;
            } else {
                nvsTimelineVideoFx = this.mNvsTimeline.addBuiltinTimelineVideoFx(meicamTimelineEffect.getInTime(), meicamTimelineEffect.getOutTime() - meicamTimelineEffect.getInTime(), meicamTimelineEffect.getInstalledName());
            }
            meicamTimelineEffect.setNvsVideoFx(nvsTimelineVideoFx);
            if (nvsTimelineVideoFx != null && !nvsTimelineVideoFx.getBuiltinTimelineVideoFxName().equals("Transform 2D")) {
                nvsTimelineVideoFx.setFilterMask(true);
            }
            if (meicamTimelineEffect instanceof MeicamStickerEffect) {
                if (isOriginalAndNot1080P()) {
                    f = getOriginalScale();
                } else {
                    f = getResolutionScale();
                }
                MeicamStickerEffect meicamStickerEffect = (MeicamStickerEffect) meicamTimelineEffect;
                meicamStickerEffect.setSize((int) (((float) meicamStickerEffect.getWidth()) * f), (int) (((float) meicamStickerEffect.getHeight()) * f));
                meicamStickerEffect.setTransition(meicamStickerEffect.getTransX() * f, meicamStickerEffect.getTransY() * f);
                meicamStickerEffect.syncPropertyToNvs(getWidth(), getHeight());
            }
        }
    }

    private void addEffectToTrackNvsObject(int i, BaseVideoTrackEffect baseVideoTrackEffect) {
        NvsTrackVideoFx nvsTrackVideoFx;
        if (baseVideoTrackEffect == null) {
            kg8.n(TAG, "addEffectToTrackNvsObject, meicamVideoTrackEffect is null");
            return;
        }
        NvsTimeline nvsTimeline = this.mNvsTimeline;
        if (nvsTimeline != null) {
            NvsVideoTrack videoTrackByIndex = nvsTimeline.getVideoTrackByIndex(i);
            int type = baseVideoTrackEffect.getType();
            if (type == 0) {
                nvsTrackVideoFx = videoTrackByIndex.addPackagedTrackVideoFx(baseVideoTrackEffect.getInTime(), baseVideoTrackEffect.getOutTime() - baseVideoTrackEffect.getInTime(), baseVideoTrackEffect.getInstalledName());
            } else if (type != 1) {
                if (type != 2) {
                    kg8.n(TAG, "appendEffect , type not found");
                }
                nvsTrackVideoFx = null;
            } else {
                nvsTrackVideoFx = videoTrackByIndex.addBuiltinTrackVideoFx(baseVideoTrackEffect.getInTime(), baseVideoTrackEffect.getOutTime() - baseVideoTrackEffect.getInTime(), baseVideoTrackEffect.getInstalledName());
            }
            if (baseVideoTrackEffect instanceof MeicamTrackEffect) {
                ((MeicamTrackEffect) baseVideoTrackEffect).setNvsVideoFx(nvsTrackVideoFx);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void addFilterEffectToNvsObject(com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.timeline.MeicamTimelineEffect r10) {
        /*
            r9 = this;
            java.lang.String r0 = "MeicamTimeline"
            if (r10 != 0) goto L_0x000a
            java.lang.String r9 = "addFilterEffectToNvsObject, meicamTimelineEffect is null"
            com.oplus.aiunit.vision.kg8.n(r0, r9)
            return
        L_0x000a:
            com.meicam.sdk.NvsTimeline r1 = r9.mNvsTimeline
            if (r1 == 0) goto L_0x0042
            int r1 = r10.getType()
            r2 = 1
            if (r1 == 0) goto L_0x0039
            if (r1 == r2) goto L_0x0020
            r9 = 2
            if (r1 == r9) goto L_0x0039
            java.lang.String r9 = "appendEffect , type not found"
            com.oplus.aiunit.vision.kg8.n(r0, r9)
            goto L_0x0039
        L_0x0020:
            com.meicam.sdk.NvsTimeline r3 = r9.mNvsTimeline
            long r4 = r10.getInTime()
            long r0 = r10.getOutTime()
            long r6 = r10.getInTime()
            long r6 = r0 - r6
            java.lang.String r8 = r10.getInstalledName()
            com.meicam.sdk.NvsTimelineVideoFx r9 = r3.addBuiltinTimelineVideoFx(r4, r6, r8)
            goto L_0x003a
        L_0x0039:
            r9 = 0
        L_0x003a:
            r10.setNvsVideoFx(r9)
            if (r9 == 0) goto L_0x0042
            r9.setFilterMask(r2)
        L_0x0042:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline.addFilterEffectToNvsObject(com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.timeline.MeicamTimelineEffect):void");
    }

    private void clearAudioTrack(NvsTimeline nvsTimeline) {
        mpc mpc;
        NvsAudioClip nvsAudioClip;
        for (opc opc : this.mAudioTrackList) {
            int u2 = opc.u2();
            for (int i = 0; i < u2; i++) {
                t3a t3a = (t3a) opc.O3(i);
                if ((t3a instanceof mpc) && (nvsAudioClip = (mpc = (mpc) t3a).f7272a) != null) {
                    kg8.d(TAG, "[clearAudioTrack] nvsInPoint= " + nvsAudioClip.getInPoint() + " ,inPoint" + mpc.e);
                }
            }
        }
        if (nvsTimeline == null) {
            kg8.n(TAG, "timeline is null!");
            return;
        }
        for (int audioTrackCount = nvsTimeline.audioTrackCount() - 1; audioTrackCount >= 0; audioTrackCount--) {
            nvsTimeline.removeAudioTrack(audioTrackCount);
        }
    }

    private void clearCaption(NvsTimeline nvsTimeline) {
        if (nvsTimeline == null) {
            kg8.n(TAG, "timeline is null!");
            return;
        }
        NvsTimelineCaption firstCaption = nvsTimeline.getFirstCaption();
        while (firstCaption != null) {
            firstCaption = nvsTimeline.removeCaption(firstCaption);
        }
        NvsTimelineCompoundCaption firstCompoundCaption = nvsTimeline.getFirstCompoundCaption();
        while (firstCompoundCaption != null) {
            firstCompoundCaption = nvsTimeline.removeCompoundCaption(firstCompoundCaption);
        }
    }

    private void clearTimeline(NvsTimeline nvsTimeline) {
        if (nvsTimeline == null) {
            kg8.n(TAG, "timeline is null!");
            return;
        }
        clearVideoTrack(nvsTimeline);
        clearAudioTrack(nvsTimeline);
        clearTimelineVideoFx(nvsTimeline);
        clearCaption(nvsTimeline);
    }

    private void clearTimelineVideoFx(NvsTimeline nvsTimeline) {
        if (nvsTimeline == null) {
            kg8.n(TAG, "timeline is null!");
            return;
        }
        NvsTimelineVideoFx firstTimelineVideoFx = nvsTimeline.getFirstTimelineVideoFx();
        while (firstTimelineVideoFx != null) {
            firstTimelineVideoFx = nvsTimeline.removeTimelineVideoFx(firstTimelineVideoFx);
        }
    }

    private void clearVideoTrack(NvsTimeline nvsTimeline) {
        if (nvsTimeline == null) {
            kg8.n(TAG, "timeline is null!");
            return;
        }
        for (int videoTrackCount = nvsTimeline.videoTrackCount() - 1; videoTrackCount >= 0; videoTrackCount--) {
            nvsTimeline.removeVideoTrack(videoTrackCount);
        }
    }

    private List<BaseVideoClipEffect> getCartoonEffect(ipa ipa) {
        List<BaseVideoClipEffect> U0 = ipa.U0();
        if (tj4.b(U0)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (BaseVideoClipEffect baseVideoClipEffect : U0) {
            if (baseVideoClipEffect.getEffectType() == 0) {
                arrayList.add(baseVideoClipEffect);
                ipa.Q(baseVideoClipEffect);
            }
        }
        return arrayList;
    }

    private NvsRational getFpsRational(float f) {
        return new NvsRational((int) f, 1);
    }

    private List<ipa> getMainTrackVideoClipList() {
        if (tj4.b(this.mVideoTrackList)) {
            kg8.j(3, TAG, "[getVideoClipList] mVideoTrackList is null or empty");
            return null;
        }
        xrc xrc = this.mVideoTrackList.get(0);
        if (xrc != null) {
            return xrc.s();
        }
        kg8.j(3, TAG, "[getVideoClipList] mainTrack is null");
        return null;
    }

    private float getOriginalScale() {
        int i;
        int i2;
        int i3;
        if ("1080p".equals(this.mResolution) || !this.mNeedAdaptationResolution || (i = this.mHeight) == 0 || (i2 = this.mWidth) == 0) {
            return 1.0f;
        }
        int b = okn.b(i2, i, true);
        if (b == 4 || b == 2 || b == 6) {
            i3 = this.mWidth;
        } else if (b == 7 || b == 5 || b == 3) {
            i3 = this.mHeight;
        } else {
            i3 = this.mHeight;
        }
        return ((float) i3) / 1920.0f;
    }

    private float getResolutionScale() {
        Size size;
        boolean z;
        int i;
        int i2;
        int i3;
        if (!this.mNeedAdaptationResolution || this.mWidth == 0 || this.mHeight == 0 || "1080p".equals(this.mResolution)) {
            return 1.0f;
        }
        boolean z2 = true;
        if ("480p".equals(this.mResolution)) {
            int b = okn.b(this.mWidth, this.mHeight, true);
            if (b == 4) {
                i3 = this.mWidth;
            } else if (b == 5) {
                i3 = this.mHeight;
            } else {
                if (b == 3) {
                    i2 = this.mWidth;
                } else if (b == 2) {
                    i2 = this.mHeight;
                } else if (b != 1) {
                    return 1.0f;
                } else {
                    i2 = this.mHeight;
                }
                return ((float) i2) / 1080.0f;
            }
            return ((float) i3) / 1920.0f;
        }
        Size size2 = dwi.b;
        dwi dwi = dwi.a.f3450a;
        Size size3 = new Size(this.mWidth, this.mHeight);
        if (dwi.f3449a.getHeight() * dwi.f3449a.getWidth() == 0) {
            kg8.n("ResolutionHelper", "getResolutionLevel failed! no HEVC decoding support");
            size = dwi.f3449a;
        } else {
            if (size3.getHeight() * size3.getWidth() >= dwi.f3449a.getHeight() * dwi.f3449a.getWidth()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                kg8.n("ResolutionHelper", "getResolutionLevel failed! max supported resolution = " + dwi.f3449a);
                size = dwi.f3449a;
            } else {
                size = dwi.b;
                if (size.getHeight() * size.getWidth() < size3.getHeight() * size3.getWidth()) {
                    z2 = false;
                }
                if (z2) {
                    kg8.n("ResolutionHelper", "getResolutionLevel failed! min supported resolution = " + size);
                } else {
                    int width = size3.getWidth();
                    int height = size3.getHeight();
                    Size[] sizeArr = dwi.c;
                    int i4 = 0;
                    int i5 = 0;
                    for (Size size4 : sizeArr) {
                        int width2 = size4.getWidth();
                        int height2 = size4.getHeight();
                        int i6 = width2 * height2;
                        if (i6 <= width * height && ((i = i4 * i5) == 0 || i6 > i)) {
                            i5 = height2;
                            i4 = width2;
                        }
                    }
                    size = new Size(i4, i5);
                }
            }
        }
        int width3 = size.getWidth() * size.getHeight();
        if (width3 < 3686400 && width3 > 921600) {
            return 1.0f;
        }
        int i7 = this.mHeight;
        float f = ((float) i7) / 1080.0f;
        int i8 = this.mWidth;
        if (i7 > i8) {
            return ((float) i8) / 1080.0f;
        }
        return f;
    }

    private boolean hasChangeBitDepth(NvsStreamingContext nvsStreamingContext, o89 o89, IImageGrabListener iImageGrabListener) {
        boolean z;
        boolean z2;
        int i;
        nvsStreamingContext.setImageGrabberCallback(new NvsStreamingContext.ImageGrabberCallback() { // from class: com.oplus.aiunit.vision.uqc
            @Override // com.meicam.sdk.NvsStreamingContext.ImageGrabberCallback
            public final void onImageGrabbedArrived(Bitmap bitmap, long j) {
                MeicamTimeline.lambda$hasChangeBitDepth$0(IImageGrabListener.this, bitmap, j);
            }
        });
        int i2 = o89.c;
        if (!bq4.e("feature_is_support_ultra_hdr", false, 6) || !ikn.d(i2)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return false;
        }
        ColorSpace colorSpace = o89.e;
        if (colorSpace != null && (colorSpace == yk4.a() || colorSpace == yk4.e() || colorSpace == yk4.b() || colorSpace == ((ColorSpace.Rgb) yk4.s.getValue()) || colorSpace == yk4.h() || colorSpace == yk4.f() || colorSpace == yk4.i() || colorSpace == yk4.g())) {
            z2 = true;
        } else {
            z2 = false;
        }
        NvsVideoResolution videoRes = this.mNvsTimeline.getVideoRes();
        if (videoRes != null) {
            i = videoRes.bitDepth;
        } else {
            i = 0;
        }
        if (tgn.e.a().j() && z2 && i != 1) {
            this.mNvsTimeline.changeVideoBitDepth(1);
            nvsStreamingContext.clearCachedResources(false);
        } else if (z2 || i == 0) {
            return false;
        } else {
            this.mNvsTimeline.changeVideoBitDepth(0);
            nvsStreamingContext.clearCachedResources(false);
        }
        return true;
    }

    private boolean haveNvsAttach() {
        if (this.mNvsTimeline != null) {
            return true;
        }
        return false;
    }

    private boolean isOriginalAndNot1080P() {
        int i;
        int i2;
        if ("1080p".equals(this.mResolution) || (i = this.mWidth) == 0 || (i2 = this.mHeight) == 0) {
            return false;
        }
        int c = okn.c(i, i2);
        if (c == 6 || c == 7) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void lambda$hasChangeBitDepth$0(IImageGrabListener iImageGrabListener, Bitmap bitmap, long j) {
        Integer num;
        Integer num2;
        Bitmap.Config config;
        StringBuilder sb = new StringBuilder("[grabImageFromTimelineAsync] onImageGrabbedArrived, w = ");
        ColorSpace colorSpace = null;
        if (bitmap != null) {
            num = Integer.valueOf(bitmap.getWidth());
        } else {
            num = null;
        }
        sb.append(num);
        sb.append(", h = ");
        if (bitmap != null) {
            num2 = Integer.valueOf(bitmap.getHeight());
        } else {
            num2 = null;
        }
        sb.append(num2);
        sb.append(", bmpConfig = ");
        if (bitmap != null) {
            config = bitmap.getConfig();
        } else {
            config = null;
        }
        sb.append(config);
        sb.append(", colorSpace = ");
        if (bitmap != null) {
            colorSpace = bitmap.getColorSpace();
        }
        sb.append(colorSpace);
        kg8.b(TAG, 3, sb.toString());
        iImageGrabListener.onImageGrabbedArrived(bitmap, j);
    }

    /* access modifiers changed from: private */
    public static boolean lambda$hasSpeedEffect$1(y3l y3l) {
        if (y3l.f12393a != 1.0d || y3l.a()) {
            return true;
        }
        return false;
    }

    private void rebuildAudioTrack(@NonNull NvsTimeline nvsTimeline) {
        for (opc opc : this.mAudioTrackList) {
            NvsAudioTrack appendAudioTrack = nvsTimeline.appendAudioTrack();
            if (appendAudioTrack == null) {
                kg8.o(TAG, "nvsAudioTrack is null!", null);
            } else {
                opc.b = appendAudioTrack;
                opc.k(opc.d);
                for (t3a t3a : opc.s()) {
                    NvsAudioClip addClip = appendAudioTrack.addClip(t3a.getFilePath(), t3a.getInPoint(), t3a.s(), t3a.E());
                    if (addClip == null) {
                        kg8.o(TAG, "nvsAudioClip is null!", null);
                    } else {
                        t3a.Y(addClip);
                        addClip.changeSpeed(t3a.getSpeed(), t3a.Y0());
                        addClip.setFadeInDuration(t3a.R0());
                        addClip.setFadeOutDuration(t3a.g0());
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:186:0x01a5 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:188:0x01a5 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void rebuildClip(float r26, int r27, com.oplus.aiunit.vision.xrc r28, @androidx.annotation.NonNull com.oplus.aiunit.vision.ipa r29, com.meicam.sdk.NvsVideoClip r30) {
        /*
        // Method dump skipped, instructions count: 1051
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline.rebuildClip(float, int, com.oplus.aiunit.vision.xrc, com.oplus.aiunit.vision.ipa, com.meicam.sdk.NvsVideoClip):void");
    }

    private void rebuildFilter() {
        kg8.d(TAG, "rebuildFilter");
        for (BaseVideoFx baseVideoFx : this.mFilterFxList) {
            if (baseVideoFx instanceof MeicamTimelineEffect) {
                MeicamTimelineEffect meicamTimelineEffect = (MeicamTimelineEffect) baseVideoFx;
                addFilterEffectToNvsObject(meicamTimelineEffect);
                meicamTimelineEffect.setStringValue(Const.NVE_KEY_LUT_PATH, baseVideoFx.getStringValue(Const.NVE_KEY_LUT_PATH));
                meicamTimelineEffect.setStrength(baseVideoFx.getStrength());
            }
        }
    }

    private void rebuildFps(NvsTimeline nvsTimeline) {
        NvsRational videoFps = nvsTimeline.getVideoFps();
        float f = (float) this.mFps;
        if (f < 1.0f) {
            f = 30.0f;
        }
        NvsRational fpsRational = getFpsRational(f);
        if (videoFps == null) {
            nvsTimeline.changeVideoFps(fpsRational);
        } else if (videoFps.den != fpsRational.den || videoFps.num != fpsRational.num) {
            nvsTimeline.changeVideoFps(fpsRational);
        }
    }

    private void rebuildSize(NvsTimeline nvsTimeline) {
        kg8.d(TAG, "rebuildSize:width = " + this.mWidth + ",mHeight" + this.mHeight);
        NvsVideoResolution videoRes = nvsTimeline.getVideoRes();
        if (videoRes == null) {
            nvsTimeline.changeVideoSize(this.mWidth, this.mHeight);
            return;
        }
        int i = videoRes.imageWidth;
        int i2 = this.mWidth;
        if (i != i2 || videoRes.imageHeight != this.mHeight) {
            nvsTimeline.changeVideoSize(i2, this.mHeight);
        }
    }

    private boolean rebuildTimelineVideoFx(NvsTimeline nvsTimeline) {
        if (nvsTimeline == null) {
            kg8.n(TAG, "timeline is null!");
            return false;
        } else if (this.mNvsTimeline == null) {
            kg8.n(TAG, "rebuildVideoFx, timeline is null!");
            return false;
        } else {
            Iterator<BaseVideoTimelineEffect> it = this.mEffectList.iterator();
            while (it.hasNext()) {
                addEffectToNvsObject((MeicamTimelineEffect) it.next());
            }
            for (BaseVideoFx baseVideoFx : this.mVideoFxList) {
                if (baseVideoFx instanceof MeicamTimelineEffect) {
                    addEffectToNvsObject((MeicamTimelineEffect) baseVideoFx);
                } else if (baseVideoFx instanceof CustomEffect) {
                    addCustomEffectListToNvs(baseVideoFx);
                }
                if (baseVideoFx instanceof BaseVideoTrackEffect) {
                    BaseVideoTrackEffect baseVideoTrackEffect = (BaseVideoTrackEffect) baseVideoFx;
                    addEffectToTrackNvsObject(baseVideoTrackEffect.getVideoTrackIndex(), baseVideoTrackEffect);
                }
            }
            rebuildFilter();
            return true;
        }
    }

    private boolean rebuildVideoTrack(Context context, NvsTimeline nvsTimeline) {
        float f;
        String str;
        NvsVideoTrack nvsVideoTrack;
        ipa ipa;
        NvsVideoClip nvsVideoClip;
        Uri a2;
        int i;
        if (nvsTimeline == null) {
            kg8.o(TAG, "timeline is null!", null);
            return false;
        }
        int i2 = this.mHeight;
        if (i2 == 0 || (i = this.mWidth) == 0) {
            f = 0.0f;
        } else {
            f = ((float) i) / ((float) i2);
            if (this.mVideoTrackList.size() > 0) {
                this.mVideoTrackList.get(0).f = f;
            }
        }
        for (int i3 = 0; i3 < this.mVideoTrackList.size(); i3++) {
            xrc xrc = this.mVideoTrackList.get(i3);
            NvsVideoTrack appendVideoTrack = nvsTimeline.appendVideoTrack();
            if (appendVideoTrack == null) {
                kg8.o(TAG, "nvsVideoTrack is null!", null);
                return false;
            }
            xrc.f12238a = appendVideoTrack;
            xrc.k(xrc.h);
            List<ipa> s = xrc.s();
            kg8.e(TAG, "videoClipList size:" + s.size(), null);
            for (ipa ipa2 : s) {
                String filePath = ipa2.getFilePath();
                String c = ipa2.c();
                int i4 = w7n.f11594a;
                if (context == null || TextUtils.isEmpty(filePath)) {
                    str = null;
                } else {
                    kg8.e("UriUtils", "checkAndGetUriByFilePath,filePath: " + filePath, null);
                    if (!w7n.b(filePath)) {
                        Uri a3 = w7n.a(context, filePath);
                        if (a3 != null) {
                            filePath = a3.toString();
                        }
                    } else if (!s6o.h(filePath)) {
                        kg8.e("UriUtils", "fileSystemPath = " + c, null);
                        if (!TextUtils.isEmpty(c) && (a2 = w7n.a(context, c)) != null) {
                            filePath = a2.toString();
                        }
                    }
                    str = filePath;
                }
                if (!TextUtils.equals(str, ipa2.getFilePath())) {
                    ipa2.J(str);
                    ipa2.L(str);
                }
                if (appendVideoTrack.getIndex() == 0) {
                    nvsVideoClip = appendVideoTrack.appendClip(str, ipa2.s(), ipa2.E());
                    ipa = ipa2;
                    nvsVideoTrack = appendVideoTrack;
                } else {
                    ipa = ipa2;
                    nvsVideoTrack = appendVideoTrack;
                    nvsVideoClip = appendVideoTrack.addClip(str, ipa2.getInPoint(), ipa2.s(), ipa2.E());
                }
                ipa.o0();
                ipa.K();
                kg8.e(TAG, "rebuildVideoTrack nvsVideoTrack clipCount: " + nvsVideoTrack.getClipCount() + "    SrcFilePath  " + ipa.O0() + "    FilePath: " + ipa.getFilePath() + "    ReversePath:     ReverseSourceFilePath: ", null);
                if (nvsVideoClip == null) {
                    kg8.o(TAG, "NvsVideoClip is null!, trimIn = " + ipa.s() + ",trimOut = " + ipa.E(), null);
                    return false;
                }
                appendVideoTrack = nvsVideoTrack;
                rebuildClip(f, i3, xrc, ipa, nvsVideoClip);
            }
            for (int i5 = 0; i5 < appendVideoTrack.getClipCount(); i5++) {
                BaseTransition t0 = xrc.t0(i5);
                if (t0 == null) {
                    appendVideoTrack.setBuiltinTransition(i5, "");
                } else if (!(t0 instanceof MeicamVideoTransition)) {
                    kg8.o(TAG, "transition is not MeicamVideoTransition class!", null);
                } else {
                    MeicamVideoTransition meicamVideoTransition = (MeicamVideoTransition) t0;
                    if (meicamVideoTransition.getType() == 0) {
                        appendVideoTrack.setPackagedTransition(i5, meicamVideoTransition.getName());
                    } else {
                        appendVideoTrack.setBuiltinTransition(i5, meicamVideoTransition.getName());
                    }
                }
            }
        }
        return true;
    }

    private boolean rebuildWaterMark(NvsTimeline nvsTimeline) {
        if (nvsTimeline == null) {
            kg8.n(TAG, "rebuildWaterMark is null!");
            return false;
        } else if (this.mNvsTimeline == null) {
            kg8.n(TAG, "rebuildWaterMark, timeline is null!");
            return false;
        } else {
            kg8.d(TAG, "rebuildWaterMark");
            ArrayList arrayList = new ArrayList();
            for (BaseWaterMark baseWaterMark : this.mWatermarkList) {
                if (baseWaterMark instanceof ppc) {
                    BaseCaption caption = baseWaterMark.getCaption();
                    arrayList.add(caption);
                    removeNvsCaption(caption);
                }
            }
            if (arrayList.isEmpty()) {
                return true;
            }
            rebuildCaption(nvsTimeline, arrayList);
            return true;
        }
    }

    private void removeEmptyAudioTracks() {
        List<opc> list = this.mAudioTrackList;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (this.mAudioTrackList.get(size).u2() == 0) {
                    this.mAudioTrackList.remove(size);
                    if (haveNvsAttach()) {
                        this.mNvsTimeline.removeAudioTrack(size);
                    }
                }
            }
        }
    }

    private boolean removeNvsCaption(BaseCaption baseCaption) {
        if (!(baseCaption instanceof MeicamCaption)) {
            return false;
        }
        MeicamCaption meicamCaption = (MeicamCaption) baseCaption;
        NvsTimeline nvsTimeline = this.mNvsTimeline;
        if (nvsTimeline == null) {
            return false;
        }
        nvsTimeline.removeCaption(meicamCaption.getNvsCaption());
        return true;
    }

    private BaseVideoClipEffect removeSourceBackground(ipa ipa) {
        List<BaseVideoClipEffect> U0 = ipa.U0();
        MeicamBackgroundStoryboard meicamBackgroundStoryboard = null;
        if (tj4.b(U0)) {
            return null;
        }
        for (BaseVideoClipEffect baseVideoClipEffect : U0) {
            if (baseVideoClipEffect.getEffectType() == 1) {
                if (baseVideoClipEffect.isMainEffect()) {
                    meicamBackgroundStoryboard = (MeicamBackgroundStoryboard) baseVideoClipEffect.clone();
                }
                ipa.Q(baseVideoClipEffect);
            }
        }
        return meicamBackgroundStoryboard;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: java.lang.StringBuilder */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int, boolean] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void resetTimelineBitdepth(com.meicam.sdk.NvsStreamingContext r1, com.meicam.sdk.NvsTimeline r2, int r3) {
        /*
            r0 = this;
            com.oplus.aiunit.vision.tgn$a r0 = com.oplus.aiunit.vision.tgn.e
            com.oplus.aiunit.vision.tgn r0 = r0.a()
            boolean r0 = r0.j()
            boolean r2 = r2.changeVideoBitDepth(r0)
            r3 = 0
            r1.clearCachedResources(r3)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "[resetTimelineBitdepth] to "
            r1.<init>(r3)
            r1.append(r0)
            java.lang.String r0 = " status: "
            r1.append(r0)
            java.lang.String r0 = "MeicamTimeline"
            r3 = 3
            com.oplus.aiunit.vision.al2.b(r1, r2, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline.resetTimelineBitdepth(com.meicam.sdk.NvsStreamingContext, com.meicam.sdk.NvsTimeline, int):void");
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public BaseCaption addCaption(@NonNull m13 m13) {
        NvsTimelineCaption nvsTimelineCaption;
        String str = m13.c;
        long j = m13.f6999a;
        int i = m13.e;
        int i2 = m13.d;
        String str2 = m13.f;
        String str3 = m13.g;
        if (j >= 0) {
            long j2 = m13.b;
            if (j2 >= 0 && j2 > j) {
                MeicamCaption meicamCaption = new MeicamCaption();
                NvsTimeline nvsTimeline = this.mNvsTimeline;
                if (nvsTimeline != null) {
                    if (i2 != 0) {
                        nvsTimelineCaption = nvsTimeline.addModularCaption(str, j, j2 - j);
                    } else {
                        nvsTimelineCaption = nvsTimeline.addCaption(str, j, j2 - j, str2);
                    }
                    if (nvsTimelineCaption != null) {
                        nvsTimelineCaption.setFontByFilePath(str3);
                        nvsTimelineCaption.setClipAffinityEnabled(false);
                        meicamCaption.setNvsCaption(nvsTimelineCaption);
                        meicamCaption.setTrackIndex(i);
                    }
                }
                meicamCaption.setCaptionType(i2);
                meicamCaption.setText(str);
                meicamCaption.setInTime(j);
                meicamCaption.setOutTime(j2);
                return meicamCaption;
            }
        }
        kg8.n(TAG, "appendCaption:trim info is wrong");
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public u3a appendAudioTrack() {
        opc opc = new opc();
        this.mAudioTrackList.add(opc);
        if (haveNvsAttach()) {
            opc.b = this.mNvsTimeline.appendAudioTrack();
            opc.k(opc.d);
        }
        return opc;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public BaseCaption appendCaption(@NonNull m13 m13) {
        BaseCaption addCaption = addCaption(m13);
        if (addCaption != null) {
            this.mCaptionList.add(addCaption);
        }
        return addCaption;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public spa appendVideoTrack() {
        xrc xrc = new xrc();
        this.mVideoTrackList.add(xrc);
        if (haveNvsAttach()) {
            xrc.f12238a = this.mNvsTimeline.appendVideoTrack();
            xrc.k(xrc.h);
        }
        return xrc;
    }

    public void bindNvsObject(NvsTimeline nvsTimeline) {
        this.mNvsTimeline = nvsTimeline;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public String getAiCaptionStyleId() {
        return this.mAiCaptionStyleId;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public u3a getAudioTrack(int i) {
        if (i < this.mAudioTrackList.size()) {
            return this.mAudioTrackList.get(i);
        }
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public int getAudioTrackCount() {
        return this.mAudioTrackList.size();
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public List<? extends u3a> getAudioTrackList() {
        return this.mAudioTrackList;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public AitInfo getAutoEnhanceValueMap(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        NvsImageContentInfo nvsImageContentInfo = new NvsImageContentInfo();
        nvsImageContentInfo.contentType = 0;
        return AiAdjust.getUserParameters(AiAdjust.getAutoToneParameter(a42.t(bitmap), width, height, nvsImageContentInfo, new AitInfo()), new AitInfo(), 1.0d);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public float getCaptionFontSizeFromTimelineSize(int i, int i2) {
        if (i > i2) {
            i = i2;
        }
        return (((float) i) / 1080.0f) * CAPTION_FONT_SIZE_BASE;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public List<BaseCaption> getCaptionList() {
        return new ArrayList(this.mCaptionList);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public String getCoverFilePath() {
        return this.mCoverFilePath;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public EditorCoverHelper.CoverMode getCoverMode() {
        return this.mCoverMode;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public Long getCoverTimestamp() {
        return this.mCoverTimestamp;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public long getDuration() {
        long j;
        xrc xrc;
        if (this.mVideoTrackList.isEmpty() || (xrc = this.mVideoTrackList.get(0)) == null) {
            j = 0;
        } else {
            j = xrc.getDuration();
        }
        this.mTimelineDuration = j / 1000;
        return j;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public List<BaseVideoFx> getFilterVideoFxs() {
        return this.mFilterFxList;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public int getFps() {
        return this.mFps;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public int getHeight() {
        return this.mHeight;
    }

    public float getMaxFps() {
        List<ipa> mainTrackVideoClipList = getMainTrackVideoClipList();
        float f = 0.0f;
        if (mainTrackVideoClipList == null || mainTrackVideoClipList.isEmpty()) {
            kg8.j(3, TAG, "[hasSpeedEffect] clipList is null or empty");
            return 0.0f;
        }
        for (int i = 0; i < mainTrackVideoClipList.size(); i++) {
            ipa ipa = mainTrackVideoClipList.get(i);
            if (ipa != null) {
                float fps = ipa.getFps();
                kg8.b(TAG, 3, "[getTimelineMaxFps] clip[" + i + "] fps: " + fps);
                f = Math.max(f, fps);
            } else {
                kg8.G(3, TAG, "[getTimelineMaxFps] clip[" + i + "] is null");
            }
        }
        return f;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public float getMaxSpeederValue() {
        return this.mMaxSpeederValue;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public int getMusicId() {
        return this.mMusicId;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public int getMusicPointType() {
        return this.mMusicPointType;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public List<List<BaseVideoFx>> getNeedSyncSpeederEffectList() {
        ArrayList arrayList = new ArrayList();
        for (List list : Arrays.asList(this.mFilterFxList, this.mCaptionList)) {
            if (list != null) {
                arrayList.add(new ArrayList(list));
            }
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public boolean getNeedTrimMusic() {
        return this.mNeedTrimMusic;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public float getNodeFps() {
        return this.mNodeFps;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public String getNodeResolution() {
        return this.mResolution;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public Size getOriginalSize() {
        return new Size(this.mOriginalWidth, this.mOriginalHeight);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public dfi getRatioOption() {
        return this.mRatioOption;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public boolean getSkipAudio() {
        return this.mSkipAudio;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public int getSrcFileFps() {
        return this.mSrcFileFps;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public int getTrackIndex(poa poa) {
        if (poa instanceof u3a) {
            List<opc> list = this.mAudioTrackList;
            if (list != null) {
                return list.indexOf(poa);
            }
            kg8.n(TAG, "mAudioTrackList is null!");
            return -1;
        } else if (!(poa instanceof spa)) {
            return -1;
        } else {
            List<xrc> list2 = this.mVideoTrackList;
            if (list2 != null) {
                return list2.indexOf(poa);
            }
            kg8.n(TAG, "mVideoTrackList is null!");
            return -1;
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public List<BaseVideoFx> getVideoFxs() {
        return this.mVideoFxList;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public spa getVideoTrack(int i) {
        if (i < this.mVideoTrackList.size()) {
            return this.mVideoTrackList.get(i);
        }
        return null;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public int getVideoTrackCount() {
        return this.mVideoTrackList.size();
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public List<? extends spa> getVideoTrackList() {
        return this.mVideoTrackList;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public int getWidth() {
        return this.mWidth;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public Bitmap grabImageFromTimeline(long j, int i) {
        NvsStreamingContext nvsStreamingContext = dh6.b().f3268a;
        if (nvsStreamingContext == null) {
            kg8.n(TAG, "streamingContext is null!");
            return null;
        }
        if (i <= 0) {
            i = this.mWidth;
        }
        Long valueOf = Long.valueOf(System.currentTimeMillis());
        Bitmap grabImageFromTimeline = nvsStreamingContext.grabImageFromTimeline(this.mNvsTimeline, j, new NvsRational(i, this.mWidth));
        StringBuilder sb = new StringBuilder("grabImageFromTimeline, cost: ");
        long longValue = valueOf.longValue();
        kg8 kg8 = kg8.f6299a;
        d61.b(longValue, sb, TAG, 3);
        if (grabImageFromTimeline != null && !grabImageFromTimeline.isPremultiplied()) {
            grabImageFromTimeline.setPremultiplied(true);
        }
        return grabImageFromTimeline;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public boolean grabImageFromTimelineAsync(o89 o89, IImageGrabListener iImageGrabListener) {
        boolean z;
        ColorSpace colorSpace;
        String obj;
        NvsStreamingContext nvsStreamingContext = dh6.b().f3268a;
        if (this.mNvsTimeline == null || nvsStreamingContext == null) {
            kg8.j(3, TAG, "[grabImageFromTimelineAsync] is null, return");
            iImageGrabListener.onImageGrabbedArrived(null, 0);
            return false;
        }
        int i = o89.b;
        if (i <= 0) {
            i = this.mWidth;
        }
        boolean hasChangeBitDepth = hasChangeBitDepth(nvsStreamingContext, o89, iImageGrabListener);
        if (o89.d == null || (colorSpace = o89.e) == null) {
            z = nvsStreamingContext.grabImageFromTimelineAsync(this.mNvsTimeline, o89.f7935a, new NvsRational(i, this.mWidth), 0);
        } else {
            NvsTimeline nvsTimeline = this.mNvsTimeline;
            long j = o89.f7935a;
            NvsRational nvsRational = new NvsRational(i, this.mWidth);
            Bitmap.Config config = o89.d;
            if (colorSpace == null) {
                obj = ColorSpace.Named.SRGB.toString();
            } else if (colorSpace == yk4.j()) {
                obj = ColorSpace.Named.SRGB.toString();
            } else if (colorSpace == yk4.c()) {
                obj = ColorSpace.Named.DISPLAY_P3.toString();
            } else if (colorSpace == yk4.a()) {
                obj = gl4.a().toString();
            } else if (colorSpace == yk4.b()) {
                obj = hl4.a().toString();
            } else {
                obj = ColorSpace.Named.SRGB.toString();
            }
            z = nvsStreamingContext.grabImageFromTimelineAsync(nvsTimeline, j, nvsRational, config, obj, 0);
        }
        if (!z) {
            iImageGrabListener.onImageGrabbedArrived(null, 0);
            nvsStreamingContext.setImageGrabberCallback(null);
        }
        if (hasChangeBitDepth) {
            resetTimelineBitdepth(nvsStreamingContext, this.mNvsTimeline, o89.c);
        }
        return z;
    }

    public boolean hasSpeedEffect() {
        List<ipa> mainTrackVideoClipList = getMainTrackVideoClipList();
        if (mainTrackVideoClipList != null && !mainTrackVideoClipList.isEmpty()) {
            return mainTrackVideoClipList.stream().filter(new sqc()).map(new lec(3)).filter(new tqc()).anyMatch(new pqj(1));
        }
        kg8.j(3, TAG, "[hasSpeedEffect] clipList is null or empty");
        return false;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public boolean isMainTrack(spa spa) {
        if (getTrackIndex(spa) == 0) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public boolean isNeedPicMove() {
        return this.mIsNeedPicMove;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public NvsTimelineCaption rebuildCaption(@NonNull m13 m13) {
        String str = m13.c;
        long j = m13.f6999a;
        int i = m13.d;
        NvsTimeline nvsTimeline = this.mNvsTimeline;
        if (nvsTimeline == null) {
            return null;
        }
        long j2 = m13.b;
        if (i != 0) {
            return nvsTimeline.addModularCaption(str, j, j2 - j);
        }
        return nvsTimeline.addCaption(str, j, j2 - j, "");
    }

    public boolean rebuildTimeline(Context context, NvsTimeline nvsTimeline, boolean z, boolean z2) {
        this.mNeedChangeTimeline = z;
        this.mNeedAdaptationResolution = z2;
        boolean rebuildTimeline = rebuildTimeline(context, nvsTimeline);
        this.mNeedChangeTimeline = false;
        this.mNeedAdaptationResolution = false;
        return rebuildTimeline;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public void removeAudioTrack(int i) {
        List<opc> list;
        if (i < 0 || (list = this.mAudioTrackList) == null || list.size() <= i) {
            kg8.n(TAG, "removeAudioTrack, index out bounds : " + i);
            return;
        }
        this.mAudioTrackList.remove(i);
        if (haveNvsAttach()) {
            this.mNvsTimeline.removeAudioTrack(i);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public boolean removeCaption(BaseCaption baseCaption) {
        if (baseCaption == null) {
            return true;
        }
        this.mCaptionList.remove(baseCaption);
        return removeNvsCaption(baseCaption);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public void removeEmptyAudioTrack() {
        List<opc> list = this.mAudioTrackList;
        if (list != null) {
            synchronized (list) {
                for (int size = this.mAudioTrackList.size() - 1; size >= 0; size--) {
                    if (this.mAudioTrackList.get(size).u2() == 0) {
                        this.mAudioTrackList.remove(size);
                    }
                }
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public void removeFilterVideoFx(BaseVideoFx baseVideoFx) {
        if (baseVideoFx instanceof MeicamTimelineEffect) {
            MeicamTimelineEffect meicamTimelineEffect = (MeicamTimelineEffect) baseVideoFx;
            NvsTimeline nvsTimeline = this.mNvsTimeline;
            if (nvsTimeline != null) {
                nvsTimeline.removeTimelineVideoFx(meicamTimelineEffect.getNvsVideoFx());
            }
            this.mFilterFxList.remove(baseVideoFx);
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public boolean removeFromCaptionList(BaseCaption baseCaption) {
        this.mCaptionList.remove(baseCaption);
        return true;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public void removeVideoFx(BaseVideoFx baseVideoFx) {
        if (baseVideoFx instanceof MeicamTimelineEffect) {
            MeicamTimelineEffect meicamTimelineEffect = (MeicamTimelineEffect) baseVideoFx;
            NvsTimeline nvsTimeline = this.mNvsTimeline;
            if (nvsTimeline != null) {
                nvsTimeline.removeTimelineVideoFx(meicamTimelineEffect.getNvsVideoFx());
            }
            this.mVideoFxList.remove(baseVideoFx);
        } else if (baseVideoFx instanceof CustomEffect) {
            CustomEffect customEffect = (CustomEffect) baseVideoFx;
            if (customEffect.getNvsVideoFxList() != null) {
                for (NvsTimelineVideoFx nvsTimelineVideoFx : customEffect.getNvsVideoFxList()) {
                    this.mNvsTimeline.removeTimelineVideoFx(nvsTimelineVideoFx);
                }
            }
            this.mVideoFxList.remove(baseVideoFx);
        }
    }

    public void seekTo(long j) {
        int size = this.mVideoFxList.size();
        kg8.d(TAG, "SeekTo len:" + size + ", progress:" + j);
        for (int i = 0; i < size; i++) {
            if (this.mVideoFxList.get(i).getType() == 4) {
                this.mVideoFxList.get(i).seekTo(j);
            }
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public void setCoverBitmap(EditorCoverHelper.CoverMode coverMode, Long l, String str) {
        this.mCoverMode = coverMode;
        this.mCoverTimestamp = l;
        this.mCoverFilePath = str;
    }

    /* JADX WARNING: Removed duplicated region for block: B:71:0x00bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setDefaultSourceBackground(com.oplus.aiunit.vision.ipa r19) {
        /*
        // Method dump skipped, instructions count: 374
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline.setDefaultSourceBackground(com.oplus.aiunit.vision.ipa):void");
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public void setFps(int i) {
        this.mFps = i;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public void setMaxSpeederValue(float f) {
        this.mMaxSpeederValue = f;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public void setMusicId(int i) {
        this.mMusicId = i;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public void setMusicPath(String str) {
        this.mMusicPath = str;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public void setMusicPointType(int i) {
        this.mMusicPointType = i;
        hx2.b("setMusicPointType:", i, TAG);
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public void setNeedPicMove(boolean z) {
        this.mIsNeedPicMove = z;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public void setNeedTrimMusic(boolean z) {
        this.mNeedTrimMusic = z;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public void setNodeFps(float f) {
        this.mNodeFps = f;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public void setNodeResolution(String str) {
        if (str != null) {
            this.mResolution = str;
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public void setOriginalSize(Size size) {
        if (size != null) {
            this.mOriginalWidth = size.getWidth();
            this.mOriginalHeight = size.getHeight();
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public void setRatioOption(dfi dfi) {
        this.mRatioOption = dfi;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public void setSrcFileFps(int i) {
        this.mSrcFileFps = i;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public boolean setVideoSize(int i, int i2) {
        boolean z;
        boolean z2 = false;
        if (this.mWidth == i && this.mHeight == i2) {
            kg8.G(3, TAG, "setVideoSize, is same, return");
            return false;
        }
        NvsTimeline nvsTimeline = this.mNvsTimeline;
        if (nvsTimeline == null) {
            this.mWidth = i;
            this.mHeight = i2;
            return false;
        }
        if (nvsTimeline.changeVideoSize(i, i2)) {
            this.mWidth = i;
            this.mHeight = i2;
            z = true;
        } else {
            kg8.o(TAG, "mNvsTimeline.changeVideoSize failed!", null);
            z = false;
        }
        if (this.mWidth == 0 || this.mHeight == 0) {
            return z;
        }
        List<xrc> list = this.mVideoTrackList;
        if (list != null && list.size() > 0) {
            xrc xrc = this.mVideoTrackList.get(0);
            float f = ((float) this.mWidth) / ((float) this.mHeight);
            xrc.f = f;
            if (!xrc.e) {
                Iterator<brc> it = xrc.b.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (it.next().g == 1) {
                            z2 = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                xrc.e = z2;
            }
            if (xrc.e) {
                for (ipa ipa : xrc.s()) {
                    if (ipa.S0() && ipa.a() == 1 && ipa.getWidth() != 0 && ipa.getHeight() != 0) {
                        ipa.d(f, isNeedPicMove());
                    }
                }
            }
        }
        return z;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public void sortCaption() {
        List<BaseCaption> list = this.mCaptionList;
        if (list != null) {
            Collections.sort(list, new Comparator<BaseCaption>() { // from class: com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline.1
                public int compare(BaseCaption baseCaption, BaseCaption baseCaption2) {
                    if (baseCaption.getInTime() > baseCaption2.getInTime()) {
                        return 1;
                    }
                    return baseCaption.getInTime() == baseCaption2.getInTime() ? 0 : -1;
                }
            });
        }
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public boolean trimAudioToVideo() {
        al2.b(new StringBuilder("[trimAudioToVideo]: mNeedTrimMusic = "), this.mNeedTrimMusic, TAG, 3);
        boolean z = true;
        if (!this.mNeedTrimMusic) {
            this.mNeedTrimMusic = true;
            return false;
        }
        long duration = getDuration();
        for (opc opc : this.mAudioTrackList) {
            int u2 = opc.u2();
            int i = z ? 1 : 0;
            int i2 = z ? 1 : 0;
            int i3 = z ? 1 : 0;
            int i4 = z ? 1 : 0;
            int i5 = z ? 1 : 0;
            int i6 = z ? 1 : 0;
            for (int i7 = u2 - i; i7 >= 0; i7--) {
                d6a O3 = opc.O3(i7);
                if (O3 != null) {
                    long inPoint = O3.getInPoint();
                    long outPoint = O3.getOutPoint();
                    StringBuilder a2 = gq.a("[trimAudioToVideo]: dur= ", O3.getDuration(), ",maxVideoDur= ");
                    a2.append(duration);
                    ogc.b(a2, ",start= ", inPoint, ",end= ");
                    a2.append(outPoint);
                    kg8.b(TAG, 3, a2.toString());
                    if (inPoint >= duration) {
                        opc.i7(inPoint, outPoint);
                    } else if (outPoint > duration) {
                        long E = O3.E();
                        if (duration - inPoint < 100000) {
                            opc.i7(inPoint, outPoint);
                        } else {
                            z = true;
                            O3.S(E - (outPoint - duration), true);
                        }
                    }
                    z = true;
                }
            }
        }
        removeEmptyAudioTracks();
        this.mNeedTrimMusic = z;
        return z;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline, java.lang.Object
    public MeicamTimeline clone() {
        MeicamTimeline meicamTimeline;
        u3a audioTrack;
        if (this.mSkipAudio && (audioTrack = getAudioTrack(0)) != null) {
            audioTrack.V3();
        }
        Gson gson = dh6.b().f;
        try {
            meicamTimeline = (MeicamTimeline) gson.fromJson(gson.toJson(this), (Class<Object>) getClass());
        } catch (Exception e) {
            k85.b("clone error ：", e, TAG);
            meicamTimeline = null;
        }
        return meicamTimeline == null ? new MeicamTimeline() : meicamTimeline;
    }

    public boolean rebuildTimeline(Context context, NvsTimeline nvsTimeline) {
        if (nvsTimeline == null) {
            kg8.n(TAG, "timeline is null!");
            return false;
        }
        this.mNvsTimeline = nvsTimeline;
        clearTimeline(nvsTimeline);
        rebuildSize(nvsTimeline);
        rebuildFps(nvsTimeline);
        if (!rebuildVideoTrack(context, nvsTimeline)) {
            return false;
        }
        rebuildAudioTrack(nvsTimeline);
        if (!rebuildCaption(nvsTimeline, getCaptionList()) || !rebuildTimelineVideoFx(nvsTimeline) || !rebuildWaterMark(nvsTimeline)) {
            return false;
        }
        this.mNvsTimeline.setAudioFadeOutDuration(1000000);
        return true;
    }

    private boolean rebuildCaption(NvsTimeline nvsTimeline, List<BaseCaption> list) {
        kg8.d(TAG, "rebuildCaption");
        if (nvsTimeline == null || list == null) {
            kg8.n(TAG, "timeline is null!");
            return false;
        }
        for (BaseCaption baseCaption : list) {
            if (baseCaption instanceof MeicamCaption) {
                ((MeicamCaption) baseCaption).rebuild(this);
            }
        }
        return true;
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public void addCaptionInAndOutTime(int i, long j) {
    }

    @Override // com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline
    public void reduceCaptionInAndOutTime(int i, long j) {
    }
}
