package com.oplus.gallery.cobox.components;

import com.oplus.aiunit.vision.co4;
import com.oplus.aiunit.vision.nn4;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: Constraints.kt */
/* loaded from: classes8.dex */
public final class Constraints extends nn4<Constraints> {
    public static final a c = new a();
    public final a b = c;

    /* compiled from: Constraints.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/cobox/components/Constraints$SlideDirection;", "", "(Ljava/lang/String;I)V", "None", "Vertical", "Horizontal", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class SlideDirection extends Enum<SlideDirection> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SlideDirection[] $VALUES;
        public static final SlideDirection None = new SlideDirection("None", 0);
        public static final SlideDirection Vertical = new SlideDirection("Vertical", 1);
        public static final SlideDirection Horizontal = new SlideDirection("Horizontal", 2);

        private static final /* synthetic */ SlideDirection[] $values() {
            return new SlideDirection[]{None, Vertical, Horizontal};
        }

        static {
            SlideDirection[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private SlideDirection(String str, int i) {
        }

        public static EnumEntries<SlideDirection> getEntries() {
            return $ENTRIES;
        }

        public static SlideDirection valueOf(String str) {
            return (SlideDirection) Enum.valueOf(SlideDirection.class, str);
        }

        public static SlideDirection[] values() {
            return (SlideDirection[]) $VALUES.clone();
        }
    }

    /* compiled from: Constraints.kt */
    /* loaded from: classes8.dex */
    public static final class a implements co4<Constraints> {
    }

    public Constraints() {
        SlideDirection slideDirection = SlideDirection.None;
        new ArrayList();
    }

    @Override // com.oplus.aiunit.vision.nn4
    public final co4<Constraints> a() {
        return this.b;
    }
}
