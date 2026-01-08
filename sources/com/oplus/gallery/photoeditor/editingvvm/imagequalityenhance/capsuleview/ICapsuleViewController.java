package com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.capsuleview;

import androidx.annotation.MainThread;
import com.oplus.aiunit.vision.ry4;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: ICapsuleViewController.kt */
/* loaded from: classes10.dex */
public abstract class ICapsuleViewController {

    /* compiled from: ICapsuleViewController.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/imagequalityenhance/capsuleview/ICapsuleViewController$EnhanceEvent;", "", "(Ljava/lang/String;I)V", "ENHANCE_IDLE", "ENHANCE_RESTORE", "ENHANCE_PROGRESS_ENHANCING", "ENHANCE_PROGRESS_BUILDING", "ENHANCE_HIDE", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class EnhanceEvent extends Enum<EnhanceEvent> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnhanceEvent[] $VALUES;
        public static final EnhanceEvent ENHANCE_IDLE = new EnhanceEvent("ENHANCE_IDLE", 0);
        public static final EnhanceEvent ENHANCE_RESTORE = new EnhanceEvent("ENHANCE_RESTORE", 1);
        public static final EnhanceEvent ENHANCE_PROGRESS_ENHANCING = new EnhanceEvent("ENHANCE_PROGRESS_ENHANCING", 2);
        public static final EnhanceEvent ENHANCE_PROGRESS_BUILDING = new EnhanceEvent("ENHANCE_PROGRESS_BUILDING", 3);
        public static final EnhanceEvent ENHANCE_HIDE = new EnhanceEvent("ENHANCE_HIDE", 4);

        private static final /* synthetic */ EnhanceEvent[] $values() {
            return new EnhanceEvent[]{ENHANCE_IDLE, ENHANCE_RESTORE, ENHANCE_PROGRESS_ENHANCING, ENHANCE_PROGRESS_BUILDING, ENHANCE_HIDE};
        }

        static {
            EnhanceEvent[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private EnhanceEvent(String str, int i) {
        }

        public static EnumEntries<EnhanceEvent> getEntries() {
            return $ENTRIES;
        }

        public static EnhanceEvent valueOf(String str) {
            return (EnhanceEvent) Enum.valueOf(EnhanceEvent.class, str);
        }

        public static EnhanceEvent[] values() {
            return (EnhanceEvent[]) $VALUES.clone();
        }
    }

    public abstract void a();

    public abstract boolean b(ry4 ry4);

    public abstract void c(EnhanceEvent enhanceEvent);

    public abstract void d(boolean z);

    @MainThread
    public abstract void e();

    @MainThread
    public abstract void f();

    @MainThread
    public abstract void g();
}
