package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.standard_lib.file.utils.a;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PluginDialogContentUtils.kt */
@SourceDebugExtension({"SMAP\nPluginDialogContentUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PluginDialogContentUtils.kt\ncom/oplus/gallery/business_lib/util/PluginDialogContentUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n1#2:108\n*E\n"})
/* loaded from: classes8.dex */
public final class xdh {
    @JvmStatic
    public static final String a(Context context) {
        if (!NetworkMonitor.b()) {
            return "";
        }
        return "\n" + context.getString(R$string.base_download_using_mobile_data);
    }

    @JvmStatic
    public static final String b(Context context) {
        int i;
        boolean z;
        int i2;
        String A = a.A(20971520, context);
        if (NetworkMonitor.d) {
            i = NetworkMonitor.e;
        } else {
            i = -1;
        }
        Integer valueOf = Integer.valueOf(i);
        if (valueOf.intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            valueOf = null;
        }
        if (valueOf != null) {
            i2 = valueOf.intValue();
        } else {
            i2 = 300;
        }
        long j = (20971520 / ((long) 1000)) / ((long) i2);
        kg8.c("PluginDialogContentUtils", 3, new wdh(20971520, i2, j));
        int i3 = (int) ((j / ((long) 60)) + 1);
        return "\n" + context.getResources().getQuantityString(R$plurals.base_file_size_and_download_time, i3, A, Integer.valueOf(i3));
    }
}
