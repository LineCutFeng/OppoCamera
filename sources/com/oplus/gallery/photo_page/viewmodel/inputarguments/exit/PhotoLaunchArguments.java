package com.oplus.gallery.photo_page.viewmodel.inputarguments.exit;

import android.os.Bundle;
import com.oplus.aiunit.vision.pkh;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: PhotoExitLaunchArgments.kt */
/* loaded from: classes8.dex */
public abstract class PhotoLaunchArguments {

    /* compiled from: PhotoExitLaunchArgments.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/photo_page/viewmodel/inputarguments/exit/PhotoLaunchArguments$LaunchTime;", "", "(Ljava/lang/String;I)V", "JUST_NOW", "ON_PAUSE", "ON_STOP", "ON_DESTROY", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class LaunchTime extends Enum<LaunchTime> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LaunchTime[] $VALUES;
        public static final LaunchTime JUST_NOW = new LaunchTime("JUST_NOW", 0);
        public static final LaunchTime ON_PAUSE = new LaunchTime("ON_PAUSE", 1);
        public static final LaunchTime ON_STOP = new LaunchTime("ON_STOP", 2);
        public static final LaunchTime ON_DESTROY = new LaunchTime("ON_DESTROY", 3);

        private static final /* synthetic */ LaunchTime[] $values() {
            return new LaunchTime[]{JUST_NOW, ON_PAUSE, ON_STOP, ON_DESTROY};
        }

        static {
            LaunchTime[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private LaunchTime(String str, int i) {
        }

        public static EnumEntries<LaunchTime> getEntries() {
            return $ENTRIES;
        }

        public static LaunchTime valueOf(String str) {
            return (LaunchTime) Enum.valueOf(LaunchTime.class, str);
        }

        public static LaunchTime[] values() {
            return (LaunchTime[]) $VALUES.clone();
        }
    }

    public PhotoLaunchArguments(Bundle bundle, pkh pkh, LaunchTime launchTime) {
    }
}
