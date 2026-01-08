package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Color;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.text.TextUtils;
import android.util.Rational;
import com.meicam.sdk.NvsAudioResolution;
import com.meicam.sdk.NvsRational;
import com.meicam.sdk.NvsStreamingContext;
import com.meicam.sdk.NvsTimeline;
import com.meicam.sdk.NvsVideoResolution;
import com.meicam.sdk.NvsVideoTrack;
import com.meicam.themehelper.NvsImageFileDesc;
import com.meicam.themehelper.NvsMusicSelected;
import com.meicam.themehelper.NvsParseHelper;
import com.meicam.themehelper.NvsThemeHelper;
import com.oplus.aiunit.vision.fhj;
import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;
import com.oplus.gallery.videoeditorpage.memories.engine.GalleryVideoEngineFactory$Engine;
import com.oplus.gallery.videoeditorpage.memories.engine.meicam.MeicamVideoView;
import com.oplus.gallery.videoeditorpage.memories.resource.manager.a;
import com.oplus.gallery.videoeditorpage.resource.room.bean.MusicItem;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: GalleryVideoEngineManager.kt */
/* loaded from: classes11.dex */
public final class mu8 implements kpa {

    /* renamed from: a  reason: collision with root package name */
    public final frc f7335a;
    public final AudioManager b;
    public final AudioFocusRequest c;

