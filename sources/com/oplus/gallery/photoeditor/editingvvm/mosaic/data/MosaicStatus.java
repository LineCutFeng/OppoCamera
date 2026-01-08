package com.oplus.gallery.photoeditor.editingvvm.mosaic.data;

import android.graphics.Bitmap;
import android.util.Size;
import androidx.annotation.FloatRange;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.tue;
import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import com.oplus.tbluniformeditor.plugins.adjustment.data.Const;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MosaicStatus.kt */
/* loaded from: classes10.dex */
public interface MosaicStatus {

    /* compiled from: MosaicStatus.kt */
    /* loaded from: classes10.dex */
    public static final class AutoMosaicPaintedStatus implements MosaicStatus {

        /* renamed from: a  reason: collision with root package name */
        public final Trigger f14830a;
        public final BrushStyle b;
        public final Set<b> c;

        /* compiled from: MosaicStatus.kt */
        /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/mosaic/data/MosaicStatus$AutoMosaicPaintedStatus$Trigger;", "", "(Ljava/lang/String;I)V", "TouchRegion", "PrivacyMosaic", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes10.dex */
        public static final class Trigger extends Enum<Trigger> {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ Trigger[] $VALUES;
            public static final Trigger TouchRegion = new Trigger("TouchRegion", 0);
            public static final Trigger PrivacyMosaic = new Trigger("PrivacyMosaic", 1);

            private static final /* synthetic */ Trigger[] $values() {
                return new Trigger[]{TouchRegion, PrivacyMosaic};
            }

