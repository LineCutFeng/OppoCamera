package com.oplus.gallery.basebiz.olive.util;

import com.meicam.sdk.NvsStreamingContext;
import com.oplus.aiunit.vision.kg8;
import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: OliveSaveSpec.kt */
/* loaded from: classes8.dex */
public final class OliveSaveSpec {

    /* compiled from: OliveSaveSpec.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B'\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\tj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/oplus/gallery/basebiz/olive/util/OliveSaveSpec$MeicamBitrateLevel;", "", "value", "", "width", "height", NvsStreamingContext.COMPILE_FPS, "(Ljava/lang/String;IIIII)V", "getFps", "()I", "getHeight", "getValue", "getWidth", "HIGH", "MIDDLE", "LOW", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class MeicamBitrateLevel extends Enum<MeicamBitrateLevel> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MeicamBitrateLevel[] $VALUES;
        private final int fps;
        private final int height;
        private final int value;
        private final int width;
        public static final MeicamBitrateLevel HIGH = new MeicamBitrateLevel("HIGH", 0, 6000000, VideoUtils.VIDEO_RESOLUTION_1280, 720, 30);
        public static final MeicamBitrateLevel MIDDLE = new MeicamBitrateLevel("MIDDLE", 1, 1500000, 853, 480, 30);
        public static final MeicamBitrateLevel LOW = new MeicamBitrateLevel("LOW", 2, 1000000, 853, 480, 30);

        private static final /* synthetic */ MeicamBitrateLevel[] $values() {
            return new MeicamBitrateLevel[]{HIGH, MIDDLE, LOW};
        }

        static {
            MeicamBitrateLevel[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private MeicamBitrateLevel(String str, int i, int i2, int i3, int i4, int i5) {
            this.value = i2;
            this.width = i3;
            this.height = i4;
            this.fps = i5;
        }

        public static EnumEntries<MeicamBitrateLevel> getEntries() {
            return $ENTRIES;
        }

        public static MeicamBitrateLevel valueOf(String str) {
            return (MeicamBitrateLevel) Enum.valueOf(MeicamBitrateLevel.class, str);
        }

        public static MeicamBitrateLevel[] values() {
            return (MeicamBitrateLevel[]) $VALUES.clone();
        }

        public final int getFps() {
            return this.fps;
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getValue() {
            return this.value;
        }

        public final int getWidth() {
            return this.width;
        }
    }

    /* compiled from: OliveSaveSpec.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ double $bitrate;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(double d) {
            super(0);
            this.$bitrate = d;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "calcVideoBitrate, bitrate:" + this.$bitrate;
        }
    }

    @JvmStatic
    public static final double a(double d, double d2, float f, MeicamBitrateLevel meicamBitrateLevel) {
        Intrinsics.checkNotNullParameter(meicamBitrateLevel, "bitrateLevel");
        double fps = (((d * d2) * ((double) f)) / ((double) (meicamBitrateLevel.getFps() * (meicamBitrateLevel.getHeight() * meicamBitrateLevel.getWidth())))) * ((double) meicamBitrateLevel.getValue());
        kg8.c("OliveSaveSpec", 3, new a(fps));
        return fps;
    }
}