    public mu8(Context context, ku8 ku8) {
        Intrinsics.checkNotNullParameter(context, "context");
        GalleryVideoEngineFactory$Engine galleryVideoEngineFactory$Engine = GalleryVideoEngineFactory$Engine.MEICAM;
        Intrinsics.checkNotNullParameter(context, "context");
        int i = ju8.f6054a[galleryVideoEngineFactory$Engine.ordinal()];
        frc frc = new frc(context, ku8);
        Intrinsics.checkNotNullExpressionValue(frc, "createVideoEngine(...)");
        this.f7335a = frc;
        AudioFocusRequest build = new AudioFocusRequest.Builder(1).setAudioAttributes(new AudioAttributes.Builder().setLegacyStreamType(3).build()).setOnAudioFocusChangeListener(new AudioManager.OnAudioFocusChangeListener() { // from class: com.oplus.aiunit.vision.lu8
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i2) {
                mu8 mu8 = mu8.this;
                Intrinsics.checkNotNullParameter(mu8, "this$0");
                kg8.e("GalleryVideoEngineManager", "onAudioFocusChange, focusChange= " + i2, null);
                if ((i2 == -2 || i2 == -1) && mu8.L1()) {
                    mu8.m2();
                }
            }
        }).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        this.c = build;
        Object systemService = context.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.b = (AudioManager) systemService;
    }

    public final void F2() {
        AudioManager audioManager = this.b;
        if (audioManager != null) {
            audioManager.requestAudioFocus(this.c);
        }
        frc frc = this.f7335a;
        NvsStreamingContext c = frc.c();
        if (c == null) {
            kg8.G(3, "MeicamVideoEngine", "resume: NvsStreaming context isn't initialized or has been recycled");
            return;
        }
        int streamingEngineState = c.getStreamingEngineState();
        mq.b("resume() state:", streamingEngineState, "MeicamVideoEngine", 3);
        if (streamingEngineState != 0 && streamingEngineState != 4) {
            return;
        }
        if (frc.o != null) {
            NvsTimeline nvsTimeline = frc.q;
            c.playbackTimeline(nvsTimeline, c.getTimelineCurrentPosition(nvsTimeline), -1L, frc.o, true, 0);
            return;
        }
        NvsTimeline nvsTimeline2 = frc.q;
        c.playbackTimeline(nvsTimeline2, c.getTimelineCurrentPosition(nvsTimeline2), -1L, 0, true, 0);
    }

    public final int G0() {
        int i;
        pqc pqc = this.f7335a.c;
        if (pqc.i == null) {
            i = 0;
        } else {
            i = 1;
        }
        int photoCount = pqc.c.getPhotoCount() - i;
        kg8.e("MeicamThemeHelper", cfi.a("getThemeVideoClipCount count = ", photoCount, ", coverCount = ", i), null);
        return photoCount;
    }

    public final boolean L1() {
        NvsStreamingContext c = this.f7335a.c();
        if (c == null) {
            kg8.G(3, "MeicamVideoEngine", "isPlaying: NvsStreaming context isn't initialized or has been recycled");
        } else if (c.getStreamingEngineState() == 3) {
            return true;
        }
        return false;
    }

    public final void M3() {
        frc frc = this.f7335a;
        frc.getClass();
        kg8.b("MeicamVideoEngine", 3, "stop: force = true");
        NvsStreamingContext c = frc.c();
        if (c == null) {
            kg8.G(3, "MeicamVideoEngine", "stop: NvsStreaming context isn't initialized or has been recycled, is force stop: true");
        } else {
            c.stop(1);
        }
    }

    public final void Q(PrintWriter printWriter) {
        Intrinsics.checkNotNull(printWriter);
        frc frc = this.f7335a;
        frc.getClass();
        Intrinsics.checkNotNullParameter(printWriter, "writer");
        pqc pqc = frc.c;
        pqc.getClass();
        printWriter.println("----------------------- Dump GalleryThemeHelper start -----------------------");
        StringBuilder sb = new StringBuilder("dump MaxTotalTime = ");
        NvsThemeHelper nvsThemeHelper = pqc.c;
        sb.append(nvsThemeHelper.getmaxTotalTime());
        printWriter.println(sb.toString());
        printWriter.println("dump MinTotalTime = " + nvsThemeHelper.getMinTotalTime());
        printWriter.println("dump PhotoCount = " + nvsThemeHelper.getPhotoCount());
        StringBuilder sb2 = new StringBuilder("dump titleText = ");
        sb2.append(nvsThemeHelper.getCaptionText(0));
        printWriter.println(sb2.toString());
        printWriter.println("dump timeText = " + nvsThemeHelper.getCaptionText(1));
        printWriter.println("dump CurrentTheme = " + nvsThemeHelper.getCurrentThemeName());
        NvsMusicSelected currentMusicSelected = nvsThemeHelper.getCurrentMusicSelected();
        if (currentMusicSelected != null) {
            printWriter.println("dump CurrentMusic = " + currentMusicSelected.selectedDesc);
        }
        NvsImageFileDesc cover = nvsThemeHelper.getCover();
        if (cover != null) {
            printWriter.println("dump CurrentCover = " + cover.filePath);
        }
        ArrayList<String> timelineClipPaths = nvsThemeHelper.getTimelineClipPaths();
        if (timelineClipPaths != null && timelineClipPaths.size() > 0) {
            printWriter.println("-------- dump curVideoClipList --------");
            printWriter.println("dump VideoClipList.size = " + timelineClipPaths.size());
            for (int i = 0; i < timelineClipPaths.size(); i++) {
                try {
                    printWriter.println("dump curVideoClipList i " + i + ", fileLastTime = " + NvsParseHelper.getFileLastTime(timelineClipPaths.get(i)) + ", info = " + timelineClipPaths.get(i));
                } catch (Exception e) {
                    mq1.b("dumpThemeInfo e = ", e, "MeicamThemeHelper", null);
                }
            }
        }
        printWriter.println("----------------------- Dump GalleryThemeHelper end -----------------------");
        printWriter.println("");
    }

    public final ArrayList<String> U0() {
        Integer num;
        ArrayList<String> timelineClipPaths = this.f7335a.c.c.getTimelineClipPaths();
        StringBuilder sb = new StringBuilder("getThemeVideoClipList size = ");
        if (timelineClipPaths != null) {
            num = Integer.valueOf(timelineClipPaths.size());
        } else {
            num = null;
        }
        yn.c(sb, num, "MeicamThemeHelper", null);
        return timelineClipPaths;
    }

    public final String X() {
        return this.f7335a.c.c();
    }

    public final long Y0() {
        return this.f7335a.d();
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0058  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean a(com.oplus.gallery.framework.abilities.videoedit.data.ThemeInfo r8) {
        /*
            r7 = this;
            com.oplus.aiunit.vision.frc r7 = r7.f7335a
            com.oplus.aiunit.vision.pqc r7 = r7.c
            r7.getClass()
            r0 = 0
            r1 = 0
            java.lang.String r2 = "MeicamThemeHelper"
            if (r8 != 0) goto L_0x0013
            java.lang.String r7 = "addTheme path is null."
            com.oplus.aiunit.vision.kg8.K(r2, r7, r0)
            goto L_0x0070
        L_0x0013:
            java.lang.String r3 = r8.getFilePath()
            int r4 = r8.getSource()
            r5 = 1
            if (r4 == r5) goto L_0x001f
            r1 = r5
        L_0x001f:
            com.meicam.themehelper.NvsThemeHelper r4 = r7.c
            boolean r1 = r4.applyTimelineTheme(r3, r1)
            if (r1 == 0) goto L_0x006b
            com.oplus.gallery.videoeditorpage.memories.resource.manager.a r3 = com.oplus.gallery.videoeditorpage.memories.resource.manager.a.t()
            int r6 = r8.getSongId()
            com.oplus.gallery.videoeditorpage.resource.room.bean.MusicItem r3 = r3.v(r6)
            if (r3 != 0) goto L_0x003d
            java.lang.String r3 = "Memories.MusicSourceManager"
            java.lang.String r6 = "musicItem is null"
            com.oplus.aiunit.vision.kg8.o(r3, r6, r0)
            goto L_0x0048
        L_0x003d:
            int r6 = r8.getCategory()
            if (r6 != r5) goto L_0x0048
            java.lang.String r3 = com.oplus.gallery.videoeditorpage.memories.resource.manager.a.u(r3)
            goto L_0x0049
        L_0x0048:
            r3 = r0
        L_0x0049:
            java.lang.String r6 = "addTheme success"
            com.oplus.aiunit.vision.kg8.e(r2, r6, r0)
            r7.b(r3)
            int r7 = r8.getSource()
            if (r7 != r5) goto L_0x0058
            goto L_0x0070
        L_0x0058:
            android.graphics.PointF r7 = new android.graphics.PointF
            r8 = 0
            r0 = 1099694080(0x418c0000, float:17.5)
            r7.<init>(r8, r0)
            android.graphics.PointF r0 = new android.graphics.PointF
            r2 = -1056964608(0xffffffffc1000000, float:-8.0)
            r0.<init>(r8, r2)
            r4.setCaptionTranslation(r7, r0, r5)
            goto L_0x0070
        L_0x006b:
            java.lang.String r7 = "addTheme fail"
            com.oplus.aiunit.vision.kg8.e(r2, r7, r0)
        L_0x0070:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mu8.a(com.oplus.gallery.framework.abilities.videoedit.data.ThemeInfo):boolean");
    }

    public final boolean a1(fin fin) {
        int i;
        int i2;
        int i3;
        fhj.b bVar;
        fhj.c cVar;
        fhj.d dVar;
        fhj.e eVar;
        fhj.f fVar;
        Intrinsics.checkNotNullParameter(fin, "videoSpec");
        Rational rational = new Rational(MathKt.roundToInt(fin.c), 1);
        frc frc = this.f7335a;
        frc.getClass();
        Intrinsics.checkNotNullParameter(rational, NvsStreamingContext.COMPILE_FPS);
        int i4 = fin.f4158a;
        if (i4 <= 0 || (i = fin.b) <= 0) {
            kg8.l("MeicamVideoEngine", 3, "initEngine error: the videoWidth and videoHeight must not less than 0", null);
        } else {
            int i5 = i4 % 4;
            if (i5 != 0) {
                i2 = i4 - i5;
                mq.b("cropSize, need change videoWidth:", i2, "MeicamVideoEngine", 3);
            } else {
                i2 = i4;
            }
            int i6 = i % 2;
            if (i6 != 0) {
                i3 = i - i6;
                mq.b("cropSize, need change mVideoHeight:", i3, "MeicamVideoEngine", 3);
            } else {
                i3 = i;
            }
            int[] iArr = {i2, i3};
            frc.s = iArr[0];
            frc.t = iArr[1];
            NvsStreamingContext c = frc.c();
            if (c == null) {
                kg8.l("MeicamVideoEngine", 3, "initEngine error: NvsStreaming context isn't initialized or has been recycled", null);
            } else {
                StringBuilder a2 = bl2.a("initEngine createTimeline w:", i4, ", h:", i, ", fps:");
                a2.append(rational.floatValue());
                kg8.b("MeicamVideoEngine", 3, a2.toString());
                int i7 = frc.s;
                int i8 = frc.t;
                arc arc = frc.b;
                arc.getClass();
                NvsVideoResolution nvsVideoResolution = new NvsVideoResolution();
                nvsVideoResolution.imageWidth = i7;
                nvsVideoResolution.imageHeight = i8;
                nvsVideoResolution.imagePAR = new NvsRational(1, 1);
                if (rdn.g(arc.u)) {
                    nvsVideoResolution.bitDepth = 1;
                }
                NvsRational nvsRational = new NvsRational(rational.getNumerator(), rational.getDenominator());
                NvsAudioResolution nvsAudioResolution = new NvsAudioResolution();
                nvsAudioResolution.sampleRate = 44100;
                nvsAudioResolution.channelCount = 2;
                NvsTimeline createTimeline = c.createTimeline(nvsVideoResolution, nvsRational, nvsAudioResolution);
                if (createTimeline == null) {
                    kg8.l("MeicamVideoEngine", 3, "[initEngine] error: create timeline failed", null);
                } else {
                    frc.q = createTimeline;
                    if (Float.compare(rational.floatValue(), 0.0f) > 0) {
                        rational.floatValue();
                    }
                    vqc vqc = new vqc(createTimeline);
                    fhj fhj = new fhj(frc.x);
                    frc.m = fhj;
                    c.setCompileCallback(fhj.b);
                    fhj fhj2 = frc.m;
                    if (fhj2 != null) {
                        bVar = fhj2.c;
                    } else {
                        bVar = null;
                    }
                    c.setCompileCallback2(bVar);
                    fhj fhj3 = frc.m;
                    if (fhj3 != null) {
                        cVar = fhj3.d;
                    } else {
                        cVar = null;
                    }
                    c.setPlaybackCallback(cVar);
                    fhj fhj4 = frc.m;
                    if (fhj4 != null) {
                        dVar = fhj4.e;
                    } else {
                        dVar = null;
                    }
                    c.setPlaybackCallback2(dVar);
                    fhj fhj5 = frc.m;
                    if (fhj5 != null) {
                        eVar = fhj5.f;
                    } else {
                        eVar = null;
                    }
                    c.setStreamingEngineCallback(eVar);
                    fhj fhj6 = frc.m;
                    if (fhj6 != null) {
                        fVar = fhj6.g;
                    } else {
                        fVar = null;
                    }
                    c.setPlaybackExceptionCallback(fVar);
                    lpc lpc = frc.f4253a;
                    lpc.f6863a = createTimeline;
                    kg8.e("MeicamAudioClip", "setTimeline audioTrackCount:" + lpc.f6863a.audioTrackCount(), null);
                    lpc.b = createTimeline.appendAudioTrack();
                    arc.c = createTimeline;
                    kg8.e("MeicamVideoClip", "setTimeline videoTrackCount:" + arc.c.videoTrackCount(), null);
                    arc.d = createTimeline.appendVideoTrack();
                    frc.c.b = createTimeline;
                    frc.d.getClass();
                    grc grc = frc.e;
                    grc.getClass();
                    Intrinsics.checkNotNullParameter(vqc, "meicamTimeline");
                    grc.b = vqc.f11375a;
                    mrc mrc = frc.f;
                    mrc.f7299a = createTimeline;
                    kg8.e("MeicamVideoTheme", "setTimeline videoTrackCount:" + mrc.f7299a.videoTrackCount(), null);
                    ac5 ac5 = frc.g;
                    ac5.getClass();
                    Intrinsics.checkNotNullParameter(createTimeline, "timeline");
                    ac5.f1860a = createTimeline;
                    frc.h.getClass();
                    Intrinsics.checkNotNullParameter(vqc, "timeline");
                    frc.j.getClass();
                    createTimeline.getVideoTrackByIndex(0);
                    frc.i.getClass();
                    frc.k.getClass();
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean c(MediaInfo mediaInfo) {
        pqc pqc = this.f7335a.c;
        pqc.getClass();
        boolean z = false;
        if (mediaInfo == null || TextUtils.isEmpty(mediaInfo.mPath)) {
            kg8.K("MeicamThemeHelper", "addThemeVideoCover info is null or mPath is null. info = " + mediaInfo, null);
        } else {
            NvsImageFileDesc nvsImageFileDesc = new NvsImageFileDesc();
            nvsImageFileDesc.filePath = mediaInfo.mUri;
            nvsImageFileDesc.hasFace = false;
            z = pqc.c.applyCover(nvsImageFileDesc);
            if (z) {
                pqc.i = mediaInfo;
                pqc.d.f();
            }
            StringBuilder a2 = ddo.a("addThemeVideoCover result = ", z, ",  hasFace = ");
            a2.append(nvsImageFileDesc.hasFace);
            a2.append(",  faceRect = ");
            a2.append(nvsImageFileDesc.faceRect);
            a2.append(",  info = ");
            a2.append(mediaInfo);
            kg8.e("MeicamThemeHelper", a2.toString(), null);
        }
        return z;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e3(int r6) {
        /*
            r5 = this;
            com.oplus.aiunit.vision.frc r5 = r5.f7335a
            com.oplus.aiunit.vision.pqc r5 = r5.c
            com.meicam.sdk.NvsTimeline r0 = r5.b
            r1 = 0
            java.lang.String r2 = "MeicamThemeHelper"
            if (r0 != 0) goto L_0x0011
            java.lang.String r6 = "getVideoClipStartTime mTimeline is null."
            com.oplus.aiunit.vision.kg8.K(r2, r6, r1)
            goto L_0x0059
        L_0x0011:
            if (r6 >= 0) goto L_0x0019
            java.lang.String r0 = "getVideoClipStartTime index is invalid. index = "
            com.oplus.aiunit.vision.z2c.a(r0, r6, r2, r1)
            goto L_0x0059
        L_0x0019:
            r3 = 0
            com.meicam.sdk.NvsVideoTrack r0 = r0.getVideoTrackByIndex(r3)
            java.lang.String r3 = "getVideoClipStartTime index = "
            java.lang.String r4 = ", getClipCount = "
            java.lang.StringBuilder r3 = com.oplus.aiunit.vision.be8.a(r3, r6, r4)
            if (r0 == 0) goto L_0x0031
            int r4 = r0.getClipCount()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L_0x0032
        L_0x0031:
            r4 = r1
        L_0x0032:
            com.oplus.aiunit.vision.yn.c(r3, r4, r2, r1)
            if (r0 == 0) goto L_0x0059
            int r3 = r0.getClipCount()
            if (r3 <= r6) goto L_0x0059
            com.meicam.sdk.NvsVideoClip r6 = r0.getClipByIndex(r6)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "getVideoClipStartTime clip = "
            r0.<init>(r3)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            com.oplus.aiunit.vision.kg8.e(r2, r0, r1)
            if (r6 == 0) goto L_0x0059
            long r3 = r6.getInPoint()
            goto L_0x005b
        L_0x0059:
            r3 = -1
        L_0x005b:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "seekToThemePosition startTime = "
            r6.<init>(r0)
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            com.oplus.aiunit.vision.kg8.K(r2, r6, r1)
            r0 = 0
            int r6 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r6 < 0) goto L_0x0084
            com.oplus.aiunit.vision.frc r6 = r5.d
            r6.getClass()
            r0 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 / r0
            r6.g(r3)
            com.oplus.aiunit.vision.ku8 r5 = r5.e
            if (r5 == 0) goto L_0x0084
            r5.c()
        L_0x0084:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mu8.e3(int):void");
    }

    public final boolean k(long j) {
        pqc pqc = this.f7335a.c;
        if (pqc.b == null) {
            kg8.K("MeicamThemeHelper", "changeThemeDuration mTimeline is null.", null);
            return false;
        }
        pqc.d.getClass();
        boolean changeTimelineDuration = pqc.c.changeTimelineDuration(1000 * j);
        kg8.e("MeicamThemeHelper", "changeThemeDuration duration = " + j + ", result = " + changeTimelineDuration, null);
        return changeTimelineDuration;
    }

    public final void m() {
        Integer num;
        NvsTimeline nvsTimeline = this.f7335a.c.b;
        if (nvsTimeline == null) {
            kg8.K("MeicamThemeHelper", "cleanBuiltinTransition mTimeline is null.", null);
            return;
        }
        NvsVideoTrack videoTrackByIndex = nvsTimeline.getVideoTrackByIndex(0);
        StringBuilder sb = new StringBuilder("cleanBuiltinTransition, getClipCount = ");
        if (videoTrackByIndex != null) {
            num = Integer.valueOf(videoTrackByIndex.getClipCount());
        } else {
            num = null;
        }
        yn.c(sb, num, "MeicamThemeHelper", null);
        if (videoTrackByIndex != null && videoTrackByIndex.getClipCount() > 0) {
            for (int i = 0; i < videoTrackByIndex.getClipCount(); i++) {
                try {
                    videoTrackByIndex.setBuiltinTransition(i, null);
                } catch (Exception e) {
                    kg8.o("MeicamThemeHelper", "cleanBuiltinTransition error:", e);
                    return;
                }
            }
        }
    }

    public final void m2() {
        NvsStreamingContext c = this.f7335a.c();
        if (c == null) {
            kg8.G(3, "MeicamVideoEngine", "pause: NvsStreaming context isn't initialized or has been recycled");
            return;
        }
        int streamingEngineState = c.getStreamingEngineState();
        mq.b("pause() state:", streamingEngineState, "MeicamVideoEngine", 3);
        if (streamingEngineState == 3) {
            c.stop(2);
        }
    }

    public final boolean n(MediaInfo mediaInfo) {
        ku8 ku8;
        pqc pqc = this.f7335a.c;
        if (mediaInfo == null) {
            pqc.getClass();
            kg8.K("MeicamThemeHelper", "deleteThemeVideoClip info is null.", null);
            return false;
        }
        boolean deleteClip = pqc.c.deleteClip(mediaInfo.mUri);
        if (deleteClip && (ku8 = pqc.e) != null) {
            pqc.d.a();
            ku8.c();
        }
        kg8.e("MeicamThemeHelper", "deleteThemeVideoClip result = " + deleteClip + ", info = " + mediaInfo, null);
        return deleteClip;
    }

    public final int n0() {
        String str;
        String c = this.f7335a.c.c();
        int i = 0;
        if (c.startsWith("assets:/music/")) {
            str = c.substring(14, c.length() - 4);
        } else {
            int lastIndexOf = c.lastIndexOf(tt7.c);
            if (lastIndexOf > 0) {
                str = c.substring(0, lastIndexOf);
            } else {
                str = c;
            }
        }
        int e = pqc.e(str);
        List<MusicItem> w = a.t().w();
        if (e == 2) {
            int i2 = 0;
            while (true) {
                if (i2 >= w.size()) {
                    break;
                } else if (TextUtils.equals(w.get(i2).getSourcePath(), str)) {
                    i = i2;
                    break;
                } else {
                    i2++;
                }
            }
        } else if (e == 1) {
            i = w.size() - 1;
        }
        StringBuilder a2 = be8.a("getThemeCurrentMusicPos index = ", i, ", size = ");
        a2.append(w.size());
        a2.append(", music = ");
        a2.append(c);
        kg8.e("MeicamThemeHelper", a2.toString(), null);
        return i;
    }

    public final boolean q1(ArrayList<MediaInfo> arrayList) {
        pqc pqc = this.f7335a.c;
        pqc.getClass();
        if (arrayList.isEmpty()) {
            kg8.K("MeicamThemeHelper", "insertThemeVideoClip infoList is null or empty.", null);
            return false;
        }
        ArrayList<NvsImageFileDesc> arrayList2 = new ArrayList<>();
        Iterator<MediaInfo> it = arrayList.iterator();
        while (it.hasNext()) {
            MediaInfo next = it.next();
            if (next != null) {
                NvsImageFileDesc nvsImageFileDesc = new NvsImageFileDesc();
                nvsImageFileDesc.filePath = next.mUri;
                nvsImageFileDesc.show = true;
                nvsImageFileDesc.alternative = next.mOptimal;
                nvsImageFileDesc.score = next.mScore;
                nvsImageFileDesc.fileLastTime = next.mFileTime;
                boolean isEmpty = true ^ next.mFace.isEmpty();
                nvsImageFileDesc.hasFace = isEmpty;
                if (isEmpty) {
                    nvsImageFileDesc.faceRect = pqc.d((float) next.mWidth, (float) next.mHeight, next.mFace);
                }
                arrayList2.add(nvsImageFileDesc);
                StringBuilder sb = new StringBuilder("insertThemeVideoClip size = ");
                u4c.b(arrayList2, sb, ",  hasFace = ");
                sb.append(nvsImageFileDesc.hasFace);
                sb.append(",  faceRect = ");
                sb.append(nvsImageFileDesc.faceRect);
                sb.append(",  info = ");
                sb.append(next);
                kg8.e("MeicamThemeHelper", sb.toString(), null);
            }
        }
        boolean insertClip = pqc.c.insertClip(arrayList2);
        if (insertClip) {
            pqc.d.g(0);
        }
        ra3.b(arrayList2, ddo.a("insertThemeVideoClip result = ", insertClip, ", size = "), "MeicamThemeHelper", null);
        return insertClip;
    }

    public final void q3() {
        pqc pqc = this.f7335a.c;
        pqc.getClass();
        boolean changeMusicVolumeGain = pqc.c.changeMusicVolumeGain(0.0f);
        kg8.e("MeicamThemeHelper", "setThemeMusicMute isMute = true,  volume = 0.0,  result = " + changeMusicVolumeGain, null);
        pqc.h = "none";
    }

    public final void r3(Color color) {
        frc frc = this.f7335a;
        if (frc instanceof frc) {
            Intrinsics.checkNotNull(color);
            frc.getClass();
            Intrinsics.checkNotNullParameter(color, "color");
            MeicamVideoView meicamVideoView = frc.p;
            if (meicamVideoView != null) {
                meicamVideoView.setBackgroundColor(color.red(), color.green(), color.blue());
            }
        }
    }

    public final void reset() {
        this.f7335a.f();
    }

    public final void s(boolean z) {
        NvsStreamingContext nvsStreamingContext;
        AudioManager audioManager = this.b;
        if (audioManager != null) {
            audioManager.abandonAudioFocusRequest(this.c);
        }
        frc frc = this.f7335a;
        if (z) {
            qpc qpc = frc.n;
            if (qpc != null) {
                if (qpc.b) {
                    nvsStreamingContext = null;
                } else {
                    nvsStreamingContext = qpc.f9095a;
                }
                if (nvsStreamingContext != null) {
                    nvsStreamingContext.stop(4);
                    nvsStreamingContext.removeTimeline(frc.q);
                }
                qpc qpc2 = frc.n;
                if (qpc2 != null) {
                    synchronized (qpc.class) {
                        if (!qpc2.b) {
                            qpc2.b = true;
                            List<LinkedList<qpc>> list = qpc.c;
                            LinkedList<qpc> linkedList = list.get(0);
                            LinkedList<qpc> linkedList2 = list.get(1);
                            if (linkedList.contains(qpc2)) {
                                if (linkedList2.isEmpty()) {
                                    qpc.a();
                                } else {
                                    kg8.A("MeicamContext", String.format(Locale.ENGLISH, "[removeFromContextPool] %d slave streaming context are still working, destroy the master streaming context later", Integer.valueOf(linkedList2.size())));
                                }
                            } else if (linkedList2.contains(qpc2)) {
                                linkedList.get(0).f9095a.destoryAuxiliaryStreamingContext(qpc2.f9095a);
                                kg8.A("MeicamContext", "[removeFromContextPool] slave streaming context has been destroyed");
                                linkedList2.remove(qpc2);
                                qpc.a();
                            } else {
                                kg8.o("MeicamContext", "[removeFromContextPool] Something wrong happens here, this NvsStreamingContext neither Master context nor Slave context, this invoking stack as follow:", new Throwable());
                                if (!linkedList.isEmpty()) {
                                    linkedList.get(0).f9095a.destoryAuxiliaryStreamingContext(qpc2.f9095a);
                                    qpc.a();
                                }
                            }
                        }
                    }
                }
                frc.n = null;
            }
        } else {
            NvsStreamingContext c = frc.c();
            if (c != null) {
                c.removeTimeline(frc.q);
            }
        }
        fhj fhj = frc.m;
        if (fhj != null) {
            fhj.f4140a = null;
        }
        frc.l = null;
    }

    public final long t0() {
        pqc pqc = this.f7335a.c;
        long j = pqc.c.getmaxTotalTime();
        pqc.d.getClass();
        long j2 = j / 1000;
        db1.a("getThemeMaxTotalTime time = ", j2, "MeicamThemeHelper", null);
        return j2;
    }

    public final void u2() {
        boolean z;
        AudioManager audioManager = this.b;
        if (audioManager != null) {
            audioManager.requestAudioFocus(this.c);
        }
        frc frc = this.f7335a;
        NvsStreamingContext c = frc.c();
        if (c == null) {
            kg8.G(3, "MeicamVideoEngine", "play: NvsStreaming context isn't initialized or has been recycled");
            return;
        }
        if (frc.o != null) {
            z = c.playbackTimeline(frc.q, 0L, frc.b(), frc.o, true, 0);
        } else {
            z = c.playbackTimeline(frc.q, 0L, frc.b(), 0, true, 0);
        }
        u4c.a("play.playbackTimeline success = ", z, "MeicamVideoEngine", 3);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
