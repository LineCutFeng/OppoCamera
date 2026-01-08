package com.oplus.aiunit.vision;

/* compiled from: AssetsPrebuildViewModel.kt */
/* loaded from: classes8.dex */
public interface ulh {

    /* compiled from: AssetsPrebuildViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a implements ulh {

        /* renamed from: a  reason: collision with root package name */
        public static final a f10854a = new a();

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return true;
        }

        public final int hashCode() {
            return -736484674;
        }

        public final String toString() {
            return "DownsampleImageForPopoutAction";
        }
    }

    /* compiled from: AssetsPrebuildViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b implements ulh {

        /* renamed from: a  reason: collision with root package name */
        public static final b f10855a = new b();

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return true;
        }

        public final int hashCode() {
            return -1428313462;
        }

        public final String toString() {
            return "ExtractingLivePhotoAction";
        }
    }

    /* compiled from: AssetsPrebuildViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c implements ulh {

        /* renamed from: a  reason: collision with root package name */
        public static final c f10856a = new c();

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return true;
        }

        public final int hashCode() {
            return 1873195195;
        }

        public final String toString() {
            return "TranscodingForPopoutAction";
        }
    }

    /* compiled from: AssetsPrebuildViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d implements ulh {

        /* renamed from: a  reason: collision with root package name */
        public final int f10857a;

        public d(int i) {
            this.f10857a = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof d) && this.f10857a == ((d) obj).f10857a) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f10857a);
        }

        public final String toString() {
            return kj1.a(new StringBuilder("VideoTranscodingAction(videoCount="), this.f10857a, ')');
        }
    }
}
