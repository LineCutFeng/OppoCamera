package com.oplus.gallery.photo_page.viewmodel.dataloading;

import com.oplus.aiunit.vision.kj1;

/* compiled from: DiffedPhotoViewDataSet.kt */
/* loaded from: classes7.dex */
public abstract class i {

    /* compiled from: DiffedPhotoViewDataSet.kt */
    /* loaded from: classes7.dex */
    public static final class a extends i {

        /* renamed from: a  reason: collision with root package name */
        public final int f14585a;
        public final int b;

        public a(int i, int i2) {
            this.f14585a = i;
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f14585a == (aVar = (a) obj).f14585a && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f14585a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ChangeEvent(start=");
            sb.append(this.f14585a);
            sb.append(", count=");
            return kj1.a(sb, this.b, ')');
        }
    }

    /* compiled from: DiffedPhotoViewDataSet.kt */
    /* loaded from: classes7.dex */
    public static final class b extends i {

        /* renamed from: a  reason: collision with root package name */
        public final int f14586a;
        public final int b;

        public b(int i, int i2) {
            this.f14586a = i;
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f14586a == (bVar = (b) obj).f14586a && this.b == bVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f14586a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("InsertEvent(start=");
            sb.append(this.f14586a);
            sb.append(", count=");
            return kj1.a(sb, this.b, ')');
        }
    }

    /* compiled from: DiffedPhotoViewDataSet.kt */
    /* loaded from: classes7.dex */
    public static final class c extends i {

        /* renamed from: a  reason: collision with root package name */
        public final int f14587a;
        public final int b;

        public c(int i, int i2) {
            this.f14587a = i;
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            c cVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && this.f14587a == (cVar = (c) obj).f14587a && this.b == cVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f14587a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("MoveEvent(from=");
            sb.append(this.f14587a);
            sb.append(", to=");
            return kj1.a(sb, this.b, ')');
        }
    }

    /* compiled from: DiffedPhotoViewDataSet.kt */
    /* loaded from: classes7.dex */
    public static final class d extends i {

        /* renamed from: a  reason: collision with root package name */
        public final int f14588a;
        public final int b;

        public d(int i, int i2) {
            this.f14588a = i;
            this.b = i2;
        }

        public final boolean equals(Object obj) {
            d dVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof d) && this.f14588a == (dVar = (d) obj).f14588a && this.b == dVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b) + (Integer.hashCode(this.f14588a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("RemoveEvent(start=");
            sb.append(this.f14588a);
            sb.append(", count=");
            return kj1.a(sb, this.b, ')');
        }
    }
}
