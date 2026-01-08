package com.oplus.gallery.cobox.systemdependencies.layout;

import com.oplus.aiunit.vision.clb;
import com.oplus.aiunit.vision.dlb;
import com.oplus.aiunit.vision.jcc;
import com.oplus.aiunit.vision.k38;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;

/* compiled from: LayoutManager.kt */
/* loaded from: classes8.dex */
public interface LayoutManager {

    /* compiled from: LayoutManager.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/layout/LayoutManager$LayoutClassification;", "", "(Ljava/lang/String;I)V", "FIXED", "RESIZEABLE", "HORIZONTAL", "VERTICAL", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class LayoutClassification extends Enum<LayoutClassification> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LayoutClassification[] $VALUES;
        public static final LayoutClassification FIXED = new LayoutClassification("FIXED", 0);
        public static final LayoutClassification RESIZEABLE = new LayoutClassification("RESIZEABLE", 1);
        public static final LayoutClassification HORIZONTAL = new LayoutClassification("HORIZONTAL", 2);
        public static final LayoutClassification VERTICAL = new LayoutClassification("VERTICAL", 3);

        private static final /* synthetic */ LayoutClassification[] $values() {
            return new LayoutClassification[]{FIXED, RESIZEABLE, HORIZONTAL, VERTICAL};
        }

        static {
            LayoutClassification[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private LayoutClassification(String str, int i) {
        }

        public static EnumEntries<LayoutClassification> getEntries() {
            return $ENTRIES;
        }

        public static LayoutClassification valueOf(String str) {
            return (LayoutClassification) Enum.valueOf(LayoutClassification.class, str);
        }

        public static LayoutClassification[] values() {
            return (LayoutClassification[]) $VALUES.clone();
        }
    }

    void H0(boolean z, clb clb);

    void I(k38 k38);

    k38 k0();

    void l0(clb clb);

    void m0(clb clb);

    boolean o(clb clb, dlb dlb, jcc jcc, Function2<? super Boolean, ? super Boolean, Unit> function2);

    void reset();

    k38 x();

    void z(k38 k38);
}
