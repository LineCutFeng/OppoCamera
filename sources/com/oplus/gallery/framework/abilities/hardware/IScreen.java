package com.oplus.gallery.framework.abilities.hardware;

import android.view.SurfaceControl;
import android.view.Window;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.xe2;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IHardwareAbility.kt */
/* loaded from: classes9.dex */
public interface IScreen {

    /* compiled from: IHardwareAbility.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/framework/abilities/hardware/IScreen$BrightenScene;", "", "(Ljava/lang/String;I)V", "PHOTO_PAGE_PREVIEW_ENTER", "PHOTO_PAGE_PREVIEW_EXIT", "PHOTO_PAGE_HDR_THUMBNAIL", "PHOTO_PAGE_HDR", "PHOTO_PAGE_DOLBY", "EDITOR_PAGE_DOLBY_ENTER", "EDITOR_PAGE_DOLBY_EXIT", "PHOTO_EDITOR_PAGE_HDR_TRANSITION", "PICTURE_EDITOR_PAGE_HDR", "VIDEO_EDITOR_PAGE_ENTER", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class BrightenScene extends Enum<BrightenScene> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BrightenScene[] $VALUES;
        public static final BrightenScene PHOTO_PAGE_PREVIEW_ENTER = new BrightenScene("PHOTO_PAGE_PREVIEW_ENTER", 0);
        public static final BrightenScene PHOTO_PAGE_PREVIEW_EXIT = new BrightenScene("PHOTO_PAGE_PREVIEW_EXIT", 1);
        public static final BrightenScene PHOTO_PAGE_HDR_THUMBNAIL = new BrightenScene("PHOTO_PAGE_HDR_THUMBNAIL", 2);
        public static final BrightenScene PHOTO_PAGE_HDR = new BrightenScene("PHOTO_PAGE_HDR", 3);
        public static final BrightenScene PHOTO_PAGE_DOLBY = new BrightenScene("PHOTO_PAGE_DOLBY", 4);
        public static final BrightenScene EDITOR_PAGE_DOLBY_ENTER = new BrightenScene("EDITOR_PAGE_DOLBY_ENTER", 5);
        public static final BrightenScene EDITOR_PAGE_DOLBY_EXIT = new BrightenScene("EDITOR_PAGE_DOLBY_EXIT", 6);
        public static final BrightenScene PHOTO_EDITOR_PAGE_HDR_TRANSITION = new BrightenScene("PHOTO_EDITOR_PAGE_HDR_TRANSITION", 7);
        public static final BrightenScene PICTURE_EDITOR_PAGE_HDR = new BrightenScene("PICTURE_EDITOR_PAGE_HDR", 8);
        public static final BrightenScene VIDEO_EDITOR_PAGE_ENTER = new BrightenScene("VIDEO_EDITOR_PAGE_ENTER", 9);

        private static final /* synthetic */ BrightenScene[] $values() {
            return new BrightenScene[]{PHOTO_PAGE_PREVIEW_ENTER, PHOTO_PAGE_PREVIEW_EXIT, PHOTO_PAGE_HDR_THUMBNAIL, PHOTO_PAGE_HDR, PHOTO_PAGE_DOLBY, EDITOR_PAGE_DOLBY_ENTER, EDITOR_PAGE_DOLBY_EXIT, PHOTO_EDITOR_PAGE_HDR_TRANSITION, PICTURE_EDITOR_PAGE_HDR, VIDEO_EDITOR_PAGE_ENTER};
        }