            static {
                Trigger[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private Trigger(String str, int i) {
            }

            public static EnumEntries<Trigger> getEntries() {
                return $ENTRIES;
            }

            public static Trigger valueOf(String str) {
                return (Trigger) Enum.valueOf(Trigger.class, str);
            }

            public static Trigger[] values() {
                return (Trigger[]) $VALUES.clone();
            }
        }

        public AutoMosaicPaintedStatus(Trigger trigger, BrushStyle brushStyle, Set<b> set) {
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            Intrinsics.checkNotNullParameter(brushStyle, TtmlNode.TAG_STYLE);
            Intrinsics.checkNotNullParameter(set, "regions");
            this.f14830a = trigger;
            this.b = brushStyle;
            this.c = set;
        }

        public final boolean equals(Object obj) {
            AutoMosaicPaintedStatus autoMosaicPaintedStatus;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof AutoMosaicPaintedStatus) && this.f14830a == (autoMosaicPaintedStatus = (AutoMosaicPaintedStatus) obj).f14830a && this.b == autoMosaicPaintedStatus.b && Intrinsics.areEqual(this.c, autoMosaicPaintedStatus.c)) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus
        public final String getStatusName() {
            return "AutoMosaicPaintedStatus";
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return this.c.hashCode() + ((hashCode + (this.f14830a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "AutoMosaicPaintedStatus(trigger=" + this.f14830a + ", style=" + this.b + ", regions=" + this.c + ')';
        }
    }

    /* compiled from: MosaicStatus.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u0004XD¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007j\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/mosaic/data/MosaicStatus$BrushStyle;", "", "Lcom/oplus/gallery/photoeditor/editingvvm/mosaic/data/MosaicStatus;", "pattern", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getPattern", "()Ljava/lang/String;", "setPattern", "(Ljava/lang/String;)V", "statusName", "getStatusName", "Pixel", "Blur", "Dot", "Burnished", "PolkaDot", "Camouflage", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class BrushStyle extends Enum<BrushStyle> implements MosaicStatus {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BrushStyle[] $VALUES;
        private String pattern;
        private final String statusName = "BrushStyle";
        public static final BrushStyle Pixel = new BrushStyle("Pixel", 0, "mosaic");
        public static final BrushStyle Blur = new BrushStyle("Blur", 1, "blur");
        public static final BrushStyle Dot = new BrushStyle("Dot", 2, "dot");
        public static final BrushStyle Burnished = new BrushStyle("Burnished", 3, "stroke_3");
        public static final BrushStyle PolkaDot = new BrushStyle("PolkaDot", 4, "polka_dot");
        public static final BrushStyle Camouflage = new BrushStyle("Camouflage", 5, "camouflage");

        private static final /* synthetic */ BrushStyle[] $values() {
            return new BrushStyle[]{Pixel, Blur, Dot, Burnished, PolkaDot, Camouflage};
        }

        static {
            BrushStyle[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private BrushStyle(String str, int i, String str2) {
            this.pattern = str2;
        }

        public static EnumEntries<BrushStyle> getEntries() {
            return $ENTRIES;
        }

        public static BrushStyle valueOf(String str) {
            return (BrushStyle) Enum.valueOf(BrushStyle.class, str);
        }

        public static BrushStyle[] values() {
            return (BrushStyle[]) $VALUES.clone();
        }

        public final String getPattern() {
            return this.pattern;
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus
        public String getStatusName() {
            return this.statusName;
        }

        public final void setPattern(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.pattern = str;
        }
    }

    /* compiled from: MosaicStatus.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\tXD¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/mosaic/data/MosaicStatus$OperationMode;", "", "Lcom/oplus/gallery/photoeditor/editingvvm/mosaic/data/MosaicStatus;", "(Ljava/lang/String;I)V", "isAutoMode", "", "()Z", "isManualMode", "statusName", "", "getStatusName", "()Ljava/lang/String;", "Manual", Const.NVE_INDEX_FX_AUTO, "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class OperationMode extends Enum<OperationMode> implements MosaicStatus {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ OperationMode[] $VALUES;
        private final String statusName = "OperationMode";
        public static final OperationMode Manual = new OperationMode("Manual", 0);
        public static final OperationMode Auto = new OperationMode(Const.NVE_INDEX_FX_AUTO, 1);

        private static final /* synthetic */ OperationMode[] $values() {
            return new OperationMode[]{Manual, Auto};
        }

        static {
            OperationMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private OperationMode(String str, int i) {
        }

        public static EnumEntries<OperationMode> getEntries() {
            return $ENTRIES;
        }

        public static OperationMode valueOf(String str) {
            return (OperationMode) Enum.valueOf(OperationMode.class, str);
        }

        public static OperationMode[] values() {
            return (OperationMode[]) $VALUES.clone();
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus
        public String getStatusName() {
            return this.statusName;
        }

        public final boolean isAutoMode() {
            if (this == Auto) {
                return true;
            }
            return false;
        }

        public final boolean isManualMode() {
            if (this == Manual) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: MosaicStatus.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\tXD¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/mosaic/data/MosaicStatus$PrivacyMosaic;", "", "Lcom/oplus/gallery/photoeditor/editingvvm/mosaic/data/MosaicStatus;", "(Ljava/lang/String;I)V", "isSupported", "", "()Z", "isUsing", "statusName", "", "getStatusName", "()Ljava/lang/String;", "NotSupport", "InUsing", "Unused", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class PrivacyMosaic extends Enum<PrivacyMosaic> implements MosaicStatus {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ PrivacyMosaic[] $VALUES;
        private final String statusName = "PrivacyMosaic";
        public static final PrivacyMosaic NotSupport = new PrivacyMosaic("NotSupport", 0);
        public static final PrivacyMosaic InUsing = new PrivacyMosaic("InUsing", 1);
        public static final PrivacyMosaic Unused = new PrivacyMosaic("Unused", 2);

        private static final /* synthetic */ PrivacyMosaic[] $values() {
            return new PrivacyMosaic[]{NotSupport, InUsing, Unused};
        }

        static {
            PrivacyMosaic[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private PrivacyMosaic(String str, int i) {
        }

        public static EnumEntries<PrivacyMosaic> getEntries() {
            return $ENTRIES;
        }

        public static PrivacyMosaic valueOf(String str) {
            return (PrivacyMosaic) Enum.valueOf(PrivacyMosaic.class, str);
        }

        public static PrivacyMosaic[] values() {
            return (PrivacyMosaic[]) $VALUES.clone();
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus
        public String getStatusName() {
            return this.statusName;
        }

        public final boolean isSupported() {
            if (this != NotSupport) {
                return true;
            }
            return false;
        }

        public final boolean isUsing() {
            if (this == InUsing) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: MosaicStatus.kt */
    /* loaded from: classes10.dex */
    public interface SensitiveDetection extends MosaicStatus {

        /* compiled from: MosaicStatus.kt */
        /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/mosaic/data/MosaicStatus$SensitiveDetection$NotSupport;", "", "Lcom/oplus/gallery/photoeditor/editingvvm/mosaic/data/MosaicStatus$SensitiveDetection;", "(Ljava/lang/String;I)V", "UnsupportedDevice", "DetectorError", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes10.dex */
        public static final class NotSupport extends Enum<NotSupport> implements SensitiveDetection {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ NotSupport[] $VALUES;
            public static final NotSupport UnsupportedDevice = new NotSupport("UnsupportedDevice", 0);
            public static final NotSupport DetectorError = new NotSupport("DetectorError", 1);

            private static final /* synthetic */ NotSupport[] $values() {
                return new NotSupport[]{UnsupportedDevice, DetectorError};
            }

            static {
                NotSupport[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private NotSupport(String str, int i) {
            }

            public static EnumEntries<NotSupport> getEntries() {
                return $ENTRIES;
            }

            public static NotSupport valueOf(String str) {
                return (NotSupport) Enum.valueOf(NotSupport.class, str);
            }

            public static NotSupport[] values() {
                return (NotSupport[]) $VALUES.clone();
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public boolean getNeedDetect() {
                return a.a(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public boolean getNeedDownload() {
                return a.b(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus
            public String getStatusName() {
                return "SensitiveDetection";
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public boolean isDetecting() {
                return a.c(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public boolean isDownloading() {
                return this instanceof c;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public boolean isInstalling() {
                return a.d(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public boolean isInvalidContent() {
                return a.e(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public boolean isNotSensitive() {
                return a.f(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public boolean isSensitive() {
                return this instanceof i;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public boolean isSupport() {
                return false;
            }
        }

        /* compiled from: MosaicStatus.kt */
        /* loaded from: classes10.dex */
        public static final class a {
            public static boolean a(SensitiveDetection sensitiveDetection) {
                return Intrinsics.areEqual(sensitiveDetection, f.f14835a);
            }

            public static boolean b(SensitiveDetection sensitiveDetection) {
                return Intrinsics.areEqual(sensitiveDetection, g.f14836a);
            }

            public static boolean c(SensitiveDetection sensitiveDetection) {
                return Intrinsics.areEqual(sensitiveDetection, b.f14831a);
            }

            public static boolean d(SensitiveDetection sensitiveDetection) {
                return Intrinsics.areEqual(sensitiveDetection, d.f14833a);
            }

            public static boolean e(SensitiveDetection sensitiveDetection) {
                return Intrinsics.areEqual(sensitiveDetection, e.f14834a);
            }

            public static boolean f(SensitiveDetection sensitiveDetection) {
                return Intrinsics.areEqual(sensitiveDetection, h.f14837a);
            }
        }

        /* compiled from: MosaicStatus.kt */
        /* loaded from: classes10.dex */
        public static final class b implements SensitiveDetection {

            /* renamed from: a  reason: collision with root package name */
            public static final b f14831a = new b();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return true;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean getNeedDetect() {
                return a.a(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean getNeedDownload() {
                return a.b(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus
            public final String getStatusName() {
                return "SensitiveDetection";
            }

            public final int hashCode() {
                return 878198166;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isDetecting() {
                return a.c(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isDownloading() {
                return this instanceof c;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isInstalling() {
                return a.d(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isInvalidContent() {
                return a.e(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isNotSensitive() {
                return a.f(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isSensitive() {
                return this instanceof i;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isSupport() {
                return !(this instanceof NotSupport);
            }

            public final String toString() {
                return "Detecting";
            }
        }

        /* compiled from: MosaicStatus.kt */
        /* loaded from: classes10.dex */
        public static final class c implements SensitiveDetection {

            /* renamed from: a  reason: collision with root package name */
            public final float f14832a;

            public c(@FloatRange(from = 0.0d, to = 1.0d) float f) {
                this.f14832a = f;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof c) && Float.compare(this.f14832a, ((c) obj).f14832a) == 0) {
                    return true;
                }
                return false;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean getNeedDetect() {
                return a.a(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean getNeedDownload() {
                return a.b(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus
            public final String getStatusName() {
                return "SensitiveDetection";
            }

            public final int hashCode() {
                return Float.hashCode(this.f14832a);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isDetecting() {
                return a.c(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isDownloading() {
                return true;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isInstalling() {
                return a.d(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isInvalidContent() {
                return a.e(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isNotSensitive() {
                return a.f(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isSensitive() {
                return this instanceof i;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isSupport() {
                return !(this instanceof NotSupport);
            }

            public final String toString() {
                return tue.b(new StringBuilder("Downloading(progress="), this.f14832a, ')');
            }
        }

        /* compiled from: MosaicStatus.kt */
        /* loaded from: classes10.dex */
        public static final class d implements SensitiveDetection {

            /* renamed from: a  reason: collision with root package name */
            public static final d f14833a = new d();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return true;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean getNeedDetect() {
                return a.a(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean getNeedDownload() {
                return a.b(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus
            public final String getStatusName() {
                return "SensitiveDetection";
            }

            public final int hashCode() {
                return 4832272;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isDetecting() {
                return a.c(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isDownloading() {
                return this instanceof c;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isInstalling() {
                return a.d(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isInvalidContent() {
                return a.e(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isNotSensitive() {
                return a.f(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isSensitive() {
                return this instanceof i;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isSupport() {
                return !(this instanceof NotSupport);
            }

            public final String toString() {
                return "Installing";
            }
        }

        /* compiled from: MosaicStatus.kt */
        /* loaded from: classes10.dex */
        public static final class e implements SensitiveDetection {

            /* renamed from: a  reason: collision with root package name */
            public static final e f14834a = new e();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof e)) {
                    return false;
                }
                e eVar = (e) obj;
                return true;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean getNeedDetect() {
                return a.a(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean getNeedDownload() {
                return a.b(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus
            public final String getStatusName() {
                return "SensitiveDetection";
            }

            public final int hashCode() {
                return -1015349845;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isDetecting() {
                return a.c(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isDownloading() {
                return this instanceof c;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isInstalling() {
                return a.d(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isInvalidContent() {
                return a.e(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isNotSensitive() {
                return a.f(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isSensitive() {
                return this instanceof i;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isSupport() {
                return !(this instanceof NotSupport);
            }

            public final String toString() {
                return "InvalidContent";
            }
        }

        /* compiled from: MosaicStatus.kt */
        /* loaded from: classes10.dex */
        public static final class f implements SensitiveDetection {

            /* renamed from: a  reason: collision with root package name */
            public static final f f14835a = new f();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof f)) {
                    return false;
                }
                f fVar = (f) obj;
                return true;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean getNeedDetect() {
                return a.a(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean getNeedDownload() {
                return a.b(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus
            public final String getStatusName() {
                return "SensitiveDetection";
            }

            public final int hashCode() {
                return 1623279234;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isDetecting() {
                return a.c(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isDownloading() {
                return this instanceof c;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isInstalling() {
                return a.d(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isInvalidContent() {
                return a.e(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isNotSensitive() {
                return a.f(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isSensitive() {
                return this instanceof i;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isSupport() {
                return !(this instanceof NotSupport);
            }

            public final String toString() {
                return "NeedDetect";
            }
        }

        /* compiled from: MosaicStatus.kt */
        /* loaded from: classes10.dex */
        public static final class g implements SensitiveDetection {

            /* renamed from: a  reason: collision with root package name */
            public static final g f14836a = new g();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof g)) {
                    return false;
                }
                g gVar = (g) obj;
                return true;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean getNeedDetect() {
                return a.a(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean getNeedDownload() {
                return a.b(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus
            public final String getStatusName() {
                return "SensitiveDetection";
            }

            public final int hashCode() {
                return 1277783207;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isDetecting() {
                return a.c(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isDownloading() {
                return this instanceof c;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isInstalling() {
                return a.d(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isInvalidContent() {
                return a.e(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isNotSensitive() {
                return a.f(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isSensitive() {
                return this instanceof i;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isSupport() {
                return !(this instanceof NotSupport);
            }

            public final String toString() {
                return "NeedDownload";
            }
        }

        /* compiled from: MosaicStatus.kt */
        /* loaded from: classes10.dex */
        public static final class h implements SensitiveDetection {

            /* renamed from: a  reason: collision with root package name */
            public static final h f14837a = new h();

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof h)) {
                    return false;
                }
                h hVar = (h) obj;
                return true;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean getNeedDetect() {
                return a.a(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean getNeedDownload() {
                return a.b(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus
            public final String getStatusName() {
                return "SensitiveDetection";
            }

            public final int hashCode() {
                return -1125847444;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isDetecting() {
                return a.c(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isDownloading() {
                return this instanceof c;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isInstalling() {
                return a.d(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isInvalidContent() {
                return a.e(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isNotSensitive() {
                return a.f(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isSensitive() {
                return this instanceof i;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isSupport() {
                return !(this instanceof NotSupport);
            }

            public final String toString() {
                return "NotSensitive";
            }
        }

        /* compiled from: MosaicStatus.kt */
        /* loaded from: classes10.dex */
        public static final class i implements SensitiveDetection {
            public static final i e = new i(0);

            /* renamed from: a  reason: collision with root package name */
            public final Bitmap f14838a;
            public final Set<b> b;
            public final Set<b> c;
            public final Lazy d;

            /* compiled from: MosaicStatus.kt */
            /* loaded from: classes10.dex */
            public static final class a extends Lambda implements Function0<Set<? extends b>> {
                final /* synthetic */ i this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(i iVar) {
                    super(0);
                    this.this$0 = iVar;
                }

                /* Return type fixed from 'java.util.Set<com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus$b>' to match base method */
                @Override // kotlin.jvm.functions.Function0
                public final Set<? extends b> invoke() {
                    i iVar = this.this$0;
                    return SetsKt.plus((Set) iVar.b, (Iterable) iVar.c);
                }
            }

            public i() {
                this(0);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof i)) {
                    return false;
                }
                i iVar = (i) obj;
                if (Intrinsics.areEqual(this.f14838a, iVar.f14838a) && Intrinsics.areEqual(this.b, iVar.b) && Intrinsics.areEqual(this.c, iVar.c)) {
                    return true;
                }
                return false;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean getNeedDetect() {
                return a.a(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean getNeedDownload() {
                return a.b(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus
            public final String getStatusName() {
                return "SensitiveDetection";
            }

            public final int hashCode() {
                int i;
                Bitmap bitmap = this.f14838a;
                if (bitmap == null) {
                    i = 0;
                } else {
                    i = bitmap.hashCode();
                }
                int hashCode = this.b.hashCode();
                return this.c.hashCode() + ((hashCode + (i * 31)) * 31);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isDetecting() {
                return a.c(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isDownloading() {
                return this instanceof c;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isInstalling() {
                return a.d(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isInvalidContent() {
                return a.e(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isNotSensitive() {
                return a.f(this);
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isSensitive() {
                return true;
            }

            @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.SensitiveDetection
            public final boolean isSupport() {
                return !(this instanceof NotSupport);
            }

            public final String toString() {
                return "Sensitive(preview=" + this.f14838a + ", default=" + this.b + ", options=" + this.c + ')';
            }

            public i(Bitmap bitmap, Set<b> set, Set<b> set2) {
                Intrinsics.checkNotNullParameter(set, "default");
                Intrinsics.checkNotNullParameter(set2, "options");
                this.f14838a = bitmap;
                this.b = set;
                this.c = set2;
                this.d = LazyKt.lazy(new a(this));
            }

            public /* synthetic */ i(int i) {
                this(null, SetsKt.emptySet(), SetsKt.emptySet());
            }
        }

        boolean getNeedDetect();

        boolean getNeedDownload();

        boolean isDetecting();

        boolean isDownloading();

        boolean isInstalling();

        boolean isInvalidContent();

        boolean isNotSensitive();

        boolean isSensitive();

        boolean isSupport();
    }

    /* compiled from: MosaicStatus.kt */
    /* loaded from: classes10.dex */
    public static final class a implements MosaicStatus {
        public static final a c = new a(MapsKt.emptyMap());

        /* renamed from: a  reason: collision with root package name */
        public final Map<OperationMode, List<sl6>> f14839a;
        public final String b = "BrushStyles";

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.Map<com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus$OperationMode, ? extends java.util.List<? extends com.oplus.aiunit.vision.sl6>> */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Map<OperationMode, ? extends List<? extends sl6>> map) {
            Intrinsics.checkNotNullParameter(map, "styles");
            this.f14839a = map;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.areEqual(this.f14839a, ((a) obj).f14839a)) {
                return true;
            }
            return false;
        }

        @Override // com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus
        public final String getStatusName() {
            return this.b;
        }

        public final int hashCode() {
            return this.f14839a.hashCode();
        }

        public final String toString() {
            return q15.b(new StringBuilder("BrushStyles(styles="), this.f14839a, ')');
        }
    }

    /* compiled from: MosaicStatus.kt */
    /* loaded from: classes10.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final Size f14840a;
        public final float[] b;

        public b(Size size, float[] fArr) {
            Intrinsics.checkNotNullParameter(size, "originSize");
            Intrinsics.checkNotNullParameter(fArr, "polygon");
            this.f14840a = size;
            this.b = fArr;
        }

        public final boolean equals(Object obj) {
            Class<?> cls;
            if (this == obj) {
                return true;
            }
            if (obj != null) {
                cls = obj.getClass();
            } else {
                cls = null;
            }
            if (!Intrinsics.areEqual(b.class, cls)) {
                return false;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus.RegionData");
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f14840a, bVar.f14840a) && Arrays.equals(this.b, bVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(this.b) + (this.f14840a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RegionData(originSize=");
            sb.append(this.f14840a);
            sb.append(", polygon=");
            String arrays = Arrays.toString(this.b);
            Intrinsics.checkNotNullExpressionValue(arrays, "toString(...)");
            sb.append(arrays);
            sb.append(')');
            return sb.toString();
        }
    }

    String getStatusName();
}
