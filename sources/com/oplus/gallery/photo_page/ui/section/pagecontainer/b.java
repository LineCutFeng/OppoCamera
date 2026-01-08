package com.oplus.gallery.photo_page.ui.section.pagecontainer;

import com.oplus.aiunit.vision.irl;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.qln;
import com.oplus.aiunit.vision.rd5;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DetailViewModeControl.kt */
/* loaded from: classes9.dex */
public abstract class b extends qln {

    /* compiled from: DetailViewModeControl.kt */
    /* loaded from: classes9.dex */
    public static final class a extends b {
        public final boolean b;
        public final boolean c;
        public final List<Integer> d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(List list, boolean z, boolean z2) {
            super(z);
            Intrinsics.checkNotNullParameter(list, "excludeViewList");
            this.b = z;
            this.c = z2;
            this.d = list;
        }

        @Override // com.oplus.aiunit.vision.qln
        public final boolean a() {
            return this.b;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.b == (aVar = (a) obj).b && this.c == aVar.c && Intrinsics.areEqual(this.d, aVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.d.hashCode() + rd5.a(this.c, Boolean.hashCode(this.b) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("BottomDecorationChildView(shouldShow=");
            sb.append(this.b);
            sb.append(", childShouldShow=");
            sb.append(this.c);
            sb.append(", excludeViewList=");
            return irl.a(sb, this.d, ')');
        }
    }

    /* compiled from: DetailViewModeControl.kt */
    /* renamed from: com.oplus.gallery.photo_page.ui.section.pagecontainer.b$b  reason: collision with other inner class name */
    /* loaded from: classes9.dex */
    public static final class C0845b extends b {
        public final boolean b;

        public C0845b(boolean z) {
            super(z);
            this.b = z;
        }

        @Override // com.oplus.aiunit.vision.qln
        public final boolean a() {
            return this.b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof C0845b) && this.b == ((C0845b) obj).b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.b);
        }

        public final String toString() {
            return lg2.c(new StringBuilder("BottomDecorationView(shouldShow="), this.b, ')');
        }
    }

    /* compiled from: DetailViewModeControl.kt */
    /* loaded from: classes9.dex */
    public static final class c extends b {
        public final boolean b;

        public c(boolean z) {
            super(z);
            this.b = z;
        }

        @Override // com.oplus.aiunit.vision.qln
        public final boolean a() {
            return this.b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && this.b == ((c) obj).b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.b);
        }

        public final String toString() {
            return lg2.c(new StringBuilder("NaviBar(shouldShow="), this.b, ')');
        }
    }

    /* compiled from: DetailViewModeControl.kt */
    /* loaded from: classes9.dex */
    public static final class d extends b {
        public final boolean b;

        public d(boolean z) {
            super(z);
            this.b = z;
        }

        @Override // com.oplus.aiunit.vision.qln
        public final boolean a() {
            return this.b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof d) && this.b == ((d) obj).b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.b);
        }

        public final String toString() {
            return lg2.c(new StringBuilder("StatusBar(shouldShow="), this.b, ')');
        }
    }

    /* compiled from: DetailViewModeControl.kt */
    /* loaded from: classes9.dex */
    public static final class e extends b {
        public final boolean b;

        public e(boolean z) {
            super(z);
            this.b = z;
        }

        @Override // com.oplus.aiunit.vision.qln
        public final boolean a() {
            return this.b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof e) && this.b == ((e) obj).b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.b);
        }

        public final String toString() {
            return lg2.c(new StringBuilder("TopDecorationView(shouldShow="), this.b, ')');
        }
    }
}
