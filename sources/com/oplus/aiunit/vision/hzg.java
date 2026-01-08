package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.lu4;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoThumbLineCoordinator.kt */
/* loaded from: classes9.dex */
public final class hzg extends lu4<a> {

    /* compiled from: PhotoThumbLineCoordinator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends lu4.b {

        /* renamed from: a  reason: collision with root package name */
        public String f5289a = null;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && Intrinsics.areEqual(this.f5289a, ((a) obj).f5289a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            String str = this.f5289a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public final String toString() {
            return q15.a(new StringBuilder("PhotoCoordinatorState(triggeredBy="), this.f5289a, ')');
        }
    }

    /* compiled from: PhotoThumbLineCoordinator.kt */
    /* loaded from: classes9.dex */
    public static abstract class b extends lu4.a {

        /* compiled from: PhotoThumbLineCoordinator.kt */
        /* loaded from: classes9.dex */
        public static final class a extends b {

            /* renamed from: a  reason: collision with root package name */
            public final int f5290a;
            public final int b;

            public a(int i, int i2) {
                super(0);
                this.f5290a = i;
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                a aVar;
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof a) && this.f5290a == (aVar = (a) obj).f5290a && this.b == aVar.b) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b) + (Integer.hashCode(this.f5290a) * 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("CenterPositionChangedEvent(oldPosition=");
                sb.append(this.f5290a);
                sb.append(", newPosition=");
                return kj1.a(sb, this.b, ')');
            }
        }

        /* compiled from: PhotoThumbLineCoordinator.kt */
        /* renamed from: com.oplus.aiunit.vision.hzg$b$b  reason: collision with other inner class name */
        /* loaded from: classes9.dex */
        public static final class C0242b extends b {

            /* renamed from: a  reason: collision with root package name */
            public final int f5291a;
            public final String b;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0242b(int i, String str) {
                super(0);
                Intrinsics.checkNotNullParameter(str, "id");
                this.f5291a = i;
                this.b = str;
            }

            public final boolean equals(Object obj) {
                C0242b bVar;
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C0242b) && this.f5291a == (bVar = (C0242b) obj).f5291a && Intrinsics.areEqual(this.b, bVar.b)) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return this.b.hashCode() + (Integer.hashCode(this.f5291a) * 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("FocusHintEvent(position=");
                sb.append(this.f5291a);
                sb.append(", id=");
                return q15.a(sb, this.b, ')');
            }
        }

        /* compiled from: PhotoThumbLineCoordinator.kt */
        /* loaded from: classes9.dex */
        public static final class c extends b {

            /* renamed from: a  reason: collision with root package name */
            public final int f5292a;

            public c(int i) {
                super(0);
                this.f5292a = i;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof c) && this.f5292a == ((c) obj).f5292a) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(this.f5292a);
            }

            public final String toString() {
                return kj1.a(new StringBuilder("InitPositionEvent(position="), this.f5292a, ')');
            }
        }

        /* compiled from: PhotoThumbLineCoordinator.kt */
        /* loaded from: classes9.dex */
        public static final class d extends b {

            /* renamed from: a  reason: collision with root package name */
            public final int f5293a;
            public final int b;

            public d(int i, int i2) {
                super(0);
                this.f5293a = i;
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                d dVar;
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof d) && this.f5293a == (dVar = (d) obj).f5293a && this.b == dVar.b) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b) + (Integer.hashCode(this.f5293a) * 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("JumpPositionEndEvent(currentPosition=");
                sb.append(this.f5293a);
                sb.append(", targetPosition=");
                return kj1.a(sb, this.b, ')');
            }
        }

        /* compiled from: PhotoThumbLineCoordinator.kt */
        /* loaded from: classes9.dex */
        public static final class e extends b {

            /* renamed from: a  reason: collision with root package name */
            public final int f5294a;
            public final int b;

            public e(int i, int i2) {
                super(0);
                this.f5294a = i;
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                e eVar;
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof e) && this.f5294a == (eVar = (e) obj).f5294a && this.b == eVar.b) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b) + (Integer.hashCode(this.f5294a) * 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("JumpPositionStartEvent(currentPosition=");
                sb.append(this.f5294a);
                sb.append(", targetPosition=");
                return kj1.a(sb, this.b, ')');
            }
        }

        /* compiled from: PhotoThumbLineCoordinator.kt */
        /* loaded from: classes9.dex */
        public static final class f extends b {

            /* renamed from: a  reason: collision with root package name */
            public final int f5295a;

            public f(int i) {
                super(0);
                this.f5295a = i;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof f) && this.f5295a == ((f) obj).f5295a) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(this.f5295a);
            }

            public final String toString() {
                return kj1.a(new StringBuilder("JumpPositionUpdateEvent(targetPosition="), this.f5295a, ')');
            }
        }

        /* compiled from: PhotoThumbLineCoordinator.kt */
        /* loaded from: classes9.dex */
        public static final class g extends b {

            /* renamed from: a  reason: collision with root package name */
            public static final g f5296a = new g();

            public g() {
                super(0);
            }
        }

        /* compiled from: PhotoThumbLineCoordinator.kt */
        /* loaded from: classes9.dex */
        public static final class h extends b {

            /* renamed from: a  reason: collision with root package name */
            public final String f5297a;
            public final int b;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public h(String str, int i) {
                super(0);
                Intrinsics.checkNotNullParameter(str, "trigger");
                this.f5297a = str;
                this.b = i;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof h)) {
                    return false;
                }
                h hVar = (h) obj;
                if (Intrinsics.areEqual(this.f5297a, hVar.f5297a) && this.b == hVar.b) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b) + (this.f5297a.hashCode() * 31);
            }

            public final String toString() {
                StringBuilder sb = new StringBuilder("ScrollStateChangedEvent(trigger=");
                sb.append(this.f5297a);
                sb.append(", scrollState=");
                return kj1.a(sb, this.b, ')');
            }
        }

        /* compiled from: PhotoThumbLineCoordinator.kt */
        /* loaded from: classes9.dex */
        public static final class i extends b {

            /* renamed from: a  reason: collision with root package name */
            public static final i f5298a = new i();

            public i() {
                super(0);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof i)) {
                    return false;
                }
                i iVar = (i) obj;
                return true;
            }

            public final int hashCode() {
                return -499619781;
            }

            public final String toString() {
                return "ThumbLineHeightChangedEvent";
            }
        }

        public b(int i2) {
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hzg(cu4<a>... cu4Arr) {
        super((cu4[]) Arrays.copyOf(cu4Arr, cu4Arr.length));
        Intrinsics.checkNotNullParameter(cu4Arr, "contracts");
    }
}
