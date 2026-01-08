package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.eg4;
import com.oplus.aiunit.vision.q84;
import com.oplus.aiunit.vision.sf4;
import com.oplus.aiunit.vision.ua4;
import com.oplus.gallery.collagepage.viewmodel.CollageViewModel;
import com.oplus.gallery.collagepage.viewmodel.input.CollageInputArgumentViewModel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: CollageErrorTrackViewModel.kt */
/* loaded from: classes8.dex */
public final class o84 {

    /* renamed from: a  reason: collision with root package name */
    public final CollageViewModel f7931a;

    /* compiled from: CollageErrorTrackViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f7932a;
        public final int b;
        public final int c;

        public a(int i, int i2, int i3) {
            this.f7932a = i;
            this.b = i2;
            this.c = i3;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f7932a == (aVar = (a) obj).f7932a && this.b == aVar.b && this.c == aVar.c) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.c) + l65.a(this.b, Integer.hashCode(this.f7932a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TrackEntry(entranceType=");
            sb.append(this.f7932a);
            sb.append(", assetCount=");
            sb.append(this.b);
            sb.append(", errorCode=");
            return kj1.a(sb, this.c, ')');
        }
    }

    /* compiled from: CollageErrorTrackViewModel.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f7933a;

        static {
            int[] iArr = new int[CollageInputArgumentViewModel.CollageType.values().length];
            try {
                iArr[CollageInputArgumentViewModel.CollageType.LivePhoto.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CollageInputArgumentViewModel.CollageType.Image.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f7933a = iArr;
        }
    }

    public o84(CollageViewModel collageViewModel) {
        Intrinsics.checkNotNullParameter(collageViewModel, "collageViewModel");
        this.f7931a = collageViewModel;
    }

    public static int a(m84 m84) {
        if (m84 instanceof ua4) {
            ua4 ua4 = (ua4) m84;
            if (ua4 instanceof ua4.c) {
                return 1010;
            }
            if (ua4 instanceof ua4.h) {
                return 1011;
            }
            if (ua4 instanceof ua4.a) {
                return 1012;
            }
            if (ua4 instanceof ua4.e) {
                return 1013;
            }
            if (ua4 instanceof ua4.f) {
                return 1014;
            }
            if (ua4 instanceof ua4.b) {
                return 1015;
            }
            if (ua4 instanceof ua4.d) {
                return 1016;
            }
        } else if (m84 instanceof q84) {
            q84 q84 = (q84) m84;
            if (q84 instanceof q84.i) {
                return 2001;
            }
            if (q84 instanceof q84.c) {
                return 2101;
            }
            if (q84 instanceof q84.l) {
                return 2100;
            }
            if (q84 instanceof q84.g) {
                return 2200;
            }
            if (q84 instanceof q84.f) {
                return 2300;
            }
            if (q84 instanceof q84.b) {
                return 2002;
            }
            if (q84 instanceof q84.d) {
                return 2003;
            }
            if (q84 instanceof q84.j) {
                return 2400;
            }
            if (q84 instanceof q84.e) {
                return 2004;
            }
            if (q84 instanceof q84.a) {
                return 2500;
            }
            if (q84 instanceof q84.h) {
                return 2600;
            }
            return 2000;
        } else if (m84 instanceof dg4) {
            dg4 dg4 = (dg4) m84;
            return 3000;
        } else {
            if (m84 instanceof eg4) {
                if (((eg4) m84) instanceof eg4.a) {
                    return 2;
                }
            } else if (m84 instanceof sf4) {
                sf4 sf4 = (sf4) m84;
                if (sf4 instanceof sf4.j) {
                    return 1001;
                }
                if (sf4 instanceof sf4.g) {
                    return 1002;
                }
                if (sf4 instanceof sf4.f) {
                    return 1003;
                }
                if (sf4 instanceof sf4.d) {
                    return 1004;
                }
                if (sf4 instanceof sf4.i) {
                    return 1005;
                }
                if (sf4 instanceof sf4.h) {
                    return 1006;
                }
                if (sf4 instanceof sf4.e) {
                    return 1007;
                }
                if (sf4 instanceof sf4.b) {
                    return 1008;
                }
                if (sf4 instanceof sf4.c) {
                    return 1009;
                }
            }
            return 1;
        }
        return 1000;
    }

    public final void b(m84 m84) {
        Intrinsics.checkNotNullParameter(m84, "error");
        CollageViewModel collageViewModel = this.f7931a;
        int i = b.f7933a[collageViewModel.I().b.getValue().ordinal()];
        int i2 = 1;
        if (i == 1) {
            i2 = 0;
        } else if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, Dispatchers.getIO(), null, new p84(this, new a(i2, collageViewModel.I().c.getValue().size(), a(m84)), null), 2, null);
    }

    public final void c(m84 m84) {
        Intrinsics.checkNotNullParameter(m84, "error");
        CollageViewModel collageViewModel = this.f7931a;
        int i = b.f7933a[collageViewModel.I().b.getValue().ordinal()];
        int i2 = 1;
        if (i == 1) {
            i2 = 0;
        } else if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int size = collageViewModel.I().c.getValue().size();
        int a2 = a(m84);
        if (a2 < 3000 || a2 >= 4000) {
            switch (a2) {
                case 1001:
                    a2 = 3001;
                    break;
                case 1002:
                    a2 = 3002;
                    break;
                case 1003:
                    a2 = 3003;
                    break;
                case 1004:
                    a2 = 3004;
                    break;
                case 1005:
                    a2 = 3005;
                    break;
                case 1006:
                    a2 = 3006;
                    break;
                case 1007:
                    a2 = 3007;
                    break;
                case 1008:
                    a2 = 3008;
                    break;
                case 1009:
                    a2 = 3009;
                    break;
                case 1010:
                    a2 = 3010;
                    break;
                case 1011:
                    a2 = 3011;
                    break;
                case 1012:
                    a2 = 3012;
                    break;
                case 1013:
                    a2 = 3013;
                    break;
                case 1014:
                    a2 = 3014;
                    break;
                case 1015:
                    a2 = 3015;
                    break;
                case 1016:
                    a2 = 3016;
                    break;
                default:
                    a2 = 3000;
                    break;
            }
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, Dispatchers.getIO(), null, new p84(this, new a(i2, size, a2), null), 2, null);
    }
}
