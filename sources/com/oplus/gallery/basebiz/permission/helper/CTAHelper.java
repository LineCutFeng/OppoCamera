package com.oplus.gallery.basebiz.permission.helper;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.coui.appcompat.theme.COUIThemeUtils;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.joj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.ps7;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.vid;
import com.oplus.aiunit.vision.z7j;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.support.appcompat.R$attr;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CTAHelper.kt */
@SourceDebugExtension({"SMAP\nCTAHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CTAHelper.kt\ncom/oplus/gallery/basebiz/permission/helper/CTAHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,557:1\n1855#2,2:558\n*S KotlinDebug\n*F\n+ 1 CTAHelper.kt\ncom/oplus/gallery/basebiz/permission/helper/CTAHelper\n*L\n308#1:558,2\n*E\n"})
/* loaded from: classes8.dex */
public final class CTAHelper {
    public static boolean c;
    public static boolean d;
    public static joj e;
    public static boolean f;

    /* renamed from: a  reason: collision with root package name */
    public static final Handler f13463a = new Handler(Looper.getMainLooper());
    public static boolean b = true;
    public static boolean g = true;
    public static final WeakHashMap<Activity, View> h = new WeakHashMap<>();
    public static final WeakHashMap<Activity, Boolean> i = new WeakHashMap<>();
    public static final ConcurrentHashMap<b, Integer> j = new ConcurrentHashMap<>();

    /* compiled from: CTAHelper.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/basebiz/permission/helper/CTAHelper$CTARegion;", "", "(Ljava/lang/String;I)V", "REGION_CHINA", "REGION_OTHER", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class CTARegion extends Enum<CTARegion> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CTARegion[] $VALUES;
        public static final CTARegion REGION_CHINA = new CTARegion("REGION_CHINA", 0);
        public static final CTARegion REGION_OTHER = new CTARegion("REGION_OTHER", 1);

        private static final /* synthetic */ CTARegion[] $values() {
            return new CTARegion[]{REGION_CHINA, REGION_OTHER};
        }

        static {
            CTARegion[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private CTARegion(String str, int i) {
        }

        public static EnumEntries<CTARegion> getEntries() {
            return $ENTRIES;
        }

        public static CTARegion valueOf(String str) {
            return (CTARegion) Enum.valueOf(CTARegion.class, str);
        }

        public static CTARegion[] values() {
            return (CTARegion[]) $VALUES.clone();
        }
    }

    /* compiled from: CTAHelper.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/basebiz/permission/helper/CTAHelper$CTAUserOp;", "", "(Ljava/lang/String;I)V", "OP_PERMITTED", "OP_CANCELED", "OP_BACK", "basebiz_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class CTAUserOp extends Enum<CTAUserOp> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CTAUserOp[] $VALUES;
        public static final CTAUserOp OP_PERMITTED = new CTAUserOp("OP_PERMITTED", 0);
        public static final CTAUserOp OP_CANCELED = new CTAUserOp("OP_CANCELED", 1);
        public static final CTAUserOp OP_BACK = new CTAUserOp("OP_BACK", 2);

        private static final /* synthetic */ CTAUserOp[] $values() {
            return new CTAUserOp[]{OP_PERMITTED, OP_CANCELED, OP_BACK};
        }

        static {
            CTAUserOp[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private CTAUserOp(String str, int i) {
        }

        public static EnumEntries<CTAUserOp> getEntries() {
            return $ENTRIES;
        }

        public static CTAUserOp valueOf(String str) {
            return (CTAUserOp) Enum.valueOf(CTAUserOp.class, str);
        }

        public static CTAUserOp[] values() {
            return (CTAUserOp[]) $VALUES.clone();
        }
    }

    /* compiled from: CTAHelper.kt */
    /* loaded from: classes8.dex */
    public interface a {
        void b();

        void f(CTAUserOp cTAUserOp, CTARegion cTARegion, int i);
    }

    /* compiled from: CTAHelper.kt */
    /* loaded from: classes8.dex */
    public interface b {
        void onDismiss();

        void onShow();
    }

    /* compiled from: CTAHelper.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13464a;

        static {
            int[] iArr = new int[CTARegion.values().length];
            try {
                iArr[CTARegion.REGION_CHINA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CTARegion.REGION_OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f13464a = iArr;
        }
    }

    /* compiled from: CTAHelper.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        final /* synthetic */ String $callPackage;
        final /* synthetic */ String $permission;
        final /* synthetic */ PackageManager $pm;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(PackageManager packageManager, String str, String str2) {
            super(0);
            this.$pm = packageManager;
            this.$permission = str;
            this.$callPackage = str2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.$pm.checkPermission(this.$permission, this.$callPackage) == 0);
        }
    }

