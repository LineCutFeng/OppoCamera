package com.oplus.aiunit.vision;

import android.os.Handler;
import android.os.Looper;
import com.oplus.aiunit.vision.lkf;
import com.oplus.aiunit.vision.tjf;
import com.oplus.aiunit.vision.tt4;
import com.oplus.aiunit.vision.vz5;
import com.oplus.aiunit.vision.xy5;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoContentLoadingRateLimiter.kt */
/* loaded from: classes7.dex */
public final class pjf extends xy5<e> {
    public final b c;
    public final c d;
    public boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final d41 g = new d41(this, 6);

    /* compiled from: PhotoContentLoadingRateLimiter.kt */
    /* loaded from: classes7.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final Function0<Integer> f8531a;
        public int b;

        public b(lkf.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "anchorPositionGetter");
            this.f8531a = bVar;
            this.b = bVar.invoke().intValue();
        }

        public final String toString() {
            return kj1.a(new StringBuilder("AnchorPositionRecorder(anchorPosition="), this.b, ')');
        }
    }

    /* compiled from: PhotoContentLoadingRateLimiter.kt */
    /* loaded from: classes7.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final Function1<Integer, Boolean> f8532a;

        public c(lkf.c cVar) {
            Intrinsics.checkNotNullParameter(cVar, "contentShowingStateGetter");
            this.f8532a = cVar;
        }
    }

    /* compiled from: PhotoContentLoadingRateLimiter.kt */
    /* loaded from: classes7.dex */
    public static final class d extends xy5.c<e> {
        public d() {
            super(null);
        }
    }

    /* compiled from: PhotoContentLoadingRateLimiter.kt */
    /* loaded from: classes7.dex */
    public final class e extends xy5.e<e> {
        public final String b;
        public final int c;
        public final int d;
        public final tt4 e;
        public final Lazy f = LazyKt.lazy(new a(this));
        public final /* synthetic */ pjf g;

        /* compiled from: PhotoContentLoadingRateLimiter.kt */
        /* loaded from: classes7.dex */
        public static final class a extends Lambda implements Function0<Boolean> {
            final /* synthetic */ e this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(e eVar) {
                super(0);
                this.this$0 = eVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                tt4 tt4 = this.this$0.e;
                return Boolean.valueOf((tt4 instanceof tt4.m) || (tt4 instanceof tt4.f) || (tt4 instanceof tt4.j) || (tt4 instanceof tt4.b));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(pjf pjf, String str, int i, int i2, tt4 tt4) {
            super(str + '_' + i2);
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(tt4, "contentType");
            this.g = pjf;
            this.b = str;
            this.c = i;
            this.d = i2;
            this.e = tt4;
        }

        public final int a() {
            return Math.abs(this.c - this.g.c.b);
        }

        public final int b() {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            int i = this.d;
            boolean z10 = true;
            if (i == 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return 0;
            }
            if (a() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                if (i == 3 || i == 4 || i == 6) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (z9) {
                    return 1;
                }
            }
            if (a() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                if (i == 5) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (z8) {
                    return 2;
                }
            }
            if (a() == 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                if (i == 1) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z7) {
                    return 3;
                }
            }
            if (a() <= 1) {
                if (i == 3 || i == 4 || i == 6) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (z6) {
                    return 4;
                }
            }
            if (!this.g.d.f8532a.invoke(1).booleanValue() && a() <= 2) {
                if (i == 3 || i == 4 || i == 6) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5) {
                    return 5;
                }
            }
            if (i != 1) {
                z10 = false;
            }
            if (z10) {
                return 6;
            }
            return 7;
        }

        @Override // java.lang.Comparable
        public final int compareTo(Object obj) {
            boolean z;
            boolean z2;
            e eVar = (e) obj;
            Intrinsics.checkNotNullParameter(eVar, "other");
            if (b() == eVar.b()) {
                int a2 = a() - eVar.a();
                int b = b();
                if (b == 0 || b == 6) {
                    if (a2 > 0) {
                        return 1;
                    }
                } else if (b == 7) {
                    boolean z3 = false;
                    if (b() == 7 && eVar.b() == 7) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        kg8.P("PhotoContentLoadingRateLimiter", null, new qjf(this, eVar), 2);
                    } else {
                        int a3 = a() - eVar.a();
                        if (a3 == 0) {
                            if (this.d == 2) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                                if (eVar.d == 2) {
                                    z3 = true;
                                }
                                if (z3) {
                                    return 1;
                                }
                            }
                        } else if (a3 > 0) {
                            return 1;
                        }
                    }
                }
            } else if (b() - eVar.b() > 0) {
                return 1;
            }
            return -1;
        }

        @Override // java.lang.Object
        public final String toString() {
            return "PhotoContentLoadingTaskData(position = " + this.c + " , distance = " + a() + " , loadType = " + this.d + " , priority = " + b() + ')';
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pjf(int i, tjf.d dVar, b bVar, c cVar) {
        super(i, dVar, new a(bVar), ojf.INSTANCE);
        Intrinsics.checkNotNullParameter(dVar, "workScheduler");
        Intrinsics.checkNotNullParameter(bVar, "anchorPositionRecorder");
        Intrinsics.checkNotNullParameter(cVar, "contentStateRecorder");
        this.c = bVar;
        this.d = cVar;
    }

    /* compiled from: PhotoContentLoadingRateLimiter.kt */
    /* loaded from: classes7.dex */
    public static final class a implements vz5.a {
        public final b b;

        /* compiled from: PhotoContentLoadingRateLimiter.kt */
        /* renamed from: com.oplus.aiunit.vision.pjf$a$a  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public static final class C0388a extends Lambda implements Function0<String> {
            final /* synthetic */ a this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0388a(a aVar) {
                super(0);
                this.this$0 = aVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[lock] anchorPosition=" + this.this$0.b.b;
            }
        }

        public a(b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "anchorPositionRecorder");
            this.b = bVar;
        }

        @Override // com.oplus.aiunit.vision.vz5.a
        public final void lock() {
            b bVar = this.b;
            bVar.b = bVar.f8531a.invoke().intValue();
            Unit unit = Unit.INSTANCE;
            kg8.i("PhotoContentLoadingRateLimiter", new C0388a(this), 2);
        }

        @Override // com.oplus.aiunit.vision.vz5.a
        public final void unlock() {
        }
    }
}
