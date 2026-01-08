package com.heytap.addon.os;

import com.heytap.addon.utils.VersionUtils;
import com.oplus.os.WaveformEffect;
import com.oppo.os.WaveformEffect;

/* loaded from: classes6.dex */
public class WaveformEffect {
    public static int EFFECT_CUSTOMIZED_THREE_DIMENSION_TOUCH;
    public static int EFFECT_MODERATE_SHORT_VIBRATE_ONCE;
    public static int EFFECT_NOTIFICATION_HEARTBEAT;
    public static int EFFECT_NOTIFICATION_RAPID;
    public static int EFFECT_NOTIFICATION_REMIND;
    public static int EFFECT_NOTIFICATION_STREAK;
    public static int EFFECT_NOTIFICATION_SYMPHONIC;
    public static int EFFECT_RINGTONE_NOVIBRATE;
    public static int EFFECT_VIBRATE_WITH_RINGTONE;
    public static int EFFECT_WEAKEST_SHORT_VIBRATE_ONCE;
    public static int EFFECT_WEAK_SHORT_VIBRATE_ONCE;
    com.oppo.os.WaveformEffect mEffect;
    com.oplus.os.WaveformEffect mWaveformEffect;

    /* loaded from: classes6.dex */
    public static class Builder {
        public WaveformEffect.Builder mEffectBuilder;
        public WaveformEffect.Builder mWaveformEffectBuilder;

        public Builder() {
            if (VersionUtils.greaterOrEqualsToR()) {
                this.mWaveformEffectBuilder = new WaveformEffect.Builder();
            } else {
                this.mEffectBuilder = new WaveformEffect.Builder();
            }
        }

        public WaveformEffect build() {
            if (VersionUtils.greaterOrEqualsToR()) {
                return new WaveformEffect(this.mWaveformEffectBuilder.build());
            }
            return new WaveformEffect(this.mEffectBuilder.build());
        }

        public Builder setEffectLoop(Boolean bool) {
            if (VersionUtils.greaterOrEqualsToR()) {
                this.mWaveformEffectBuilder.setEffectLoop(bool.booleanValue());
            } else {
                this.mEffectBuilder.setEffectLoop(bool.booleanValue());
            }
            return this;
        }

        public Builder setEffectType(int i) {
            if (VersionUtils.greaterOrEqualsToR()) {
                this.mWaveformEffectBuilder.setEffectType(i);
            } else {
                this.mEffectBuilder.setEffectType(i);
            }
            return this;
        }

        public Builder setIsRingtoneCustomized(boolean z) {
            if (VersionUtils.greaterOrEqualsToR()) {
                this.mWaveformEffectBuilder.setIsRingtoneCustomized(z);
            } else {
                this.mEffectBuilder.setIsRingtoneCustomized(z);
            }
            return this;
        }

        public Builder setRingtoneFilePath(String str) {
            if (VersionUtils.greaterOrEqualsToR()) {
                this.mWaveformEffectBuilder.setRingtoneFilePath(str);
            } else {
                this.mEffectBuilder.setRingtoneFilePath(str);
            }
            return this;
        }

        public Builder setRingtoneVibrateType(int i) {
            if (VersionUtils.greaterOrEqualsToR()) {
                this.mWaveformEffectBuilder.setRingtoneVibrateType(i);
            } else {
                this.mEffectBuilder.setRingtoneVibrateType(i);
            }
            return this;
        }

        public Builder setUsageHint(int i) {
            if (VersionUtils.greaterOrEqualsToR()) {
                this.mWaveformEffectBuilder.setUsageHint(i);
            } else {
                this.mEffectBuilder.setUsageHint(i);
            }
            return this;
        }
    }

    static {
        if (VersionUtils.greaterOrEqualsToR()) {
            EFFECT_MODERATE_SHORT_VIBRATE_ONCE = 2;
            EFFECT_WEAK_SHORT_VIBRATE_ONCE = 1;
            EFFECT_WEAKEST_SHORT_VIBRATE_ONCE = 0;
            EFFECT_VIBRATE_WITH_RINGTONE = 64;
            EFFECT_NOTIFICATION_SYMPHONIC = 4;
            EFFECT_NOTIFICATION_STREAK = 5;
            EFFECT_NOTIFICATION_HEARTBEAT = 6;
            EFFECT_NOTIFICATION_REMIND = 7;
            EFFECT_NOTIFICATION_RAPID = 8;
            EFFECT_RINGTONE_NOVIBRATE = 67;
            EFFECT_CUSTOMIZED_THREE_DIMENSION_TOUCH = 49;
            return;
        }
        EFFECT_MODERATE_SHORT_VIBRATE_ONCE = 2;
        EFFECT_WEAK_SHORT_VIBRATE_ONCE = 1;
        EFFECT_WEAKEST_SHORT_VIBRATE_ONCE = 0;
        EFFECT_VIBRATE_WITH_RINGTONE = 64;
        EFFECT_NOTIFICATION_SYMPHONIC = 4;
        EFFECT_NOTIFICATION_STREAK = 5;
        EFFECT_NOTIFICATION_HEARTBEAT = 6;
        EFFECT_NOTIFICATION_REMIND = 7;
        EFFECT_NOTIFICATION_RAPID = 8;
        EFFECT_RINGTONE_NOVIBRATE = 67;
        EFFECT_CUSTOMIZED_THREE_DIMENSION_TOUCH = 49;
    }

    private WaveformEffect(com.oplus.os.WaveformEffect waveformEffect) {
        this.mWaveformEffect = waveformEffect;
    }

    private WaveformEffect(com.oppo.os.WaveformEffect waveformEffect) {
        this.mEffect = waveformEffect;
    }
}