    /* compiled from: CTAHelper.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[isPermissionDialogShowing] isIntegrate=" + CTAHelper.c + " isExport=" + CTAHelper.d;
        }
    }

    public static final void a(BaseActivity baseActivity) {
        WeakHashMap<Activity, View> weakHashMap = h;
        View view = weakHashMap.get(baseActivity);
        if (view == null || view.getParent() == null) {
            m(baseActivity);
            FrameLayout frameLayout = new FrameLayout(baseActivity);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.setBackground(new ColorDrawable(COUIThemeUtils.getThemeAttrColor(baseActivity, R$attr.couiColorBackgroundWithCard)));
            View decorView = baseActivity.getWindow().getDecorView();
            Intrinsics.checkNotNull(decorView, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) decorView).addView(frameLayout);
            weakHashMap.put(baseActivity, frameLayout);
        }
    }

    public static final void b(CTARegion cTARegion, boolean z) {
        int i2 = c.f13464a[cTARegion.ordinal()];
        if (i2 == 1) {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            r8j.h(context, null, "use_network_remind", z);
            vid.h(z);
        } else if (i2 == 2) {
            z7j.b = false;
            Context context2 = zt4.f13129a;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context2 = null;
            }
            r8j.h(context2, null, "pref_runtime_permission_alert_first_show", z7j.e());
            Context context3 = zt4.f13129a;
            if (context3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context3 = null;
            }
            r8j.h(context3, null, "use_network_remind", z);
            vid.h(z);
        }
    }

    @JvmStatic
    public static final boolean c(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "permission");
        if (context == null || str2 == null) {
            return false;
        }
        return ((Boolean) qi8.b("CTAHelper#checkPermission", new d(context.getPackageManager(), str, str2))).booleanValue();
    }

    public static void d() {
        Set<b> keySet = j.keySet();
        Intrinsics.checkNotNullExpressionValue(keySet, "<get-keys>(...)");
        for (b bVar : keySet) {
            if (j()) {
                bVar.onShow();
            } else {
                bVar.onDismiss();
            }
        }
    }

    @JvmStatic
    public static final boolean e(Context context, String str) {
        if (ps7.h()) {
            if (!k()) {
                return false;
            }
            kg8.e(str, "query permission is not allow , should show PrivacyPolicyAlert: true", null);
            return true;
        } else if (z7j.d(context)) {
            return false;
        } else {
            kg8.e(str, "query permission is not allow , PermissionEnable :false", null);
            return true;
        }
    }

    @JvmStatic
    public static final void f() {
        boolean z;
        Context context = zt4.f13129a;
        Context context2 = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        String[] strArr = z7j.f12874a;
        z7j.b = r8j.b(context, null, "pref_runtime_permission_alert_first_show", true);
        z7j.d = true;
        Context context3 = zt4.f13129a;
        if (context3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context3 = null;
        }
        if (r8j.b(context3, null, "use_network_remind", false) && !i()) {
            Context context4 = zt4.f13129a;
            if (context4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context4 = null;
            }
            if (!r8j.b(context4, null, "cta_has_not_show_history_close_network_status", false)) {
                vid.h(true);
            }
        }
        if (bq4.e("is_region_cn", false, 6)) {
            Context context5 = zt4.f13129a;
            if (context5 != null) {
                context2 = context5;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            z = r8j.b(context2, "privacy_policy_alert", "privacy_policy_alert_should_show", true);
        } else {
            Context context6 = zt4.f13129a;
            if (context6 != null) {
                context2 = context6;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            z = r8j.b(context2, "privacy_policy_alert", "export_privacy_policy_alert_should_show", true);
        }
        b = z;
        f = true;
    }

    @JvmStatic
    public static final boolean g(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "key");
        boolean b2 = r8j.b(context, "privacy_policy_alert", str, true);
        b = b2;
        return b2;
    }

    public static boolean h() {
        if (!f) {
            f();
        }
        if (ps7.h()) {
            return b;
        }
        return z7j.e();
    }

    @JvmStatic
    public static final boolean i() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        return r8j.b(context, null, "has_show_cta_history", false);
    }

    @JvmStatic
    public static final boolean j() {
        kg8.i("CTAHelper", e.INSTANCE, 2);
        if (c || d) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean k() {
        if (!f) {
            f();
        }
        return b;
    }

    public static void l(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "listener");
        ConcurrentHashMap<b, Integer> concurrentHashMap = j;
        if (concurrentHashMap.containsKey(bVar)) {
            kg8.e("CTAHelper", "registerPermissionDialogStateListener, already add this listener", null);
            return;
        }
        concurrentHashMap.put(bVar, -1);
        kg8.e("CTAHelper", "registerPermissionDialogStateListener: ".concat(bVar.getClass().getSimpleName()), null);
        d();
    }

    public static void m(BaseActivity baseActivity) {
        ViewGroup viewGroup;
        View remove = h.remove(baseActivity);
        if (remove != null) {
            ViewParent parent = remove.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.removeView(remove);
            }
        }
    }

    @JvmStatic
    public static final void n(boolean z) {
        kg8.e("CTAHelper", "setCTAStatus, isOk = " + z + ", isCheck = true", null);
        vid.h(z);
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        r8j.h(context, null, "cta_dialog_not_remind_again", true);
        o();
    }

    @JvmStatic
    public static final void o() {
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        r8j.h(context, null, "has_show_cta_history", true);
    }

    public static void p(b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "listener");
        ConcurrentHashMap<b, Integer> concurrentHashMap = j;
        if (!concurrentHashMap.containsKey(bVar)) {
            kg8.e("CTAHelper", "unregisterPermissionDialogStateListener, listener do not exist", null);
            return;
        }
        concurrentHashMap.remove(bVar);
        kg8.e("CTAHelper", "unregisterPermissionDialogStateListener: ".concat(bVar.getClass().getSimpleName()), null);
    }
}
