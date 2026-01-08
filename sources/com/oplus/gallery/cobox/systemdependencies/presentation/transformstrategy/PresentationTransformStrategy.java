package com.oplus.gallery.cobox.systemdependencies.presentation.transformstrategy;

import android.view.MotionEvent;
import com.oplus.aiunit.vision.g38;
import com.oplus.aiunit.vision.ipm;
import com.oplus.aiunit.vision.k38;
import com.oplus.aiunit.vision.tii;
import com.oplus.gallery.cobox.systemdependencies.config.Configs;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;

/* compiled from: PresentationTransformStrategy.kt */
/* loaded from: classes8.dex */
public interface PresentationTransformStrategy {

    /* compiled from: PresentationTransformStrategy.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/systemdependencies/presentation/transformstrategy/PresentationTransformStrategy$ScrollDirection;", "", "(Ljava/lang/String;I)V", "HORIZONTAL", "VERTICAL", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class ScrollDirection extends Enum<ScrollDirection> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ScrollDirection[] $VALUES;
        public static final ScrollDirection HORIZONTAL = new ScrollDirection("HORIZONTAL", 0);
        public static final ScrollDirection VERTICAL = new ScrollDirection("VERTICAL", 1);

        private static final /* synthetic */ ScrollDirection[] $values() {
            return new ScrollDirection[]{HORIZONTAL, VERTICAL};
        }

        static {
            ScrollDirection[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ScrollDirection(String str, int i) {
        }

        public static EnumEntries<ScrollDirection> getEntries() {
            return $ENTRIES;
        }

        public static ScrollDirection valueOf(String str) {
            return (ScrollDirection) Enum.valueOf(ScrollDirection.class, str);
        }

        public static ScrollDirection[] values() {
            return (ScrollDirection[]) $VALUES.clone();
        }
    }

    void a(float f, float f2);

    void b(Configs.PresentationView presentationView);

    void c(tii tii, k38 k38, k38 k382, g38 g38);

    void d(MotionEvent motionEvent);

    void e();

    void f();

    void g(float f, float f2);

    boolean h();

    void i(tii tii, k38 k38, k38 k382, g38 g38, boolean z);

    boolean j();

    void k(Function0<ipm> function0);

    void l(MotionEvent motionEvent, float f, float f2);
}
