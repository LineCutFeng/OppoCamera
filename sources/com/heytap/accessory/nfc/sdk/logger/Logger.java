package com.heytap.accessory.nfc.sdk.logger;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes6.dex */
public interface Logger {

    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes6.dex */
    public static final class Level extends Enum<Level> {

        /* renamed from: a  reason: collision with root package name */
        private static final /* synthetic */ Level[] f1492a;
        private static final /* synthetic */ EnumEntries b;
        public static final Level DEBUG = new Level("DEBUG", 0);
        public static final Level INFO = new Level("INFO", 1);
        public static final Level WARNING = new Level("WARNING", 2);
        public static final Level ERROR = new Level("ERROR", 3);

        static {
            Level[] a2 = a();
            f1492a = a2;
            b = EnumEntriesKt.enumEntries(a2);
        }

        private Level(String str, int i) {
        }

        private static final /* synthetic */ Level[] a() {
            return new Level[]{DEBUG, INFO, WARNING, ERROR};
        }

        public static EnumEntries<Level> getEntries() {
            return b;
        }

        public static Level valueOf(String str) {
            return (Level) Enum.valueOf(Level.class, str);
        }

        public static Level[] values() {
            return (Level[]) f1492a.clone();
        }
    }
}
