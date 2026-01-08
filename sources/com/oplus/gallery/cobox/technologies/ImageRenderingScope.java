package com.oplus.gallery.cobox.technologies;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.g38;
import com.oplus.aiunit.vision.q38;
import com.oplus.aiunit.vision.tii;
import com.oplus.aiunit.vision.vyl;
import com.oplus.aiunit.vision.wj4;
import com.oplus.aiunit.vision.wtl;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageTechnology.kt */
/* loaded from: classes8.dex */
public interface ImageRenderingScope extends wtl.a {

    /* compiled from: ImageTechnology.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/cobox/technologies/ImageRenderingScope$OutlineMode;", "", "(Ljava/lang/String;I)V", "None", "Mask", "Rect", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class OutlineMode extends Enum<OutlineMode> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ OutlineMode[] $VALUES;
        public static final OutlineMode None = new OutlineMode("None", 0);
        public static final OutlineMode Mask = new OutlineMode("Mask", 1);
        public static final OutlineMode Rect = new OutlineMode("Rect", 2);

        private static final /* synthetic */ OutlineMode[] $values() {
            return new OutlineMode[]{None, Mask, Rect};
        }

        static {
            OutlineMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private OutlineMode(String str, int i) {
        }

        public static EnumEntries<OutlineMode> getEntries() {
            return $ENTRIES;
        }

        public static OutlineMode valueOf(String str) {
            return (OutlineMode) Enum.valueOf(OutlineMode.class, str);
        }

        public static OutlineMode[] values() {
            return (OutlineMode[]) $VALUES.clone();
        }
    }

    /* compiled from: ImageTechnology.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/cobox/technologies/ImageRenderingScope$Usage;", "", "(Ljava/lang/String;I)V", "Unspecified", "Presentation", "libcobox_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class Usage extends Enum<Usage> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Usage[] $VALUES;
        public static final Usage Unspecified = new Usage("Unspecified", 0);
        public static final Usage Presentation = new Usage("Presentation", 1);

        private static final /* synthetic */ Usage[] $values() {
            return new Usage[]{Unspecified, Presentation};
        }

        static {
            Usage[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Usage(String str, int i) {
        }

        public static EnumEntries<Usage> getEntries() {
            return $ENTRIES;
        }

        public static Usage valueOf(String str) {
            return (Usage) Enum.valueOf(Usage.class, str);
        }

        public static Usage[] values() {
            return (Usage[]) $VALUES.clone();
        }
    }

    /* compiled from: ImageTechnology.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final q38 f13833a;
        public final q38 b;
        public final q38 c;

        public a() {
            this(0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f13833a, aVar.f13833a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return this.c.hashCode() + ((hashCode + (this.f13833a.hashCode() * 31)) * 31);
        }

        public final String toString() {
            return "CameraPose(target=" + this.f13833a + ", position=" + this.b + ", upDirection=" + this.c + ")";
        }

        public a(int i) {
            LinkedList linkedList = q38.c;
            q38 c = q38.a.c(0.0f, 0.0f, -1.0f);
            q38 c2 = q38.a.c(0.0f, 0.0f, 0.0f);
            q38 b = q38.a.b(0.0f, 1.0f, 0.0f, 0.0f);
            Intrinsics.checkNotNullParameter(c, TypedValues.AttributesType.S_TARGET);
            Intrinsics.checkNotNullParameter(c2, "position");
            Intrinsics.checkNotNullParameter(b, "upDirection");
            this.f13833a = c;
            this.b = c2;
            this.c = b;
        }
    }

    void a(int i);

    void b(int i);

    vyl c();

    void clear();

    void d(float f);

    void e(OutlineMode outlineMode);

    void f(boolean z);

    void g(Usage usage);

    tii getBound();

    vyl h();

    void i(vyl vyl);

    void j(boolean z);

    void k(boolean z);

    void l(boolean z);

    void n(boolean z);

    wj4 o();

    void p(vyl vyl);

    void q(vyl vyl);

    void s(float f);

    void t(boolean z);

    tii u();

    g38 v();

    void w(float f);

    vyl x();

    wj4 z();
}
