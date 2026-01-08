package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.coui.appcompat.couiswitch.COUISwitch;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.oplus.aiunit.vision.a51;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.settingpage.R$id;
import com.oplus.gallery.settingpage.R$layout;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TravelPermissionManager.kt */
@SourceDebugExtension({"SMAP\nTravelPermissionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TravelPermissionManager.kt\ncom/oplus/gallery/settingpage/travel/TravelPermissionManager\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,437:1\n29#2:438\n29#2:440\n29#2:443\n81#3:439\n81#3:441\n81#3:444\n1#4:442\n*S KotlinDebug\n*F\n+ 1 TravelPermissionManager.kt\ncom/oplus/gallery/settingpage/travel/TravelPermissionManager\n*L\n104#1:438\n148#1:440\n420#1:443\n104#1:439\n148#1:441\n420#1:444\n*E\n"})
/* loaded from: classes10.dex */
public final class f0n {

    /* renamed from: a  reason: collision with root package name */
    public static a f3916a;

    /* compiled from: TravelPermissionManager.kt */
    /* loaded from: classes10.dex */
    public interface a {
    }

    /* compiled from: TravelPermissionManager.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ int $bgPermission;
        final /* synthetic */ Integer $mode;
        final /* synthetic */ String $pkg;
        final /* synthetic */ int $uid;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, Integer num, int i, int i2) {
            super(0);
            this.$pkg = str;
            this.$mode = num;
            this.$uid = i;
            this.$bgPermission = i2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "checkThirdAppLocatePermission. pkg: " + this.$pkg + ", mode: " + this.$mode + "， uid: " + this.$uid + ", bgPermission: " + this.$bgPermission;
        }
    }

    /* compiled from: TravelPermissionManager.kt */
    /* loaded from: classes10.dex */
    public static final class c extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Context f3917a;
        public final /* synthetic */ String b;
        public final /* synthetic */ ResolveInfo c;

        public c(Context context, String str, ResolveInfo resolveInfo) {
            this.f3917a = context;
            this.b = str;
            this.c = resolveInfo;
        }

        @Override // android.text.style.ClickableSpan
        public final void onClick(View view) {
            ActivityInfo activityInfo;
            Intrinsics.checkNotNullParameter(view, "widget");
            Intent intent = new Intent("com.android.settings.MANUFACTURER_APPLICATION_SETTING");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.setPackage(this.b);
            ResolveInfo resolveInfo = this.c;
            if (!(resolveInfo == null || (activityInfo = resolveInfo.activityInfo) == null)) {
                intent.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
            }
            this.f3917a.startActivity(intent);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public final void updateDrawState(TextPaint textPaint) {
            Intrinsics.checkNotNullParameter(textPaint, "ds");
            super.updateDrawState(textPaint);
            textPaint.setUnderlineText(false);
        }
    }

    public static void a(Context context) {
        if (context instanceof Activity) {
            Intent intent = new Intent("oplus.intent.action.deepthinker.THIRD_APPLICATION_PERMISSION_SWITCH_ACTIVITY");
            intent.setPackage("com.oplus.deepthinker");
            intent.putExtra("LocationContent", context.getString(R$string.smart_capability_cervices_desc));
            intent.putExtra("LocationRemind", context.getString(R$string.permission_not_always_allow_journey_desc));
            ((Activity) context).startActivityForResult(intent, 2);
        }
    }

    public static void b(Context context) {
        boolean g = g(context);
        boolean d = d(context);
        if (!g || !d) {
            View inflate = LayoutInflater.from(context).inflate(R$layout.albumsetpage_travel_aiblity_service_panel, (ViewGroup) null);
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(context);
            cOUIAlertDialogBuilder.setView(inflate);
            cOUIAlertDialogBuilder.mo84setTitle(com.oplus.gallery.settingpage.R$string.settingpage_travel_permission_dialog_title);
            cOUIAlertDialogBuilder.setPositiveButton(R$string.base_permission_statement_agree_and_use, (DialogInterface.OnClickListener) new DialogInterface.OnClickListener(context, g, d) { // from class: com.oplus.aiunit.vision.c0n

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ Context f2613a;
                public final /* synthetic */ boolean b;
                public final /* synthetic */ boolean c;

                {
                    this.f2613a = r1;
                    this.b = r2;
                    this.c = r3;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    Context context2 = this.f2613a;
                    Intrinsics.checkNotNullParameter(context2, "$context");
                    f0n.a(context2);
                    if (!this.b) {
                        f0n.h(1, context2);
                    }
                    if (!this.c) {
                        ContentResolver contentResolver = context2.getContentResolver();
                        Uri uri = a51.f.f1790a;
                        a51.f.b.b(contentResolver, "key_com_oplus_deepthinker", Integer.toString(1));
                    }
                }
            });
            cOUIAlertDialogBuilder.setNegativeButton(R$string.base_permission_statement_disagree, (DialogInterface.OnClickListener) new pfd(1));
            Button button = cOUIAlertDialogBuilder.show().getButton(-1);
            if (!g) {
                inflate.findViewById(R$id.ll_scene_service).setVisibility(0);
                TextView textView = (TextView) inflate.findViewById(R$id.tv_scene_service_desc);
                COUISwitch cOUISwitch = (COUISwitch) inflate.findViewById(R$id.switch_sceneservice);
                Pair e = e(context, "com.coloros.sceneservice");
                ((TextView) inflate.findViewById(R$id.tv_scene_service_name)).setText((CharSequence) e.getFirst());
                textView.setText((CharSequence) e.getSecond());
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                cOUISwitch.setChecked(true);
                cOUISwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(context, button) { // from class: com.oplus.aiunit.vision.d0n

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Context f3076a;
                    public final /* synthetic */ Button b;

                    {
                        this.f3076a = r1;
                        this.b = r2;
                    }

                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        Context context2 = this.f3076a;
                        Intrinsics.checkNotNullParameter(context2, "$context");
                        Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
                        boolean z2 = true;
                        if (z) {
                            f0n.h(1, context2);
                        } else {
                            f0n.h(0, context2);
                        }
                        Button button2 = this.b;
                        if (button2 != null) {
                            if (!f0n.g(context2) || !f0n.d(context2)) {
                                z2 = false;
                            }
                            button2.setEnabled(z2);
                        }
                    }
                });
            }
            if (!d) {
                inflate.findViewById(R$id.ll_deep_thinker).setVisibility(0);
                TextView textView2 = (TextView) inflate.findViewById(R$id.tv_deep_thinker_desc);
                COUISwitch cOUISwitch2 = (COUISwitch) inflate.findViewById(R$id.switch_deepthinker);
                cOUISwitch2.setChecked(true);
                cOUISwitch2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(context, button) { // from class: com.oplus.aiunit.vision.e0n

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Context f3499a;
                    public final /* synthetic */ Button b;

                    {
                        this.f3499a = r1;
                        this.b = r2;
                    }

                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                        Context context2 = this.f3499a;
                        Intrinsics.checkNotNullParameter(context2, "$context");
                        Intrinsics.checkNotNullParameter(compoundButton, "<anonymous parameter 0>");
                        boolean z2 = true;
                        if (z) {
                            ContentResolver contentResolver = context2.getContentResolver();
                            Uri uri = a51.f.f1790a;
                            a51.f.b.b(contentResolver, "key_com_oplus_deepthinker", Integer.toString(1));
                        } else {
                            ContentResolver contentResolver2 = context2.getContentResolver();
                            Uri uri2 = a51.f.f1790a;
                            a51.f.b.b(contentResolver2, "key_com_oplus_deepthinker", Integer.toString(0));
                        }
                        Button button2 = this.b;
                        if (button2 != null) {
                            if (!f0n.g(context2) || !f0n.d(context2)) {
                                z2 = false;
                            }
                            button2.setEnabled(z2);
                        }
                    }
                });
                Pair e2 = e(context, "com.oplus.deepthinker");
                ((TextView) inflate.findViewById(R$id.tv_deep_thinker_name)).setText((CharSequence) e2.getFirst());
                textView2.setText((CharSequence) e2.getSecond());
                textView2.setMovementMethod(LinkMovementMethod.getInstance());
            }
            if (!g && !d) {
                inflate.findViewById(R$id.divider).setVisibility(0);
            }
        } else if (!c(context, "com.oplus.deepthinker")) {
            a(context);
        } else if (c(context, "com.coloros.sceneservice")) {
            a aVar = f3916a;
            if (aVar != null) {
                ((joc) aVar).b(true);
            }
        } else if (context instanceof Activity) {
            Intent intent = new Intent("oplus.intent.action.sceneservice.REQUEST_ALL_PERMISSION");
            intent.setPackage("com.coloros.sceneservice");
            ((Activity) context).startActivityForResult(intent, 1);
        }
    }

    public static boolean c(Context context, String str) {
        Integer num;
        AppOpsManager appOpsManager;
        Integer num2 = null;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 0);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            num = Integer.valueOf(applicationInfo.uid);
        } catch (PackageManager.NameNotFoundException e) {
            kg8.m("TravelPermissionManager", 3, e, new i0n(str));
            num = null;
        }
        if (num == null) {
            return false;
        }
        int intValue = num.intValue();
        Object systemService = context.getSystemService("appops");
        if (systemService instanceof AppOpsManager) {
            appOpsManager = (AppOpsManager) systemService;
        } else {
            appOpsManager = null;
        }
        if (appOpsManager != null) {
            num2 = Integer.valueOf(appOpsManager.unsafeCheckOpNoThrow("android:fine_location", intValue, str));
        }
        int checkPermission = context.checkPermission("android.permission.ACCESS_BACKGROUND_LOCATION", Process.myPid(), intValue);
        kg8.c("TravelPermissionManager", 3, new b(str, num2, intValue, checkPermission));
        if (num2 != null && num2.intValue() == 0 && checkPermission == 0) {
            return true;
        }
        return false;
    }

    public static boolean d(Context context) {
        try {
            if (Integer.parseInt(a51.f.b.a(context.getContentResolver(), "key_com_oplus_deepthinker")) == 1) {
                return true;
            }
            return false;
        } catch (NumberFormatException unused) {
            throw new Settings.SettingNotFoundException("key_com_oplus_deepthinker");
        }
    }

    public static Pair e(Context context, String str) {
        Bundle bundle;
        Integer num;
        Integer num2;
        Integer num3;
        String str2;
        String str3;
        String str4;
        ActivityInfo activityInfo;
        Intent intent = new Intent("com.android.settings.MANUFACTURER_APPLICATION_SETTING");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setPackage(str);
        List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 128);
        Intrinsics.checkNotNullExpressionValue(queryIntentActivities, "queryIntentActivities(...)");
        ResolveInfo resolveInfo = (ResolveInfo) CollectionsKt.getOrNull(queryIntentActivities, 0);
        String str5 = null;
        if (resolveInfo == null || (activityInfo = resolveInfo.activityInfo) == null) {
            bundle = null;
        } else {
            bundle = activityInfo.metaData;
        }
        if (bundle != null) {
            num = Integer.valueOf(bundle.getInt("com.android.settings.summary"));
        } else {
            num = null;
        }
        if (bundle != null) {
            num2 = Integer.valueOf(bundle.getInt("com.android.settings.summary_jump_hint"));
        } else {
            num2 = null;
        }
        if (bundle != null) {
            num3 = Integer.valueOf(bundle.getInt("com.android.settings.title"));
        } else {
            num3 = null;
        }
        if (num != null) {
            str2 = f(context, num.intValue(), str);
        } else {
            str2 = null;
        }
        if (num2 != null) {
            str3 = f(context, num2.intValue(), str);
        } else {
            str3 = null;
        }
        if (num3 != null) {
            str5 = f(context, num3.intValue(), str);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(eq.a(str2, str3));
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(-65536);
        String str6 = "";
        if (str2 == null) {
            str4 = str6;
        } else {
            str4 = str2;
        }
        spannableStringBuilder.setSpan(foregroundColorSpan, str4.length(), (str2 + str3).length(), 17);
        c cVar = new c(context, str, resolveInfo);
        if (str2 != null) {
            str6 = str2;
        }
        spannableStringBuilder.setSpan(cVar, str6.length(), (str2 + str3).length(), 17);
        return new Pair(str5, spannableStringBuilder);
    }

    public static String f(Context context, int i, String str) {
        if (i == 0) {
            return "";
        }
        Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(str);
        Intrinsics.checkNotNullExpressionValue(resourcesForApplication, "getResourcesForApplication(...)");
        String string = resourcesForApplication.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static boolean g(Context context) {
        try {
            if (Integer.parseInt(a51.e.b.a(context.getContentResolver(), "key_com_coloros_sceneservice")) == 1) {
                return true;
            }
            return false;
        } catch (NumberFormatException unused) {
            throw new Settings.SettingNotFoundException("key_com_coloros_sceneservice");
        }
    }

    public static void h(int i, Context context) {
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = a51.e.f1789a;
        a51.e.b.b(contentResolver, "key_com_coloros_sceneservice", Integer.toString(i));
    }
}
