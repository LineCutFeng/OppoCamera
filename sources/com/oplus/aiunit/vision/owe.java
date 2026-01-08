package com.oplus.aiunit.vision;

import android.app.NotificationManager;
import android.content.Context;
import com.oplus.gallery.basebiz.permission.helper.CTAHelper;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PermissionHelper.kt */
@SourceDebugExtension({"SMAP\nPermissionHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PermissionHelper.kt\ncom/oplus/gallery/basebiz/permission/helper/PermissionHelper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,147:1\n12313#2,2:148\n12271#2,2:150\n4117#2:152\n4217#2,2:153\n37#3,2:155\n*S KotlinDebug\n*F\n+ 1 PermissionHelper.kt\ncom/oplus/gallery/basebiz/permission/helper/PermissionHelper\n*L\n53#1:148,2\n58#1:150,2\n66#1:152\n66#1:153,2\n68#1:155,2\n*E\n"})
/* loaded from: classes8.dex */
public final class owe {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f8258a = LazyKt.lazy(a.INSTANCE);
    public static final Lazy b = LazyKt.lazy(b.INSTANCE);

    /* compiled from: PermissionHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String[]> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String[] invoke() {
            return z7j.f12874a;
        }
    }

    /* compiled from: PermissionHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_region_cn", false, 6));
        }
    }

    @JvmStatic
    public static final String[] a(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Object value = f8258a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        String[] strArr = (String[]) value;
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (context.checkSelfPermission(str) == 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static boolean b() {
        if (!((Boolean) b.getValue()).booleanValue() || bq4.d("authorize_access_media", false, true)) {
            return true;
        }
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        if (!CTAHelper.g(context, "privacy_policy_alert_should_show")) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean c() {
        boolean z;
        Context context = null;
        if (((Boolean) b.getValue()).booleanValue()) {
            Context context2 = zt4.f13129a;
            if (context2 != null) {
                context = context2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            z = CTAHelper.g(context, "privacy_policy_alert_should_show");
        } else {
            Context context3 = zt4.f13129a;
            if (context3 != null) {
                context = context3;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            z = CTAHelper.g(context, "export_privacy_policy_alert_should_show");
        }
        if (!z || !z7j.e()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object value = f8258a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        String[] strArr = (String[]) value;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(strArr, "permissions");
        int length = strArr.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                return true;
            }
            if (context.checkSelfPermission(strArr[i]) != 0) {
                z = false;
            }
            if (!z) {
                return false;
            }
            i++;
        }
    }

    @JvmStatic
    public static final boolean e(Context context) {
        NotificationManager notificationManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("notification");
        if (systemService instanceof NotificationManager) {
            notificationManager = (NotificationManager) systemService;
        } else {
            notificationManager = null;
        }
        if (notificationManager != null) {
            return notificationManager.areNotificationsEnabled();
        }
        return false;
    }

    @JvmStatic
    public static final boolean f() {
        if ((!ps7.h() || hh2.f()) && (ps7.h() || !z7j.e() || hh2.f())) {
            return false;
        }
        return true;
    }
}
