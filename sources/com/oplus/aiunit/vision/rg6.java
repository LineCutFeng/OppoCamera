package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.video.business.track.config.AddClipStrategy;
import com.oplus.gallery.videoeditorpage.video.business.track.config.AlignmentStrategy;
import com.oplus.gallery.videoeditorpage.video.business.track.config.EditorTrackScene;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorEffectTrackConfig.kt */
/* loaded from: classes11.dex */
public final class rg6 {

    /* renamed from: a  reason: collision with root package name */
    public final AlignmentStrategy f9466a;
    public final boolean b;
    public final AddClipStrategy c;
    public final boolean d;

    /* compiled from: EditorEffectTrackConfig.kt */
    /* loaded from: classes11.dex */
    public static final class a {

        /* compiled from: EditorEffectTrackConfig.kt */
        /* renamed from: com.oplus.aiunit.vision.rg6$a$a  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public /* synthetic */ class C0434a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f9467a;

            static {
                int[] iArr = new int[EditorTrackScene.values().length];
                try {
                    iArr[EditorTrackScene.TRIM.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EditorTrackScene.ADJUST.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EditorTrackScene.FILTER.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EditorTrackScene.MUSIC.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EditorTrackScene.COVER.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[EditorTrackScene.CAPTION.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                f9467a = iArr;
            }
        }

        @JvmStatic
        public static rg6 a(EditorTrackScene editorTrackScene) {
            Intrinsics.checkNotNullParameter(editorTrackScene, "trackScene");
            switch (C0434a.f9467a[editorTrackScene.ordinal()]) {
                case 1:
                    return new rg6(null, false, null, true, 7);
                case 2:
                case 3:
                    return new rg6(null, false, null, false, 15);
                case 4:
                case 5:
                case 6:
                    return new rg6(AlignmentStrategy.ALIGN_FIXED_LENGTH, true, AddClipStrategy.ADD_CLIP_AT_END_ONLY, false, 8);
                default:
                    return new rg6(null, false, null, false, 15);
            }
        }
    }

    public rg6() {
        this(null, false, null, false, 15);
    }

    public final boolean equals(Object obj) {
        rg6 rg6;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof rg6) && this.f9466a == (rg6 = (rg6) obj).f9466a && this.b == rg6.b && this.c == rg6.c && this.d == rg6.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = rd5.a(this.b, this.f9466a.hashCode() * 31, 31);
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + a2) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EditorEffectTrackConfig(alignmentStrategy=");
        sb.append(this.f9466a);
        sb.append(", isStartWithMiddleLine=");
        sb.append(this.b);
        sb.append(", addClipStrategy=");
        sb.append(this.c);
        sb.append(", isMultiEffectTrack=");
        return lg2.c(sb, this.d, ')');
    }

    public rg6(AlignmentStrategy alignmentStrategy, boolean z, AddClipStrategy addClipStrategy, boolean z2, int i) {
        alignmentStrategy = (i & 1) != 0 ? AlignmentStrategy.ALIGN_CLIP : alignmentStrategy;
        z = (i & 2) != 0 ? false : z;
        addClipStrategy = (i & 4) != 0 ? AddClipStrategy.ADD_CLIP_AT_END_THEN_START : addClipStrategy;
        z2 = (i & 8) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(alignmentStrategy, "alignmentStrategy");
        Intrinsics.checkNotNullParameter(addClipStrategy, "addClipStrategy");
        this.f9466a = alignmentStrategy;
        this.b = z;
        this.c = addClipStrategy;
        this.d = z2;
    }
}
