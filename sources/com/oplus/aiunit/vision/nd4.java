package com.oplus.aiunit.vision;

import androidx.core.app.NotificationCompat;
import com.baidu.mapapi.UIMsg;
import com.oplus.aiunit.vision.md4;
import com.oplus.aiunit.vision.sf4;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CollagePopoutFinishTrackViewModel.kt */
/* loaded from: classes8.dex */
public final class nd4 {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f7549a = new ArrayList();

    /* compiled from: CollagePopoutFinishTrackViewModel.kt */
    /* loaded from: classes8.dex */
    public static class a {

        /* compiled from: CollagePopoutFinishTrackViewModel.kt */
        /* renamed from: com.oplus.aiunit.vision.nd4$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0351a extends a {

            /* renamed from: a  reason: collision with root package name */
            public final long f7550a;

            public C0351a() {
                this(0);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof C0351a) && this.f7550a == ((C0351a) obj).f7550a) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Long.hashCode(this.f7550a);
            }

            public final String toString() {
                return mu7.a(new StringBuilder("PopoutCancel(time="), this.f7550a, ')');
            }

            public C0351a(int i) {
                this.f7550a = System.currentTimeMillis();
            }
        }

        /* compiled from: CollagePopoutFinishTrackViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class b extends a {

            /* renamed from: a  reason: collision with root package name */
            public final m84 f7551a;
            public final long b;

            public b(m84 m84) {
                long currentTimeMillis = System.currentTimeMillis();
                Intrinsics.checkNotNullParameter(m84, "error");
                this.f7551a = m84;
                this.b = currentTimeMillis;
            }
        }

        /* compiled from: CollagePopoutFinishTrackViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class c extends a {

            /* renamed from: a  reason: collision with root package name */
            public final long f7552a;

            public c() {
                this(0);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof c) && this.f7552a == ((c) obj).f7552a) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Long.hashCode(this.f7552a);
            }

            public final String toString() {
                return mu7.a(new StringBuilder("PopoutFetchFinish(time="), this.f7552a, ')');
            }

            public c(int i) {
                this.f7552a = System.currentTimeMillis();
            }
        }

        /* compiled from: CollagePopoutFinishTrackViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class d extends a {

            /* renamed from: a  reason: collision with root package name */
            public final long f7553a;

            public d() {
                this(0);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof d) && this.f7553a == ((d) obj).f7553a) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Long.hashCode(this.f7553a);
            }

            public final String toString() {
                return mu7.a(new StringBuilder("PopoutFetchStart(time="), this.f7553a, ')');
            }

            public d(int i) {
                this.f7553a = System.currentTimeMillis();
            }
        }

        /* compiled from: CollagePopoutFinishTrackViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class e extends a {

            /* renamed from: a  reason: collision with root package name */
            public final long f7554a;

            public e() {
                this(0);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof e) && this.f7554a == ((e) obj).f7554a) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Long.hashCode(this.f7554a);
            }

            public final String toString() {
                return mu7.a(new StringBuilder("PopoutFinish(time="), this.f7554a, ')');
            }

            public e(int i) {
                this.f7554a = System.currentTimeMillis();
            }
        }

        /* compiled from: CollagePopoutFinishTrackViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class f extends a {

            /* renamed from: a  reason: collision with root package name */
            public static final f f7555a = new f();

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
                return -942354116;
            }

            public final String toString() {
                return "PopoutReadFromCache";
            }
        }

        /* compiled from: CollagePopoutFinishTrackViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class g extends a {

            /* renamed from: a  reason: collision with root package name */
            public final long f7556a;

            public g() {
                this(0);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof g) && this.f7556a == ((g) obj).f7556a) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Long.hashCode(this.f7556a);
            }

            public final String toString() {
                return mu7.a(new StringBuilder("PopoutStartInternal(time="), this.f7556a, ')');
            }

            public g(int i) {
                this.f7556a = System.currentTimeMillis();
            }
        }

        /* compiled from: CollagePopoutFinishTrackViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class h extends a {

            /* renamed from: a  reason: collision with root package name */
            public final int f7557a;

            public h(int i) {
                this.f7557a = i;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if ((obj instanceof h) && this.f7557a == ((h) obj).f7557a) {
                    return true;
                }
                return false;
            }

            public final int hashCode() {
                return Integer.hashCode(this.f7557a);
            }

            public final String toString() {
                return kj1.a(new StringBuilder("PopoutType(popoutType="), this.f7557a, ')');
            }
        }
    }

    /* compiled from: CollagePopoutFinishTrackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f7558a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;

        public b(int i, int i2, int i3, int i4, int i5) {
            this.f7558a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f7558a == (bVar = (b) obj).f7558a && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d && this.e == bVar.e) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.e) + l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f7558a) * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TrackEntry(popoutType=");
            sb.append(this.f7558a);
            sb.append(", popoutTotalDuration=");
            sb.append(this.b);
            sb.append(", popoutServiceDuration=");
            sb.append(this.c);
            sb.append(", popoutErrorCode=");
            sb.append(this.d);
            sb.append(", popoutHitCache=");
            return kj1.a(sb, this.e, ')');
        }
    }

    public nd4(CollageViewModel collageViewModel) {
        Intrinsics.checkNotNullParameter(collageViewModel, "collageViewModel");
    }

    public final void a() {
        long j;
        Iterator it;
        int i;
        Iterator it2 = this.f7549a.iterator();
        long j2 = Long.MAX_VALUE;
        long j3 = Long.MAX_VALUE;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (it2.hasNext()) {
            a aVar = (a) it2.next();
            if (aVar instanceof a.g) {
                j2 = Math.min(((a.g) aVar).f7556a, j2);
            } else if (aVar instanceof a.d) {
                j3 = Math.min(((a.d) aVar).f7553a, j3);
            } else {
                if (aVar instanceof a.c) {
                    it = it2;
                    i4 = (int) RangesKt.coerceAtLeast(((a.c) aVar).f7552a - j3, 0L);
                } else {
                    it = it2;
                    if (aVar instanceof a.b) {
                        a.b bVar = (a.b) aVar;
                        i3 = (int) RangesKt.coerceAtLeast(bVar.b - j2, 0L);
                        if (i4 == 0) {
                            i4 = (int) RangesKt.coerceAtLeast(bVar.b - j3, 0L);
                        }
                        m84 m84 = bVar.f7551a;
                        if (m84 instanceof md4.i) {
                            i = 1000;
                        } else if (m84 instanceof md4.f) {
                            i = 1001;
                        } else if (m84 instanceof md4.g) {
                            i = 1002;
                        } else if (m84 instanceof md4.e) {
                            i = 1003;
                        } else if (m84 instanceof md4.d) {
                            i = 1004;
                        } else if (m84 instanceof md4.b) {
                            i = 1005;
                        } else if (m84 instanceof md4.a) {
                            i = 1006;
                        } else if (m84 instanceof md4.c) {
                            i = 1007;
                        } else if (m84 instanceof md4.h) {
                            i = 2011;
                        } else {
                            if (!(m84 instanceof sf4.j)) {
                                if (m84 instanceof sf4.g) {
                                    i = 2002;
                                } else if (m84 instanceof sf4.f) {
                                    i = 2003;
                                } else if (m84 instanceof sf4.d) {
                                    i = 2004;
                                } else if (m84 instanceof sf4.i) {
                                    i = 2005;
                                } else if (m84 instanceof sf4.h) {
                                    i = 2006;
                                } else if (m84 instanceof sf4.e) {
                                    i = 2007;
                                } else if (m84 instanceof sf4.b) {
                                    i = 2008;
                                } else if (m84 instanceof sf4.c) {
                                    i = UIMsg.m_AppUI.MSG_APP_VERSION_COMMEND_NAV_MODULE;
                                } else if (!(m84 instanceof sf4.k)) {
                                    if (m84 instanceof sf4.a) {
                                        i = UIMsg.m_AppUI.V_WM_PERMCHECK;
                                    } else {
                                        i = 2000;
                                    }
                                }
                            }
                            i = 2001;
                        }
                        i5 = i;
                    } else {
                        if (aVar instanceof a.C0351a) {
                            j = j3;
                            i3 = (int) RangesKt.coerceAtLeast(((a.C0351a) aVar).f7550a - j2, 0L);
                            i5 = 1;
                        } else {
                            j = j3;
                            if (aVar instanceof a.f) {
                                i6 = 1;
                            } else if (aVar instanceof a.e) {
                                i3 = (int) RangesKt.coerceAtLeast(((a.e) aVar).f7554a - j2, 0L);
                                i5 = 0;
                            } else if (aVar instanceof a.h) {
                                i2 = ((a.h) aVar).f7557a;
                            }
                        }
                        it2 = it;
                        j3 = j;
                    }
                }
                j = j3;
                it2 = it;
                j3 = j;
            }
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, Dispatchers.getIO(), null, new od4(this, new b(i2, i3, i4, i5, i6), null), 2, null);
    }

    public final synchronized void b(a aVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(aVar, NotificationCompat.CATEGORY_EVENT);
        this.f7549a.add(aVar);
        boolean z2 = true;
        if (aVar instanceof a.b) {
            z = true;
        } else {
            z = aVar instanceof a.C0351a;
        }
        if (!z) {
            z2 = aVar instanceof a.e;
        }
        if (z2) {
            a();
            this.f7549a.clear();
        }
    }
}
