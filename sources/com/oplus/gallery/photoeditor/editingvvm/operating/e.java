package com.oplus.gallery.photoeditor.editingvvm.operating;

import com.oplus.aiunit.vision.lg2;

/* compiled from: OperatingVM.kt */
/* loaded from: classes10.dex */
public interface e {

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class a implements e {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f14932a;

        public a(boolean z) {
            this.f14932a = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f14932a == ((a) obj).f14932a) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f14932a);
        }

        public final String toString() {
            return lg2.c(new StringBuilder("Customize(hasModified="), this.f14932a, ')');
        }
    }

    /* compiled from: OperatingVM.kt */
    /* loaded from: classes10.dex */
    public static final class b implements e {

        /* renamed from: a  reason: collision with root package name */
        public static final b f14933a = new b();
    }
}
