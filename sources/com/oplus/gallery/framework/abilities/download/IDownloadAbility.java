package com.oplus.gallery.framework.abilities.download;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.oplus.aiunit.vision.b3d;
import com.oplus.aiunit.vision.c5i;
import com.oplus.aiunit.vision.pyi;
import com.oplus.aiunit.vision.rn;
import com.oplus.aiunit.vision.x41;
import com.oplus.gallery.framework.abilities.download.networkrequest.NetworkRequest;
import com.oplus.gallery.framework.abilities.download.networkrequest.d;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: IDownloadAbility.kt */
/* loaded from: classes9.dex */
public interface IDownloadAbility extends AutoCloseable {

    /* compiled from: IDownloadAbility.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/framework/abilities/download/IDownloadAbility$Priority;", "", "level", "", "(Ljava/lang/String;II)V", "getLevel", "()I", "BACKGROUND", "FOREGROUND", "FOREGROUND_MAX", "abilityapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class Priority extends Enum<Priority> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Priority[] $VALUES;
        public static final Priority BACKGROUND = new Priority("BACKGROUND", 0, 0);
        public static final Priority FOREGROUND = new Priority("FOREGROUND", 1, 1);
        public static final Priority FOREGROUND_MAX = new Priority("FOREGROUND_MAX", 2, 2);
        private final int level;

        private static final /* synthetic */ Priority[] $values() {
            return new Priority[]{BACKGROUND, FOREGROUND, FOREGROUND_MAX};
        }

        static {
            Priority[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Priority(String str, int i, int i2) {
            this.level = i2;
        }

        public static EnumEntries<Priority> getEntries() {
            return $ENTRIES;
        }

        public static Priority valueOf(String str) {
            return (Priority) Enum.valueOf(Priority.class, str);
        }

        public static Priority[] values() {
            return (Priority[]) $VALUES.clone();
        }

        public final int getLevel() {
            return this.level;
        }
    }

    c5i N0(b3d b3d, rn.a aVar);

    void Q5(int i);

    boolean T2();

    String Y(Context context, x41 x41, NetworkRequest networkRequest);

    @WorkerThread
    pyi b5(Context context, d dVar);

    boolean c2(int i);

    Integer j4(Priority priority, rn.a aVar, rn rnVar, boolean z);

    void l7(int i, rn.a aVar);
}
