package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.os.Parcel;
import androidx.core.view.WindowInsetsCompat;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.gallery.basebiz.sidepane.SidePaneState;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ISidePaneAccessor.kt */
@SourceDebugExtension({"SMAP\nISidePaneAccessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ISidePaneAccessor.kt\ncom/oplus/gallery/basebiz/sidepane/ISidePaneAccessorKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,150:1\n1#2:151\n*E\n"})
/* loaded from: classes8.dex */
public class hma implements dea {
    public static void b(Parcel parcel, int i) {
        int dataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(dataPosition - i);
        parcel.setDataPosition(dataPosition);
    }

    public static final String c(byte[] bArr) {
        Charset forName = Charset.forName(UCHeaderHelperV2.UTF_8);
        Intrinsics.checkNotNullExpressionValue(forName, "Charset.forName(\"utf-8\")");
        return new String(bArr, forName);
    }

    public static final void d(fma fma, Context context, boolean z) {
        boolean z2;
        boolean z3 = false;
        if (context != null) {
            z2 = COUIDarkModeUtil.isNightMode(context);
        } else {
            z2 = false;
        }
        if (!z2 && (i(fma) || !z)) {
            z3 = true;
        }
        if (fma != null) {
            fma.e(z3);
        }
    }

    public static final String e(yca yca) {
        Intrinsics.checkNotNullParameter(yca, "<this>");
        String str = yca.getTaskConfigStrategy().a().c;
        return yca.getId() + str;
    }

    public static final int f(fma fma) {
        if (fma != null) {
            return fma.d();
        }
        return 0;
    }

    public static final boolean g(fma fma) {
        SidePaneState f;
        if (fma == null || (f = fma.f()) == null) {
            return false;
        }
        return f.isClose();
    }

    public static final boolean h(fma fma) {
        SidePaneState f;
        if (fma == null || (f = fma.f()) == null) {
            return false;
        }
        return f.isFlat();
    }

    public static final boolean i(fma fma) {
        SidePaneState f;
        if (fma == null || (f = fma.f()) == null) {
            return false;
        }
        return f.isOpen();
    }

    public static final boolean j(fma fma) {
        if (fma != null) {
            return fma.c();
        }
        return false;
    }

    public static final boolean k(fma fma) {
        SidePaneState f;
        if (fma == null || (f = fma.f()) == null) {
            return false;
        }
        return f.isVisible();
    }

    public static final String l(String str) {
        return que.b.a(str);
    }

    public static final String m(Activity activity) {
        Intrinsics.checkParameterIsNotNull(activity, "$this$name");
        if (activity instanceof wnm) {
            String b = ((wnm) activity).b();
            Intrinsics.checkExpressionValueIsNotNull(b, "this.screenName");
            return b;
        }
        String name = activity.getClass().getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "this.javaClass.name");
        return name;
    }

    public static final String p(String str) {
        Intrinsics.checkNotNullParameter(str, "region");
        String str2 = b1a.f2180a;
        return b1a.f2180a;
    }

    public static final List q() {
        String str = b1a.f2180a;
        return CollectionsKt.listOf(b1a.f2180a);
    }

    @Override // com.oplus.aiunit.vision.dea
    public boolean a() {
        return true;
    }

    public void o(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
    }

    public void n() {
    }
}
