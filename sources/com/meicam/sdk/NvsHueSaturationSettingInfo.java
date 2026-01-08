package com.meicam.sdk;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class NvsHueSaturationSettingInfo extends NvsArbitraryData {
    private List<Setting> settings = new ArrayList();

    /* loaded from: classes6.dex */
    public static class Setting {
        private float hue = 0.0f;
        private float saturation = 0.0f;
        private float lightness = 0.0f;
        private boolean enableRange = false;
        private Range range = new Range();

        /* loaded from: classes6.dex */
        public static class Range {
            private float hardLeft;
            private float hardRight;
            private float softLeft;
            private float softRight;

            public Range() {
                this.softLeft = 0.0f;
                this.hardLeft = 0.0f;
                this.hardRight = 360.0f;
                this.softRight = 360.0f;
            }

            public float getHardLeft() {
                return this.hardLeft;
            }

            public float getHardRight() {
                return this.hardRight;
            }

            public float getSoftLeft() {
                return this.softLeft;
            }

            public float getSoftRight() {
                return this.softRight;
            }

            public void setHardLeft(float f) {
                this.hardLeft = f;
            }

            public void setHardRight(float f) {
                this.hardRight = f;
            }

            public void setSoftLeft(float f) {
                this.softLeft = f;
            }

            public void setSoftRight(float f) {
                this.softRight = f;
            }

            public Range(float f, float f2, float f3, float f4) {
                this.softLeft = f;
                this.hardLeft = f2;
                this.hardRight = f3;
                this.softRight = f4;
            }
        }

        public boolean getEnableRange() {
            return this.enableRange;
        }

        public float getHue() {
            return this.hue;
        }

        public float getLightness() {
            return this.lightness;
        }

        public Range getRange() {
            return this.range;
        }

        public float getSaturation() {
            return this.saturation;
        }

        public void setEnableRange(boolean z) {
            this.enableRange = z;
        }

        public void setHue(float f) {
            this.hue = f;
        }

        public void setLightness(float f) {
            this.lightness = f;
        }

        public void setRange(Range range) {
            this.range = range;
        }

        public void setSaturation(float f) {
            this.saturation = f;
        }
    }

    public List<Setting> getSettings() {
        return this.settings;
    }

    public void setSettings(List<Setting> list) {
        this.settings = list;
    }
}
