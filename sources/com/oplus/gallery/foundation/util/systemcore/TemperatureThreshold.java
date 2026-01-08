package com.oplus.gallery.foundation.util.systemcore;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: TemperatureUtil.kt */
/* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000e\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/oplus/gallery/foundation/util/systemcore/TemperatureThreshold;", "", "temp", "", "(Ljava/lang/String;IF)V", "getTemp", "()F", "TEMPERATURE_ALLOW_START_LEVEL", "TEMPERATURE_ALLOW_CONTINUE_LEVEL", "TEMPERATURE_ALLOW_START_DEEP_SLEEPING_LEVEL", "TEMPERATURE_ALLOW_CONTINUE_DEEP_SLEEPING_LEVEL", "TEMPERATURE_ALLOW_START_TOP_LEVEL_LEVEL", "TEMPERATURE_ALLOW_CONTINUE_ON_TOP_LEVEL", "TEMPERATURE_ALLOW_GEO_LEVEL", "TEMPERATE_ALLOW_SYNC_DMP_LEVEL", "MAX_TEMPERATURE_ALLOWED_FOR_LNS_LEVEL", "MAX_TEMPERATURE_ALLOWED_FOR_GP_LEVEL", "libutil_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class TemperatureThreshold extends Enum<TemperatureThreshold> {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TemperatureThreshold[] $VALUES;
    private final float temp;
    public static final TemperatureThreshold TEMPERATURE_ALLOW_START_LEVEL = new TemperatureThreshold("TEMPERATURE_ALLOW_START_LEVEL", 0, 37.0f);
    public static final TemperatureThreshold TEMPERATURE_ALLOW_CONTINUE_LEVEL = new TemperatureThreshold("TEMPERATURE_ALLOW_CONTINUE_LEVEL", 1, 38.0f);
    public static final TemperatureThreshold TEMPERATURE_ALLOW_START_DEEP_SLEEPING_LEVEL = new TemperatureThreshold("TEMPERATURE_ALLOW_START_DEEP_SLEEPING_LEVEL", 2, 41.0f);
    public static final TemperatureThreshold TEMPERATURE_ALLOW_CONTINUE_DEEP_SLEEPING_LEVEL = new TemperatureThreshold("TEMPERATURE_ALLOW_CONTINUE_DEEP_SLEEPING_LEVEL", 3, 42.0f);
    public static final TemperatureThreshold TEMPERATURE_ALLOW_START_TOP_LEVEL_LEVEL = new TemperatureThreshold("TEMPERATURE_ALLOW_START_TOP_LEVEL_LEVEL", 4, 40.0f);
    public static final TemperatureThreshold TEMPERATURE_ALLOW_CONTINUE_ON_TOP_LEVEL = new TemperatureThreshold("TEMPERATURE_ALLOW_CONTINUE_ON_TOP_LEVEL", 5, 41.0f);
    public static final TemperatureThreshold TEMPERATURE_ALLOW_GEO_LEVEL = new TemperatureThreshold("TEMPERATURE_ALLOW_GEO_LEVEL", 6, 50.0f);
    public static final TemperatureThreshold TEMPERATE_ALLOW_SYNC_DMP_LEVEL = new TemperatureThreshold("TEMPERATE_ALLOW_SYNC_DMP_LEVEL", 7, 38.0f);
    public static final TemperatureThreshold MAX_TEMPERATURE_ALLOWED_FOR_LNS_LEVEL = new TemperatureThreshold("MAX_TEMPERATURE_ALLOWED_FOR_LNS_LEVEL", 8, 47.0f);
    public static final TemperatureThreshold MAX_TEMPERATURE_ALLOWED_FOR_GP_LEVEL = new TemperatureThreshold("MAX_TEMPERATURE_ALLOWED_FOR_GP_LEVEL", 9, 47.0f);

    private static final /* synthetic */ TemperatureThreshold[] $values() {
        return new TemperatureThreshold[]{TEMPERATURE_ALLOW_START_LEVEL, TEMPERATURE_ALLOW_CONTINUE_LEVEL, TEMPERATURE_ALLOW_START_DEEP_SLEEPING_LEVEL, TEMPERATURE_ALLOW_CONTINUE_DEEP_SLEEPING_LEVEL, TEMPERATURE_ALLOW_START_TOP_LEVEL_LEVEL, TEMPERATURE_ALLOW_CONTINUE_ON_TOP_LEVEL, TEMPERATURE_ALLOW_GEO_LEVEL, TEMPERATE_ALLOW_SYNC_DMP_LEVEL, MAX_TEMPERATURE_ALLOWED_FOR_LNS_LEVEL, MAX_TEMPERATURE_ALLOWED_FOR_GP_LEVEL};
    }

    static {
        TemperatureThreshold[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private TemperatureThreshold(String str, int i, float f) {
        this.temp = f;
    }

    public static EnumEntries<TemperatureThreshold> getEntries() {
        return $ENTRIES;
    }

    public static TemperatureThreshold valueOf(String str) {
        return (TemperatureThreshold) Enum.valueOf(TemperatureThreshold.class, str);
    }

    public static TemperatureThreshold[] values() {
        return (TemperatureThreshold[]) $VALUES.clone();
    }

    public final float getTemp() {
        return this.temp;
    }
}
