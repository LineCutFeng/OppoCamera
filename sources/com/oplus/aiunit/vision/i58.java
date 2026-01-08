package com.oplus.aiunit.vision;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.basebiz.uikit.fragment.base.StackEntry;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: FragmentHelper.kt */
@SourceDebugExtension({"SMAP\nFragmentHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentHelper.kt\ncom/oplus/gallery/basebiz/helper/FragmentHelperKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,250:1\n1#2:251\n30#3,8:252\n30#3,8:260\n*S KotlinDebug\n*F\n+ 1 FragmentHelper.kt\ncom/oplus/gallery/basebiz/helper/FragmentHelperKt\n*L\n230#1:252,8\n236#1:260,8\n*E\n"})
/* loaded from: classes8.dex */
public final class i58 {

    /* renamed from: a */
    public static final int[] f5354a = {0, 0, 0, 0};

    public static final Fragment a(pkh pkh) {
        Class<?> a2;
        Intrinsics.checkNotNullParameter(pkh, "postCard");
        v6j b = u6j.f10683a.b(pkh);
        if (b == null || (a2 = b.a()) == null) {
            return null;
        }
        Object newInstance = a2.newInstance();
        Intrinsics.checkNotNull(newInstance, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        return (Fragment) newInstance;
    }

    public static final void b(FragmentManager fragmentManager, Fragment fragment, boolean z, String str, StackEntry stackEntry, Integer num, l58 l58) {
        String str2;
        Intrinsics.checkNotNullParameter(fragmentManager, "<this>");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(str, "localTag");
        Intrinsics.checkNotNullParameter(l58, "fragmentState");
        String str3 = null;
        BaseFragment baseFragment = null;
        if (z) {
            Lifecycle.State state = Lifecycle.State.RESUMED;
            if (stackEntry != null) {
                str2 = stackEntry.getTag();
            } else {
                str2 = null;
            }
            l58.c(str, state, str2, Lifecycle.State.STARTED);
            if (num != null) {
                int intValue = num.intValue();
                if (stackEntry != null) {
                    baseFragment = stackEntry.getFragment(fragmentManager);
                }
                fragment.setTargetFragment(baseFragment, intValue);
                return;
            }
            return;
        }
        Lifecycle.State state2 = Lifecycle.State.RESUMED;
        if (stackEntry != null) {
            str3 = stackEntry.getTag();
        }
        l58.c(str, state2, str3, state2);
    }

    public static final Fragment c(FragmentManager fragmentManager, Integer num, int i, Class<? extends BaseFragment> cls, String str, Integer num2, Bundle bundle, uaa uaa, boolean z, int[] iArr, int i2) {
        Intrinsics.checkNotNullParameter(fragmentManager, "<this>");
        Intrinsics.checkNotNullParameter(cls, "fragmentClass");
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(uaa, "localStack");
        Intrinsics.checkNotNullParameter(iArr, "anim");
        return d(str, cls, fragmentManager, uaa, bundle, i, z, num, true, iArr, num2, i2);
    }

    public static final Fragment d(String str, Class cls, FragmentManager fragmentManager, uaa uaa, Bundle bundle, int i, boolean z, Integer num, boolean z2, int[] iArr, Integer num2, int i2) {
        Intrinsics.checkNotNullParameter(fragmentManager, "<this>");
        Intrinsics.checkNotNullParameter(cls, "fragmentClass");
        Intrinsics.checkNotNullParameter(str, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(uaa, "localStack");
        Intrinsics.checkNotNullParameter(iArr, "anim");
        return (Fragment) qi8.b("FragmentHelper.start", new h58(str, cls, fragmentManager, uaa, bundle, i2, z, num2, z2, iArr, num, i));
    }

    public static Fragment e(FragmentManager fragmentManager, Integer num, int i, pkh pkh, String str, Integer num2, Bundle bundle, uaa uaa, boolean z, int[] iArr, int i2, int i3) {
        Integer num3;
        String str2;
        Integer num4;
        Bundle bundle2;
        boolean z2;
        int[] iArr2;
        int i4;
        Class<?> a2;
        if ((i3 & 1) != 0) {
            num3 = null;
        } else {
            num3 = num;
        }
        if ((i3 & 8) != 0) {
            str2 = "default_tag";
        } else {
            str2 = str;
        }
        if ((i3 & 16) != 0) {
            num4 = null;
        } else {
            num4 = num2;
        }
        if ((i3 & 32) != 0) {
            bundle2 = null;
        } else {
            bundle2 = bundle;
        }
        if ((i3 & 128) != 0) {
            z2 = false;
        } else {
            z2 = z;
        }
        if ((i3 & 256) != 0) {
            iArr2 = f5354a;
        } else {
            iArr2 = iArr;
        }
        if ((i3 & 512) != 0) {
            i4 = 0;
        } else {
            i4 = i2;
        }
        Intrinsics.checkNotNullParameter(fragmentManager, "<this>");
        Intrinsics.checkNotNullParameter(pkh, "postCard");
        Intrinsics.checkNotNullParameter(str2, TriggerEvent.NOTIFICATION_TAG);
        Intrinsics.checkNotNullParameter(uaa, "fragmentStack");
        Intrinsics.checkNotNullParameter(iArr2, "anim");
        v6j b = u6j.f10683a.b(pkh);
        if (b == null || (a2 = b.a()) == null) {
            return null;
        }
        return c(fragmentManager, num3, i, a2, str2, num4, bundle2, uaa, z2, iArr2, i4);
    }

    public static /* synthetic */ Fragment f(FragmentManager fragmentManager, Integer num, int i, Class cls, String str, Integer num2, Bundle bundle, uaa uaa, int[] iArr, int i2) {
        Integer num3;
        String str2;
        Integer num4;
        Bundle bundle2;
        boolean z;
        int[] iArr2;
        if ((i2 & 1) != 0) {
            num3 = null;
        } else {
            num3 = num;
        }
        if ((i2 & 8) != 0) {
            str2 = "default_tag";
        } else {
            str2 = str;
        }
        if ((i2 & 16) != 0) {
            num4 = null;
        } else {
            num4 = num2;
        }
        if ((i2 & 32) != 0) {
            bundle2 = null;
        } else {
            bundle2 = bundle;
        }
        if ((i2 & 128) != 0) {
            z = false;
        } else {
            z = true;
        }
        if ((i2 & 256) != 0) {
            iArr2 = f5354a;
        } else {
            iArr2 = iArr;
        }
        return c(fragmentManager, num3, i, cls, str2, num4, bundle2, uaa, z, iArr2, 0);
    }
}
