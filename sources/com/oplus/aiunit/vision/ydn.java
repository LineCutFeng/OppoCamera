package com.oplus.aiunit.vision;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoEditorUIConfig.kt */
/* loaded from: classes11.dex */
public final class ydn {

    /* renamed from: a  reason: collision with root package name */
    public static int f12519a;
    public static int b;

    /* compiled from: VideoEditorUIConfig.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes11.dex */
    public static final class a extends Enum<a> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a T0 = new a("T0", 0);
        public static final a T1 = new a("T1", 1);
        public static final a T2 = new a("T2", 2);

        private static final /* synthetic */ a[] $values() {
            return new a[]{T0, T1, T2};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private a(String str, int i) {
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* compiled from: VideoEditorUIConfig.kt */
    /* loaded from: classes11.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12520a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.T0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.T1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.T2.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f12520a = iArr;
        }
    }

    @JvmStatic
    public static final void a(BaseActivity baseActivity, View view, View view2, AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        Intrinsics.checkNotNullParameter(view, "leftEdgeView");
        Intrinsics.checkNotNullParameter(view2, "rightEdgeView");
        Intrinsics.checkNotNullParameter(bVar, "config");
        int d = d(bVar);
        int O0 = baseActivity.O0(false) + d;
        if (view.getWidth() != O0) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = O0;
            view.setLayoutParams(layoutParams);
        }
        int k1 = baseActivity.k1(false) + d;
        if (view2.getWidth() != k1) {
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            layoutParams2.width = k1;
            view2.setLayoutParams(layoutParams2);
        }
        f12519a = O0;
        b = k1;
    }

    @JvmStatic
    public static final void b(BaseActivity baseActivity, View view, View view2, AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        Intrinsics.checkNotNullParameter(view, "leftEdgeView");
        Intrinsics.checkNotNullParameter(view2, "rightEdgeView");
        Intrinsics.checkNotNullParameter(bVar, "config");
        int d = d(bVar);
        if (view.getWidth() != d) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = d;
            view.setLayoutParams(layoutParams);
        }
        if (view2.getWidth() != b) {
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            layoutParams2.width = d;
            view2.setLayoutParams(layoutParams2);
        }
        f12519a = d;
        b = d;
    }

    @JvmStatic
    public static final int c(a aVar, int i, int i2) {
        int i3;
        int i4 = b.f12520a[aVar.ordinal()];
        if (i4 == 1) {
            i3 = 4;
        } else if (i4 == 2) {
            i3 = 6;
        } else if (i4 == 3) {
            i3 = 8;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return (int) ((f(i, e(aVar), i2) * ((float) i3)) + ((float) ((i3 - 1) * 8)));
    }

    @JvmStatic
    public static final int d(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        Rect rect = ogj.f8043a;
        int q = ogj.q(bVar.f14055a.f14056a.intValue());
        AppUiResponder.c<Integer> cVar = bVar.f14055a;
        if (q >= 600 && ogj.q(cVar.f14056a.intValue()) < 840) {
            return ((Number) kw6.p.getValue()).intValue();
        }
        if (ogj.q(cVar.f14056a.intValue()) >= 840) {
            return ((Number) kw6.q.getValue()).intValue();
        }
        return 0;
    }

    @JvmStatic
    public static final int e(a aVar) {
        int i = b.f12520a[aVar.ordinal()];
        if (i == 1) {
            return 4;
        }
        if (i == 2) {
            return 8;
        }
        if (i == 3) {
            return 12;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static float f(int i, int i2, int i3) {
        return (((float) (i - i3)) - (((float) 8) * ((float) (i2 - 1)))) / ((float) i2);
    }

    @JvmStatic
    public static final int g(int i) {
        a aVar;
        int i2;
        if (i < 600) {
            aVar = a.T0;
        } else if (i < 840) {
            aVar = a.T1;
        } else {
            aVar = a.T2;
        }
        if (aVar == a.T0) {
            i2 = 0;
        } else {
            i2 = 48;
        }
        return c(aVar, i, i2);
    }

    @JvmStatic
    public static final int h(a aVar, int i, int i2) {
        int i3;
        int i4 = b.f12520a[aVar.ordinal()];
        if (i4 == 1) {
            i3 = 4;
        } else if (i4 == 2 || i4 == 3) {
            i3 = 8;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return (int) ((f(i, e(aVar), i2) * ((float) i3)) + ((float) ((i3 - 1) * 8)));
    }

    @JvmStatic
    public static final int i(float f, int i) {
        a aVar;
        if (i < 600) {
            aVar = a.T0;
        } else if (i < 840) {
            aVar = a.T1;
        } else {
            aVar = a.T2;
        }
        if (f < 1.0f) {
            return h(aVar, i, 0);
        }
        return c(aVar, i, 0);
    }

    @JvmStatic
    public static final float j(int i, AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (i == 1) {
            Rect rect = ogj.f8043a;
            if (ogj.q(bVar.f14055a.f14056a.intValue()) < 400 && ogj.q(bVar.b.f14056a.intValue()) < 400) {
                return 0.9f;
            }
        }
        if (i == 2) {
            Rect rect2 = ogj.f8043a;
            if (ogj.q(bVar.b.f14056a.intValue()) <= 540) {
                return 0.7f;
            }
        }
        return 1.0f;
    }

    @JvmStatic
    public static final int k(int i, Activity activity, AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(activity, "context");
        Intrinsics.checkNotNullParameter(bVar, "config");
        return l(activity.getResources().getDimensionPixelOffset(i), bVar, 2);
    }

    @JvmStatic
    public static final int l(int i, AppUiResponder.b bVar, int i2) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        return (int) (j(i2, bVar) * ((float) i));
    }
}
