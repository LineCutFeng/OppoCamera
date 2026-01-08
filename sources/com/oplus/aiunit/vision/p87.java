package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.MeicamTimeline;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.video.VideoClipPlaybackMode;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: EnginePlayingTimeManager.kt */
@SourceDebugExtension({"SMAP\nEnginePlayingTimeManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnginePlayingTimeManager.kt\ncom/oplus/gallery/videoeditorpage/video/business/manager/EnginePlayingTimeManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n1#2:151\n*E\n"})
/* loaded from: classes11.dex */
public final class p87 {

    /* renamed from: a  reason: collision with root package name */
    public final ch6 f8379a;
    public d6a b;
    public VideoClipPlaybackMode c;

    public p87(ch6 ch6) {
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        this.f8379a = ch6;
    }

    public final long a() {
        boolean z;
        long B = this.f8379a.B();
        d6a d6a = this.b;
        if (d6a == null) {
            return B;
        }
        if (this.c == VideoClipPlaybackMode.SINGLE_VIDEO_CLIP) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            d6a = null;
        }
        if (d6a != null) {
            return RangesKt.coerceIn(B - d6a.getInPoint(), 0L, d6a.getDuration());
        }
        return B;
    }

    public final long b() {
        boolean z;
        d6a d6a = this.b;
        if (d6a != null) {
            if (this.c == VideoClipPlaybackMode.SINGLE_VIDEO_CLIP) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                d6a = null;
            }
            if (d6a != null) {
                return d6a.getDuration();
            }
        }
        return this.f8379a.C();
    }

    public final void c(VideoClipPlaybackMode videoClipPlaybackMode, d6a d6a) {
        Unit unit;
        ch6 ch6;
        MeicamTimeline t;
        boolean z;
        this.c = videoClipPlaybackMode;
        if (d6a != null) {
            this.b = d6a;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null && (t = (ch6 = this.f8379a).t()) != null) {
            if (videoClipPlaybackMode == VideoClipPlaybackMode.SINGLE_VIDEO_CLIP) {
                List<? extends spa> videoTrackList = t.getVideoTrackList();
                boolean z2 = false;
                if (videoTrackList == null || videoTrackList.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    List<? extends spa> videoTrackList2 = t.getVideoTrackList();
                    Intrinsics.checkNotNullExpressionValue(videoTrackList2, "getVideoTrackList(...)");
                    List<ipa> s = ((spa) CollectionsKt.first((List<? extends Object>) videoTrackList2)).s();
                    List<ipa> list = s;
                    if (list == null || list.isEmpty()) {
                        z2 = true;
                    }
                    if (z2) {
                        kg8.l("EnginePlaybackManager", 3, "[cacheCurrentPlayingVideoClip] clipList is is null or empty", null);
                        return;
                    }
                    long B = ch6.B();
                    long j = 0;
                    for (ipa ipa : s) {
                        j += ipa.getDuration();
                        if (B < j) {
                            this.b = ipa;
                            return;
                        }
                    }
                    if (j <= B) {
                        kg8.l("EnginePlaybackManager", 3, "[cacheCurrentPlayingVideoClip] currentTime exceeds total duration", null);
                        return;
                    }
                    return;
                }
            }
            kg8.b("EnginePlaybackManager", 3, "[cacheCurrentPlayingVideoClip] is not single video playback mode or videoTrackList is empty");
            this.b = null;
        }
    }
}
