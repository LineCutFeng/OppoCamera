package com.oplus.gallery.cobox.systemdependencies.config;

import android.net.Uri;
import com.oplus.aiunit.vision.c21;
import com.oplus.aiunit.vision.rd5;
import com.oplus.gallery.cobox.systemdependencies.config.c;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tbl.exoplayer2.audio.OpusUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Configs.kt */
/* loaded from: classes8.dex */
public interface Configs {

    /* compiled from: Configs.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/config/Configs$AudioBitDepth;", "", "bitDepth", "", "(Ljava/lang/String;II)V", "getBitDepth", "()I", "BIT_DEPTH_16", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class AudioBitDepth extends Enum<AudioBitDepth> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AudioBitDepth[] $VALUES;
        public static final AudioBitDepth BIT_DEPTH_16 = new AudioBitDepth("BIT_DEPTH_16", 0, 16);
        private final int bitDepth;

        private static final /* synthetic */ AudioBitDepth[] $values() {
            return new AudioBitDepth[]{BIT_DEPTH_16};
        }

        static {
            AudioBitDepth[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private AudioBitDepth(String str, int i, int i2) {
            this.bitDepth = i2;
        }

        public static EnumEntries<AudioBitDepth> getEntries() {
            return $ENTRIES;
        }

        public static AudioBitDepth valueOf(String str) {
            return (AudioBitDepth) Enum.valueOf(AudioBitDepth.class, str);
        }

        public static AudioBitDepth[] values() {
            return (AudioBitDepth[]) $VALUES.clone();
        }

        public final int getBitDepth() {
            return this.bitDepth;
        }
    }

    /* compiled from: Configs.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/config/Configs$AudioChannelLayout;", "", GalleryOpenProvider.COLUMN_COUNT, "", "(Ljava/lang/String;II)V", "getCount", "()I", "CHANNEL_LAYOUT_STEREO", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class AudioChannelLayout extends Enum<AudioChannelLayout> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AudioChannelLayout[] $VALUES;
        public static final AudioChannelLayout CHANNEL_LAYOUT_STEREO = new AudioChannelLayout("CHANNEL_LAYOUT_STEREO", 0, 2);
        private final int count;

        private static final /* synthetic */ AudioChannelLayout[] $values() {
            return new AudioChannelLayout[]{CHANNEL_LAYOUT_STEREO};
        }

        static {
            AudioChannelLayout[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private AudioChannelLayout(String str, int i, int i2) {
            this.count = i2;
        }

        public static EnumEntries<AudioChannelLayout> getEntries() {
            return $ENTRIES;
        }

        public static AudioChannelLayout valueOf(String str) {
            return (AudioChannelLayout) Enum.valueOf(AudioChannelLayout.class, str);
        }

        public static AudioChannelLayout[] values() {
            return (AudioChannelLayout[]) $VALUES.clone();
        }

        public final int getCount() {
            return this.count;
        }
    }

    /* compiled from: Configs.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/config/Configs$AudioSampleRate;", "", "sampleRage", "", "(Ljava/lang/String;II)V", "getSampleRage", "()I", "SAMPLE_RATE_44100", "SAMPLE_RATE_48000", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class AudioSampleRate extends Enum<AudioSampleRate> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AudioSampleRate[] $VALUES;
        public static final AudioSampleRate SAMPLE_RATE_44100 = new AudioSampleRate("SAMPLE_RATE_44100", 0, 44100);
        public static final AudioSampleRate SAMPLE_RATE_48000 = new AudioSampleRate("SAMPLE_RATE_48000", 1, OpusUtil.SAMPLE_RATE);
        private final int sampleRage;

        private static final /* synthetic */ AudioSampleRate[] $values() {
            return new AudioSampleRate[]{SAMPLE_RATE_44100, SAMPLE_RATE_48000};
        }

        static {
            AudioSampleRate[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private AudioSampleRate(String str, int i, int i2) {
            this.sampleRage = i2;
        }

        public static EnumEntries<AudioSampleRate> getEntries() {
            return $ENTRIES;
        }

        public static AudioSampleRate valueOf(String str) {
            return (AudioSampleRate) Enum.valueOf(AudioSampleRate.class, str);
        }

        public static AudioSampleRate[] values() {
            return (AudioSampleRate[]) $VALUES.clone();
        }

        public final int getSampleRage() {
            return this.sampleRage;
        }
    }

    /* compiled from: Configs.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/config/Configs$MirrorState;", "", "(Ljava/lang/String;I)V", "NO_OP", "MIRRORED", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class MirrorState extends Enum<MirrorState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MirrorState[] $VALUES;
        public static final MirrorState NO_OP = new MirrorState("NO_OP", 0);
        public static final MirrorState MIRRORED = new MirrorState("MIRRORED", 1);

        private static final /* synthetic */ MirrorState[] $values() {
            return new MirrorState[]{NO_OP, MIRRORED};
        }

        static {
            MirrorState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private MirrorState(String str, int i) {
        }

        public static EnumEntries<MirrorState> getEntries() {
            return $ENTRIES;
        }

        public static MirrorState valueOf(String str) {
            return (MirrorState) Enum.valueOf(MirrorState.class, str);
        }

        public static MirrorState[] values() {
            return (MirrorState[]) $VALUES.clone();
        }
    }

    /* compiled from: Configs.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/config/Configs$MuteState;", "", "(Ljava/lang/String;I)V", "UNMUTED", "MUTED", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class MuteState extends Enum<MuteState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MuteState[] $VALUES;
        public static final MuteState UNMUTED = new MuteState("UNMUTED", 0);
        public static final MuteState MUTED = new MuteState("MUTED", 1);

        private static final /* synthetic */ MuteState[] $values() {
            return new MuteState[]{UNMUTED, MUTED};
        }

        static {
            MuteState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private MuteState(String str, int i) {
        }

        public static EnumEntries<MuteState> getEntries() {
            return $ENTRIES;
        }

        public static MuteState valueOf(String str) {
            return (MuteState) Enum.valueOf(MuteState.class, str);
        }

        public static MuteState[] values() {
            return (MuteState[]) $VALUES.clone();
        }
    }

    /* compiled from: Configs.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/config/Configs$PresentationView;", "", "(Ljava/lang/String;I)V", "DetailView", "OverallView", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class PresentationView extends Enum<PresentationView> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PresentationView[] $VALUES;
        public static final PresentationView DetailView = new PresentationView("DetailView", 0);
        public static final PresentationView OverallView = new PresentationView("OverallView", 1);

        private static final /* synthetic */ PresentationView[] $values() {
            return new PresentationView[]{DetailView, OverallView};
        }

        static {
            PresentationView[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private PresentationView(String str, int i) {
        }

        public static EnumEntries<PresentationView> getEntries() {
            return $ENTRIES;
        }

        public static PresentationView valueOf(String str) {
            return (PresentationView) Enum.valueOf(PresentationView.class, str);
        }

        public static PresentationView[] values() {
            return (PresentationView[]) $VALUES.clone();
        }
    }

    /* compiled from: Configs.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/config/Configs$SelectedState;", "", "(Ljava/lang/String;I)V", "SELECTED", "UNSELECTED", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class SelectedState extends Enum<SelectedState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SelectedState[] $VALUES;
        public static final SelectedState SELECTED = new SelectedState("SELECTED", 0);
        public static final SelectedState UNSELECTED = new SelectedState("UNSELECTED", 1);

        private static final /* synthetic */ SelectedState[] $values() {
            return new SelectedState[]{SELECTED, UNSELECTED};
        }

        static {
            SelectedState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private SelectedState(String str, int i) {
        }

        public static EnumEntries<SelectedState> getEntries() {
            return $ENTRIES;
        }

        public static SelectedState valueOf(String str) {
            return (SelectedState) Enum.valueOf(SelectedState.class, str);
        }

        public static SelectedState[] values() {
            return (SelectedState[]) $VALUES.clone();
        }
    }

    /* compiled from: Configs.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/config/Configs$WatermarkState;", "", "(Ljava/lang/String;I)V", "SHOWN", "HIDDEN", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class WatermarkState extends Enum<WatermarkState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ WatermarkState[] $VALUES;
        public static final WatermarkState SHOWN = new WatermarkState("SHOWN", 0);
        public static final WatermarkState HIDDEN = new WatermarkState("HIDDEN", 1);

        private static final /* synthetic */ WatermarkState[] $values() {
            return new WatermarkState[]{SHOWN, HIDDEN};
        }

        static {
            WatermarkState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private WatermarkState(String str, int i) {
        }

        public static EnumEntries<WatermarkState> getEntries() {
            return $ENTRIES;
        }

        public static WatermarkState valueOf(String str) {
            return (WatermarkState) Enum.valueOf(WatermarkState.class, str);
        }

        public static WatermarkState[] values() {
            return (WatermarkState[]) $VALUES.clone();
        }
    }

    /* compiled from: Configs.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/config/Configs$WorkflowMode;", "", "(Ljava/lang/String;I)V", "PREVIEW", "EXPORT", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class WorkflowMode extends Enum<WorkflowMode> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ WorkflowMode[] $VALUES;
        public static final WorkflowMode PREVIEW = new WorkflowMode("PREVIEW", 0);
        public static final WorkflowMode EXPORT = new WorkflowMode("EXPORT", 1);

        private static final /* synthetic */ WorkflowMode[] $values() {
            return new WorkflowMode[]{PREVIEW, EXPORT};
        }

        static {
            WorkflowMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private WorkflowMode(String str, int i) {
        }

        public static EnumEntries<WorkflowMode> getEntries() {
            return $ENTRIES;
        }

        public static WorkflowMode valueOf(String str) {
            return (WorkflowMode) Enum.valueOf(WorkflowMode.class, str);
        }

        public static WorkflowMode[] values() {
            return (WorkflowMode[]) $VALUES.clone();
        }
    }

    /* compiled from: Configs.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void c(int i);
    }

    /* compiled from: Configs.kt */
    /* loaded from: classes8.dex */
    public interface b {

        /* renamed from: a  reason: collision with root package name */
        public static final a f13784a = a.f13785a;

        /* compiled from: Configs.kt */
        /* loaded from: classes8.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ a f13785a = new a();
            public static final C0717b b = new C0717b(false, false, false, false, 15);
            public static final C0717b c = new C0717b(true, false, false, false, 14);
            public static final C0717b d = new C0717b(false, true, false, false, 13);
            public static final C0717b e = new C0717b(false, false, true, false, 11);
            public static final C0717b f = new C0717b(false, false, false, true, 7);
        }

        /* compiled from: Configs.kt */
        /* renamed from: com.oplus.gallery.cobox.systemdependencies.config.Configs$b$b  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0717b implements b {
            public final boolean b;
            public final boolean c;
            public final boolean d;
            public final boolean e;

            public C0717b() {
                this(false, false, false, false, 15);
            }

            @Override // com.oplus.gallery.cobox.systemdependencies.config.Configs.b
            public final boolean a() {
                return this.e;
            }

            @Override // com.oplus.gallery.cobox.systemdependencies.config.Configs.b
            public final boolean b() {
                return this.d;
            }

            @Override // com.oplus.gallery.cobox.systemdependencies.config.Configs.b
            public final boolean c() {
                return this.b;
            }

            @Override // com.oplus.gallery.cobox.systemdependencies.config.Configs.b
            public final boolean d() {
                return this.c;
            }

            public final C0717b e(C0717b bVar) {
                Intrinsics.checkNotNullParameter(bVar, "other");
                return new C0717b(this.b | bVar.b, this.c | bVar.c, this.d | bVar.d, this.e | bVar.e);
            }

            public final boolean equals(Object obj) {
                C0717b bVar;
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C0717b) && this.b == (bVar = (C0717b) obj).b && this.c == bVar.c && this.d == bVar.d && this.e == bVar.e) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Boolean.hashCode(this.e) + rd5.a(this.d, rd5.a(this.c, Boolean.hashCode(this.b) * 31, 31), 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("PopoutStateImpl(left=");
                sb.append(this.b);
                sb.append(", top=");
                sb.append(this.c);
                sb.append(", right=");
                sb.append(this.d);
                sb.append(", bottom=");
                return c21.b(sb, this.e, ")");
            }

            public C0717b(boolean z, boolean z2, boolean z3, boolean z4) {
                this.b = z;
                this.c = z2;
                this.d = z3;
                this.e = z4;
            }

            public /* synthetic */ C0717b(boolean z, boolean z2, boolean z3, boolean z4, int i) {
                this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4);
            }
        }

        boolean a();

        boolean b();

        boolean c();

        boolean d();
    }

    /* compiled from: Configs.kt */
    /* loaded from: classes8.dex */
    public interface c {
        List<Uri> b();
    }

    c.o N0();

    c.t e();

    c.g h();

    c.r o0();

    c.h x0();
}
