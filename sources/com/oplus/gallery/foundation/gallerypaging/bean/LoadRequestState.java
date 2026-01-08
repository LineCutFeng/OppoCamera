package com.oplus.gallery.foundation.gallerypaging.bean;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.kj1;
import com.oplus.aiunit.vision.q15;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoadRequestState.kt */
/* loaded from: classes9.dex */
public abstract class LoadRequestState {

    /* renamed from: a  reason: collision with root package name */
    public final RecommendOperate f13977a;
    public final String b;

    /* compiled from: LoadRequestState.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/foundation/gallerypaging/bean/LoadRequestState$RecommendOperate;", "", "(Ljava/lang/String;I)V", "EMPTY", "DISPATCH_RESULT_AND_CONTINUE_LOOP", "DROP_RESULT_AND_CONTINUE_LOOP", "DISPATCH_RESULT_AND_BREAK_LOOP", "DROP_RESULT_AND_BREAK_LOOP", "libgallerypaging_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes9.dex */
    public static final class RecommendOperate extends Enum<RecommendOperate> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RecommendOperate[] $VALUES;
        public static final RecommendOperate EMPTY = new RecommendOperate("EMPTY", 0);
        public static final RecommendOperate DISPATCH_RESULT_AND_CONTINUE_LOOP = new RecommendOperate("DISPATCH_RESULT_AND_CONTINUE_LOOP", 1);
        public static final RecommendOperate DROP_RESULT_AND_CONTINUE_LOOP = new RecommendOperate("DROP_RESULT_AND_CONTINUE_LOOP", 2);
        public static final RecommendOperate DISPATCH_RESULT_AND_BREAK_LOOP = new RecommendOperate("DISPATCH_RESULT_AND_BREAK_LOOP", 3);
        public static final RecommendOperate DROP_RESULT_AND_BREAK_LOOP = new RecommendOperate("DROP_RESULT_AND_BREAK_LOOP", 4);

        private static final /* synthetic */ RecommendOperate[] $values() {
            return new RecommendOperate[]{EMPTY, DISPATCH_RESULT_AND_CONTINUE_LOOP, DROP_RESULT_AND_CONTINUE_LOOP, DISPATCH_RESULT_AND_BREAK_LOOP, DROP_RESULT_AND_BREAK_LOOP};
        }

        static {
            RecommendOperate[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private RecommendOperate(String str, int i) {
        }

        public static EnumEntries<RecommendOperate> getEntries() {
            return $ENTRIES;
        }

        public static RecommendOperate valueOf(String str) {
            return (RecommendOperate) Enum.valueOf(RecommendOperate.class, str);
        }

        public static RecommendOperate[] values() {
            return (RecommendOperate[]) $VALUES.clone();
        }
    }

    /* compiled from: LoadRequestState.kt */
    /* loaded from: classes9.dex */
    public static final class a extends LoadRequestState {
        public static final a c = new a();

        public a() {
            super(RecommendOperate.EMPTY, "Load request completed");
        }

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
            return 1552569478;
        }

        public final String toString() {
            return "Completed";
        }
    }

    /* compiled from: LoadRequestState.kt */
    /* loaded from: classes9.dex */
    public static final class b extends LoadRequestState {
        public final RecommendOperate c;
        public final String d;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(RecommendOperate recommendOperate, String str) {
            super(recommendOperate, str);
            Intrinsics.checkNotNullParameter(recommendOperate, "recommendOperate");
            Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
            this.c = recommendOperate;
            this.d = str;
        }

        @Override // com.oplus.gallery.foundation.gallerypaging.bean.LoadRequestState
        public final String a() {
            return this.d;
        }

        @Override // com.oplus.gallery.foundation.gallerypaging.bean.LoadRequestState
        public final RecommendOperate b() {
            return this.c;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.c == (bVar = (b) obj).c && Intrinsics.areEqual(this.d, bVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.d.hashCode() + (this.c.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Error(recommendOperate=");
            sb.append(this.c);
            sb.append(", msg=");
            return q15.a(sb, this.d, ')');
        }
    }

    /* compiled from: LoadRequestState.kt */
    /* loaded from: classes9.dex */
    public static final class c extends LoadRequestState {
        public static final c c = new c();

        public c() {
            super(RecommendOperate.EMPTY, "Load request init");
        }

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
            return -1125200395;
        }

        public final String toString() {
            return "Init";
        }
    }

    /* compiled from: LoadRequestState.kt */
    /* loaded from: classes9.dex */
    public static final class d extends LoadRequestState {
        public final int c;

        public d(int i) {
            super(RecommendOperate.EMPTY, bic.a("Load request loop : ", i));
            this.c = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof d) && this.c == ((d) obj).c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.c);
        }

        public final String toString() {
            return kj1.a(new StringBuilder("Loop(loop="), this.c, ')');
        }
    }

    /* compiled from: LoadRequestState.kt */
    /* loaded from: classes9.dex */
    public static final class e extends LoadRequestState {
        public static final e c = new e();

        public e() {
            super(RecommendOperate.EMPTY, "Load request offer");
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return true;
        }

        public final int hashCode() {
            return -516174313;
        }

        public final String toString() {
            return "Offer";
        }
    }

    /* compiled from: LoadRequestState.kt */
    /* loaded from: classes9.dex */
    public static final class f extends LoadRequestState {
        public static final f c = new f();

        public f() {
            super(RecommendOperate.EMPTY, "Load request preload");
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return true;
        }

        public final int hashCode() {
            return -891937020;
        }

        public final String toString() {
            return "Preload";
        }
    }

    /* compiled from: LoadRequestState.kt */
    /* loaded from: classes9.dex */
    public static final class g extends LoadRequestState {
        public static final g c = new g();

        public g() {
            super(RecommendOperate.EMPTY, "Process first range");
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return true;
        }

        public final int hashCode() {
            return -1382640777;
        }

        public final String toString() {
            return "ProcessFirstRange";
        }
    }

    /* compiled from: LoadRequestState.kt */
    /* loaded from: classes9.dex */
    public static final class h extends LoadRequestState {
        public static final h c = new h();

        public h() {
            super(RecommendOperate.EMPTY, "Load request submit");
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return true;
        }

        public final int hashCode() {
            return 1306723261;
        }

        public final String toString() {
            return "Submit";
        }
    }

    public LoadRequestState(RecommendOperate recommendOperate, String str) {
        this.f13977a = recommendOperate;
        this.b = str;
    }

    public String a() {
        return this.b;
    }

    public RecommendOperate b() {
        return this.f13977a;
    }
}