        static {
            BrightenScene[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private BrightenScene(String str, int i) {
        }

        public static EnumEntries<BrightenScene> getEntries() {
            return $ENTRIES;
        }

        public static BrightenScene valueOf(String str) {
            return (BrightenScene) Enum.valueOf(BrightenScene.class, str);
        }

        public static BrightenScene[] values() {
            return (BrightenScene[]) $VALUES.clone();
        }
    }

    /* compiled from: IHardwareAbility.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/framework/abilities/hardware/IScreen$BrightnessMode;", "", "(Ljava/lang/String;I)V", "CAMERA", "NORMAL", "ENHANCE", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class BrightnessMode extends Enum<BrightnessMode> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ BrightnessMode[] $VALUES;
        public static final BrightnessMode CAMERA = new BrightnessMode("CAMERA", 0);
        public static final BrightnessMode NORMAL = new BrightnessMode("NORMAL", 1);
        public static final BrightnessMode ENHANCE = new BrightnessMode("ENHANCE", 2);

        private static final /* synthetic */ BrightnessMode[] $values() {
            return new BrightnessMode[]{CAMERA, NORMAL, ENHANCE};
        }

        static {
            BrightnessMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private BrightnessMode(String str, int i) {
        }

        public static EnumEntries<BrightnessMode> getEntries() {
            return $ENTRIES;
        }

        public static BrightnessMode valueOf(String str) {
            return (BrightnessMode) Enum.valueOf(BrightnessMode.class, str);
        }

        public static BrightnessMode[] values() {
            return (BrightnessMode[]) $VALUES.clone();
        }
    }

    /* compiled from: IHardwareAbility.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/abilities/hardware/IScreen$ClearBrightnessMode;", "", "(Ljava/lang/String;I)V", "RESET", "CLEAR", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class ClearBrightnessMode extends Enum<ClearBrightnessMode> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ClearBrightnessMode[] $VALUES;
        public static final ClearBrightnessMode RESET = new ClearBrightnessMode("RESET", 0);
        public static final ClearBrightnessMode CLEAR = new ClearBrightnessMode("CLEAR", 1);

        private static final /* synthetic */ ClearBrightnessMode[] $values() {
            return new ClearBrightnessMode[]{RESET, CLEAR};
        }

        static {
            ClearBrightnessMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ClearBrightnessMode(String str, int i) {
        }

        public static EnumEntries<ClearBrightnessMode> getEntries() {
            return $ENTRIES;
        }

        public static ClearBrightnessMode valueOf(String str) {
            return (ClearBrightnessMode) Enum.valueOf(ClearBrightnessMode.class, str);
        }

        public static ClearBrightnessMode[] values() {
            return (ClearBrightnessMode[]) $VALUES.clone();
        }
    }

    /* compiled from: IHardwareAbility.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/abilities/hardware/IScreen$EdrScene;", "", "(Ljava/lang/String;I)V", "IMAGE_EDR_ENTER", "IMAGE_EDR_EXIT", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class EdrScene extends Enum<EdrScene> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EdrScene[] $VALUES;
        public static final EdrScene IMAGE_EDR_ENTER = new EdrScene("IMAGE_EDR_ENTER", 0);
        public static final EdrScene IMAGE_EDR_EXIT = new EdrScene("IMAGE_EDR_EXIT", 1);

        private static final /* synthetic */ EdrScene[] $values() {
            return new EdrScene[]{IMAGE_EDR_ENTER, IMAGE_EDR_EXIT};
        }

        static {
            EdrScene[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private EdrScene(String str, int i) {
        }

        public static EnumEntries<EdrScene> getEntries() {
            return $ENTRIES;
        }

        public static EdrScene valueOf(String str) {
            return (EdrScene) Enum.valueOf(EdrScene.class, str);
        }

        public static EdrScene[] values() {
            return (EdrScene[]) $VALUES.clone();
        }
    }

    /* compiled from: IHardwareAbility.kt */
    /* loaded from: classes9.dex */
    public interface IBrightenUniformityOperator {

        /* compiled from: IHardwareAbility.kt */
        /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/framework/abilities/hardware/IScreen$IBrightenUniformityOperator$DetachOperate;", "", "(Ljava/lang/String;I)V", "KEEP", "DO_NOTHING", "RESET", "CLEAR", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
        /* loaded from: classes9.dex */
        public static final class DetachOperate extends Enum<DetachOperate> {
            private static final /* synthetic */ EnumEntries $ENTRIES;
            private static final /* synthetic */ DetachOperate[] $VALUES;
            public static final DetachOperate KEEP = new DetachOperate("KEEP", 0);
            public static final DetachOperate DO_NOTHING = new DetachOperate("DO_NOTHING", 1);
            public static final DetachOperate RESET = new DetachOperate("RESET", 2);
            public static final DetachOperate CLEAR = new DetachOperate("CLEAR", 3);

            private static final /* synthetic */ DetachOperate[] $values() {
                return new DetachOperate[]{KEEP, DO_NOTHING, RESET, CLEAR};
            }

            static {
                DetachOperate[] $values = $values();
                $VALUES = $values;
                $ENTRIES = EnumEntriesKt.enumEntries($values);
            }

            private DetachOperate(String str, int i) {
            }

            public static EnumEntries<DetachOperate> getEntries() {
                return $ENTRIES;
            }

            public static DetachOperate valueOf(String str) {
                return (DetachOperate) Enum.valueOf(DetachOperate.class, str);
            }

            public static DetachOperate[] values() {
                return (DetachOperate[]) $VALUES.clone();
            }
        }

        boolean a();

        void b(Window window, boolean z);

        void c(DetachOperate detachOperate);
    }

    /* compiled from: IHardwareAbility.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/framework/abilities/hardware/IScreen$WindowPixelType;", "", "(Ljava/lang/String;I)V", "WCG_10BIT", "DEFAULT_10BIT", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class WindowPixelType extends Enum<WindowPixelType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ WindowPixelType[] $VALUES;
        public static final WindowPixelType WCG_10BIT = new WindowPixelType("WCG_10BIT", 0);
        public static final WindowPixelType DEFAULT_10BIT = new WindowPixelType("DEFAULT_10BIT", 1);

        private static final /* synthetic */ WindowPixelType[] $values() {
            return new WindowPixelType[]{WCG_10BIT, DEFAULT_10BIT};
        }

        static {
            WindowPixelType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private WindowPixelType(String str, int i) {
        }

        public static EnumEntries<WindowPixelType> getEntries() {
            return $ENTRIES;
        }

        public static WindowPixelType valueOf(String str) {
            return (WindowPixelType) Enum.valueOf(WindowPixelType.class, str);
        }

        public static WindowPixelType[] values() {
            return (WindowPixelType[]) $VALUES.clone();
        }
    }

    xe2 a(BrightenScene brightenScene);

    @WorkerThread
    void b(SurfaceControl surfaceControl);
}
