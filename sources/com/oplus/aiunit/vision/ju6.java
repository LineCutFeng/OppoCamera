package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.track.config.EditorTrackScene;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorTrackUIConfig.kt */
/* loaded from: classes11.dex */
public final class ju6 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f6051a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final long g;
    public final int h;
    public final a i;
    public final a j;
    public final EditorTrackScene k;
    public final boolean l;
    public final boolean m;

    /* compiled from: EditorTrackUIConfig.kt */
    /* loaded from: classes11.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f6052a;
        public final boolean b;
        public final boolean c;
        public final boolean d;
        public final boolean e;
        public final boolean f;
        public final int g;
        public final boolean h;
        public final boolean i;
        public final EditorTrackScene j;

        public a() {
            this(false, false, false, false, false, 0, false, null, AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES);
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f6052a == (aVar = (a) obj).f6052a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f && this.g == aVar.g && this.h == aVar.h && this.i == aVar.i && this.j == aVar.j) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.j.hashCode() + rd5.a(this.i, rd5.a(this.h, l65.a(this.g, rd5.a(this.f, rd5.a(this.e, rd5.a(this.d, rd5.a(this.c, rd5.a(this.b, Boolean.hashCode(this.f6052a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
        }

        public final String toString() {
            return "EditorClipConfig(isShowClipHandle=" + this.f6052a + ", isShowTransition=" + this.b + ", isShowShadow=" + this.c + ", isShowBorder=" + this.d + ", isCanDragClipCrossTrack=" + this.e + ", isCanClipDrag=" + this.f + ", trackMaxClipCount=" + this.g + ", isShowCurveSpeedLabel=" + this.h + ", isDraggingHideBorder=" + this.i + ", trackScene=" + this.j + ')';
        }

        public a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i, boolean z6, EditorTrackScene editorTrackScene, int i2) {
            z = (i2 & 1) != 0 ? false : z;
            z2 = (i2 & 2) != 0 ? false : z2;
            z3 = (i2 & 4) != 0 ? false : z3;
            z4 = (i2 & 8) != 0 ? false : z4;
            z5 = (i2 & 32) != 0 ? false : z5;
            i = (i2 & 64) != 0 ? 50 : i;
            z6 = (i2 & 128) != 0 ? false : z6;
            boolean z7 = (i2 & 256) != 0;
            editorTrackScene = (i2 & 512) != 0 ? EditorTrackScene.NONE : editorTrackScene;
            Intrinsics.checkNotNullParameter(editorTrackScene, "trackScene");
            this.f6052a = z;
            this.b = z2;
            this.c = z3;
            this.d = z4;
            this.e = false;
            this.f = z5;
            this.g = i;
            this.h = z6;
            this.i = z7;
            this.j = editorTrackScene;
        }
    }

    public ju6() {
        this(false, false, false, false, false, null, null, null, false, 8191);
    }

    public final boolean equals(Object obj) {
        ju6 ju6;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ju6) && this.f6051a == (ju6 = (ju6) obj).f6051a && this.b == ju6.b && this.c == ju6.c && this.d == ju6.d && this.e == ju6.e && this.f == ju6.f && this.g == ju6.g && this.h == ju6.h && Intrinsics.areEqual(this.i, ju6.i) && Intrinsics.areEqual(this.j, ju6.j) && this.k == ju6.k && this.l == ju6.l && this.m == ju6.m) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = l65.a(this.h, u8b.a(this.g, l65.a(this.f, rd5.a(this.e, rd5.a(this.d, rd5.a(this.c, rd5.a(this.b, Boolean.hashCode(this.f6051a) * 31, 31), 31), 31), 31), 31), 31), 31);
        int hashCode = this.j.hashCode();
        int hashCode2 = this.k.hashCode();
        return Boolean.hashCode(this.m) + rd5.a(this.l, (hashCode2 + ((hashCode + ((this.i.hashCode() + a2) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EditorTrackUIConfig(isShowSourceAudioButton=");
        sb.append(this.f6051a);
        sb.append(", isShowSettingsCoverButton=");
        sb.append(this.b);
        sb.append(", isShowAddClipButton=");
        sb.append(this.c);
        sb.append(", isCanTrackPinch=");
        sb.append(this.d);
        sb.append(", isCanTrackDrag=");
        sb.append(this.e);
        sb.append(", displayMode=");
        sb.append(this.f);
        sb.append(", timelineDivision=");
        sb.append(this.g);
        sb.append(", trackLength=");
        sb.append(this.h);
        sb.append(", videoClipConfig=");
        sb.append(this.i);
        sb.append(", effectClipConfig=");
        sb.append(this.j);
        sb.append(", scene=");
        sb.append(this.k);
        sb.append(", isShowEffectTrack=");
        sb.append(this.l);
        sb.append(", isShowTrack=");
        return lg2.c(sb, this.m, ')');
    }

    public ju6(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, a aVar, a aVar2, EditorTrackScene editorTrackScene, boolean z6, int i) {
        boolean z7 = (i & 1) != 0 ? false : z;
        boolean z8 = (i & 2) != 0 ? false : z2;
        boolean z9 = (i & 4) != 0 ? false : z3;
        boolean z10 = (i & 8) != 0 ? false : z4;
        boolean z11 = (i & 16) != 0 ? false : z5;
        long j = (i & 64) != 0 ? 1000000 : 0;
        int i2 = (i & 128) != 0 ? ogj.g : 0;
        a aVar3 = (i & 256) != 0 ? new a(false, false, false, false, false, 0, false, null, AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES) : aVar;
        a aVar4 = (i & 512) != 0 ? new a(false, false, false, false, false, 0, false, null, AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES) : aVar2;
        EditorTrackScene editorTrackScene2 = (i & 1024) != 0 ? EditorTrackScene.NONE : editorTrackScene;
        boolean z12 = (i & 2048) != 0 ? false : z6;
        boolean z13 = (i & 4096) != 0;
        Intrinsics.checkNotNullParameter(aVar3, "videoClipConfig");
        Intrinsics.checkNotNullParameter(aVar4, "effectClipConfig");
        Intrinsics.checkNotNullParameter(editorTrackScene2, "scene");
        this.f6051a = z7;
        this.b = z8;
        this.c = z9;
        this.d = z10;
        this.e = z11;
        this.f = 0;
        this.g = j;
        this.h = i2;
        this.i = aVar3;
        this.j = aVar4;
        this.k = editorTrackScene2;
        this.l = z12;
        this.m = z13;
    }
}
