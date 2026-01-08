package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.oplus.aiwidgets.sdk.data.AIWidgetInfo;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.business_lib.util.ShareUtils;
import com.oplus.gallery.sharepage.R$plurals;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import java.util.stream.Collectors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIWidgetsHelper.kt */
@SuppressLint({"StaticFieldLeak"})
@SourceDebugExtension({"SMAP\nAIWidgetsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIWidgetsHelper.kt\ncom/oplus/gallery/sharepage/sendbyapp/AIWidgetsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,361:1\n1#2:362\n1#2:376\n1864#3,3:363\n1603#3,9:366\n1855#3:375\n1856#3:377\n1612#3:378\n1855#3,2:379\n1855#3,2:381\n*S KotlinDebug\n*F\n+ 1 AIWidgetsHelper.kt\ncom/oplus/gallery/sharepage/sendbyapp/AIWidgetsHelper\n*L\n248#1:376\n225#1:363,3\n248#1:366,9\n248#1:375\n248#1:377\n248#1:378\n268#1:379,2\n322#1:381,2\n*E\n"})
/* loaded from: classes10.dex */
public final class pi {

    /* renamed from: a  reason: collision with root package name */
    public static bj f8514a;
    public static Long b;
    public static Long c;
    public static List<? extends ResolveInfo> d;
    public static List<AIWidgetInfo> e;
    public static ni f;
    public static Context g;
    public static a h;
    public static lsj<fue> i;
    public static Intent l;
    public static final Lazy j = LazyKt.lazy(c.INSTANCE);
    public static final Lazy k = LazyKt.lazy(d.INSTANCE);
    public static final Lazy m = LazyKt.lazy(b.INSTANCE);

    /* compiled from: AIWidgetsHelper.kt */
    /* loaded from: classes10.dex */
    public interface a {
        void a();
    }

    /* compiled from: AIWidgetsHelper.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(csd.b(34) && ShareUtils.h());
        }
    }

    /* compiled from: AIWidgetsHelper.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<Handler> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* compiled from: AIWidgetsHelper.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Handler> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(de3.a("AIWidgetsHelper").getLooper());
        }
    }

    public static void a() {
        d = null;
        e = null;
        ((Handler) j.getValue()).post(new oi());
    }

    public static final boolean b() {
        return ((Boolean) m.getValue()).booleanValue();
    }

    public static void c(Context context, lsj lsj, a aVar) {
        bj bjVar;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
        g = context.getApplicationContext();
        i = lsj;
        h = aVar;
        kg8.h("SHARE", "AIWidgetsHelper", "initAIWidgets.");
        Context context2 = g;
        if (context2 != null) {
            bjVar = new bj(context2, new vi(context2));
        } else {
            bjVar = null;
        }
        f8514a = bjVar;
    }

    public static boolean d(ResolveInfo resolveInfo) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(resolveInfo, "resolveInfo");
        if (!b()) {
            return false;
        }
        List<? extends ResolveInfo> list = d;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        for (ResolveInfo resolveInfo2 : list) {
            if (Intrinsics.areEqual(resolveInfo2, resolveInfo)) {
                kg8.i("AIWidgetsHelper", qi.INSTANCE, 2);
            } else {
                ActivityInfo activityInfo = resolveInfo2.activityInfo;
                if (activityInfo != null) {
                    Intrinsics.checkNotNull(activityInfo);
                    ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                    if (Intrinsics.areEqual(activityInfo, activityInfo2)) {
                        kg8.i("AIWidgetsHelper", ri.INSTANCE, 2);
                    } else {
                        Intrinsics.checkNotNull(activityInfo2);
                        if (!Intrinsics.areEqual(activityInfo.packageName, activityInfo2.packageName) || !Intrinsics.areEqual(activityInfo.name, activityInfo2.name)) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            kg8.c("AIWidgetsHelper", 3, new si(activityInfo2));
                        }
                    }
                }
            }
            z = true;
        }
        z = false;
        if (z) {
            return true;
        }
        return false;
    }

    public static void e(ResolveInfo resolveInfo, Bundle bundle) {
        boolean z;
        int i2;
        String str;
        Resources resources;
        String str2;
        ApplicationInfo applicationInfo;
        Intrinsics.checkNotNullParameter(resolveInfo, "resolveInfo");
        kg8.h("SHARE", "AIWidgetsHelper", "onItemClick, " + resolveInfo);
        List<AIWidgetInfo> list = e;
        if (list == null || list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            kg8.h("SHARE", "AIWidgetsHelper", "no ai widget");
        } else if (c != null) {
            List<AIWidgetInfo> list2 = e;
            ComponentName componentName = null;
            r5 = null;
            String str3 = null;
            ComponentName componentName2 = null;
            ComponentName componentName3 = null;
            if (list2 != null) {
                for (AIWidgetInfo aIWidgetInfo : list2) {
                    String aiServicePkgName = aIWidgetInfo.getAiServicePkgName();
                    ActivityInfo activityInfo = resolveInfo.activityInfo;
                    if (activityInfo == null || (applicationInfo = activityInfo.applicationInfo) == null) {
                        str2 = null;
                    } else {
                        str2 = applicationInfo.packageName;
                    }
                    if (Intrinsics.areEqual(aiServicePkgName, str2)) {
                        kg8.i("AIWidgetsHelper", new ti(aIWidgetInfo), 2);
                        break;
                    }
                }
            }
            aIWidgetInfo = null;
            if (aIWidgetInfo == null) {
                kg8.J("SHARE", "AIWidgetsHelper", 3, "onItemClick, aiWidget is null.", null);
                return;
            }
            lsj<fue> lsj = i;
            if (lsj != null) {
                AtomicInteger atomicInteger = lsj.h;
                i2 = lsj.h(false).size();
            } else {
                i2 = 0;
            }
            kg8.h("SHARE", "AIWidgetsHelper", "start, queryId: " + c + ", aiWidget: " + aIWidgetInfo + ", selectSize: " + i2);
            if (i2 > 0) {
                if (i2 > aIWidgetInfo.getMaxNum()) {
                    Context context = g;
                    if (!(context == null || (resources = context.getResources()) == null)) {
                        str3 = resources.getQuantityString(R$plurals.image_to_ai_selected_image_quantity_beyond, aIWidgetInfo.getMaxNum(), Integer.valueOf(aIWidgetInfo.getMaxNum()));
                    }
                    kim.h(str3);
                    return;
                }
                Long l2 = c;
                if (l2 != null) {
                    long longValue = l2.longValue();
                    bj bjVar = f8514a;
                    if (bjVar != null) {
                        if (bundle == null) {
                            bundle = new Bundle();
                        }
                        ArrayList arrayList = new ArrayList();
                        Intrinsics.checkNotNullParameter(aIWidgetInfo, "widgetInfo");
                        Intrinsics.checkNotNullParameter(bundle, "bundle");
                        Log.d("AIWidgets.AIWidgetsResolver", "start. queryId: " + longValue + ", widgetInfo: " + aIWidgetInfo);
                        boolean isEmpty = arrayList.isEmpty();
                        ArrayList arrayList2 = arrayList;
                        if (isEmpty) {
                            arrayList2 = bjVar.d.get(Long.valueOf(longValue));
                        }
                        if (arrayList2 == null) {
                            Log.w("AIWidgets.AIWidgetsResolver", "start: queryId " + longValue + " has no uriList");
                            return;
                        }
                        Context context2 = bjVar.f2383a;
                        String packageName = context2.getPackageName();
                        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                        Intrinsics.checkNotNullParameter(context2, "context");
                        Intrinsics.checkNotNullParameter(packageName, "pkg");
                        Intrinsics.checkNotNullParameter(aIWidgetInfo, "widgetInfo");
                        if (!an4.d) {
                            Log.d("TrackUtils", "trackClick init");
                            yhe.a(context2, null, "135000");
                            an4.d = true;
                        }
                        Log.d("TrackUtils", "trackClick: widgetInfo: " + aIWidgetInfo + ", pkg: " + packageName);
                        int widgetType = aIWidgetInfo.getWidgetType();
                        if (widgetType == 201) {
                            str = "picture_Convert_PDF";
                        } else if (widgetType == 301 || widgetType == 302) {
                            str = "file_Convert_PDF";
                        } else {
                            str = "";
                        }
                        yhe.b(context2, "135000", "13500002", "share_AI_Click", MapsKt.mutableMapOf(TuplesKt.to("AI_name", str), TuplesKt.to("pkg_name", packageName)));
                        int widgetType2 = aIWidgetInfo.getWidgetType();
                        if (widgetType2 == 201) {
                            Object collect = arrayList2.stream().map(new Function(yi.INSTANCE) { // from class: com.oplus.aiunit.vision.wi

                                /* renamed from: a  reason: collision with root package name */
                                public final /* synthetic */ Function1 f11702a;

                                {
                                    this.f11702a = r1;
                                }

                                @Override // java.util.function.Function
                                public final Object apply(Object obj) {
                                    Function1 function1 = this.f11702a;
                                    Intrinsics.checkNotNullParameter(function1, "$tmp0");
                                    return (Uri) function1.invoke(obj);
                                }
                            }).collect(Collectors.toList());
                            Intrinsics.checkNotNullExpressionValue(collect, "collect(...)");
                            List list3 = (List) collect;
                            if (true ^ list3.isEmpty()) {
                                try {
                                    Log.i("AIWidgets.AIWidgetsResolver", "startImageToPdf. uriList: " + list3);
                                    Intent intent = new Intent();
                                    String aiServiceComponent = aIWidgetInfo.getAiServiceComponent();
                                    if (aiServiceComponent != null) {
                                        componentName = new ComponentName(aIWidgetInfo.getAiServicePkgName(), aiServiceComponent);
                                    }
                                    intent.setComponent(componentName);
                                    intent.setAction("coloros.intent.action.PIC_PDF_CONVERT");
                                    intent.putExtra("extra_entrance_function", "pic_to_pdf");
                                    intent.putExtra("pic_uri_list", (Serializable) CollectionsKt___CollectionsKt.toCollection(list3, new ArrayList()));
                                    intent.addFlags(335544320);
                                    context2.startActivity(intent, bundle);
                                } catch (ActivityNotFoundException e2) {
                                    Log.e("AIWidgets.AIWidgetsResolver", "start image to pdf activity not found exception " + e2.getMessage());
                                }
                            }
                        } else if (widgetType2 == 301) {
                            Object collect2 = arrayList2.stream().map(new dgc(aj.INSTANCE, 2)).collect(Collectors.toList());
                            Intrinsics.checkNotNullExpressionValue(collect2, "collect(...)");
                            List list4 = (List) collect2;
                            if (true ^ list4.isEmpty()) {
                                try {
                                    Log.i("AIWidgets.AIWidgetsResolver", "start officeDoc to pdf uriList[0] " + list4.get(0));
                                    Intent intent2 = new Intent("android.intent.action.VIEW");
                                    String aiServiceComponent2 = aIWidgetInfo.getAiServiceComponent();
                                    if (aiServiceComponent2 != null) {
                                        componentName3 = new ComponentName(aIWidgetInfo.getAiServicePkgName(), aiServiceComponent2);
                                    }
                                    intent2.setComponent(componentName3);
                                    intent2.addFlags(335544320);
                                    String type = context2.getContentResolver().getType((Uri) list4.get(0));
                                    Log.d("AIWidgets.AIWidgetsResolver", "type: " + type);
                                    intent2.setDataAndType((Uri) list4.get(0), type);
                                    context2.startActivity(intent2, bundle);
                                } catch (ActivityNotFoundException e3) {
                                    Log.e("AIWidgets.AIWidgetsResolver", "start officeDoc to pdf activity not found exception " + e3.getMessage());
                                }
                            }
                        } else if (widgetType2 == 302) {
                            Object collect3 = arrayList2.stream().map(new cgc(zi.INSTANCE, 1)).collect(Collectors.toList());
                            Intrinsics.checkNotNullExpressionValue(collect3, "collect(...)");
                            List list5 = (List) collect3;
                            if (!list5.isEmpty()) {
                                try {
                                    Log.i("AIWidgets.AIWidgetsResolver", "start appleDoc to pdf, uriList[0] " + list5.get(0));
                                    Intent intent3 = new Intent();
                                    String aiServiceComponent3 = aIWidgetInfo.getAiServiceComponent();
                                    if (aiServiceComponent3 != null) {
                                        componentName2 = new ComponentName(aIWidgetInfo.getAiServicePkgName(), aiServiceComponent3);
                                    }
                                    intent3.setComponent(componentName2);
                                    intent3.setAction("oplus.intent.action.IWORK_CONVERT_PDF");
                                    intent3.setDataAndType((Uri) list5.get(0), context2.getContentResolver().getType((Uri) list5.get(0)));
                                    intent3.setFlags(1);
                                    intent3.setFlags(2);
                                    intent3.addFlags(335544320);
                                    context2.startActivity(intent3, bundle);
                                } catch (ActivityNotFoundException e4) {
                                    Log.e("AIWidgets.AIWidgetsResolver", "start appleDoc to pdf activity not found exception " + e4.getMessage());
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public static void f() {
        kg8.h("SHARE", "AIWidgetsHelper", "release.");
        c = null;
        l = null;
        f = null;
        d = null;
        e = null;
        ((Handler) j.getValue()).removeCallbacksAndMessages(null);
        Long l2 = b;
        if (l2 != null) {
            long longValue = l2.longValue();
            bj bjVar = f8514a;
            if (bjVar != null) {
                bjVar.a(longValue);
            }
        }
        b = null;
        bj bjVar2 = f8514a;
        if (bjVar2 != null) {
            synchronized (bjVar2) {
                if (bjVar2.c != null) {
                    bjVar2.c = null;
                    bjVar2.f2383a.unbindService(bjVar2.g);
                }
                if (!bjVar2.e.isEmpty()) {
                    for (Map.Entry<Long, AtomicLong> entry : bjVar2.e.entrySet()) {
                        bjVar2.a(entry.getKey().longValue());
                    }
                    bjVar2.e.clear();
                }
                bjVar2.d.clear();
                ((ExecutorService) bjVar2.f.getValue()).shutdown();
                Log.d("AIWidgets.AIWidgetsResolver", "service released");
            }
        }
        f8514a = null;
        h = null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x0095  */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void g(android.content.Intent r11) {
        /*
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "requestWidgetsAsync pre check"
            java.lang.String r1 = "SHARE"
            java.lang.String r2 = "AIWidgetsHelper"
            com.oplus.aiunit.vision.kg8.h(r1, r2, r0)
            java.lang.String r0 = r11.getType()
            java.lang.String r3 = "image/*"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            r3 = 3
            r4 = 0
            r5 = 0
            r6 = 1
            if (r0 != 0) goto L_0x0038
            java.lang.String r0 = "requestWidgetsAsync. not all image."
            com.oplus.aiunit.vision.kg8.J(r1, r2, r3, r0, r4)
            java.util.List<com.oplus.aiwidgets.sdk.data.AIWidgetInfo> r0 = com.oplus.aiunit.vision.pi.e
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L_0x002f
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0030
        L_0x002f:
            r5 = r6
        L_0x0030:
            if (r5 != 0) goto L_0x0035
            a()
        L_0x0035:
            com.oplus.aiunit.vision.pi.l = r11
            return
        L_0x0038:
            android.content.Intent r0 = com.oplus.aiunit.vision.pi.l
            if (r0 == 0) goto L_0x009b
            java.lang.String r7 = "extra_path_array"
            java.util.ArrayList r0 = r0.getStringArrayListExtra(r7)
            java.util.ArrayList r7 = r11.getStringArrayListExtra(r7)
            if (r0 == 0) goto L_0x0051
            int r8 = r0.size()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            goto L_0x0052
        L_0x0051:
            r8 = r4
        L_0x0052:
            if (r7 == 0) goto L_0x005d
            int r9 = r7.size()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            goto L_0x005e
        L_0x005d:
            r9 = r4
        L_0x005e:
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
            if (r8 != 0) goto L_0x0065
            goto L_0x008f
        L_0x0065:
            if (r7 == 0) goto L_0x0093
            java.util.Iterator r7 = r7.iterator()
            r8 = r5
        L_0x006c:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L_0x0093
            java.lang.Object r9 = r7.next()
            int r10 = r8 + 1
            if (r8 >= 0) goto L_0x007d
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L_0x007d:
            java.lang.String r9 = (java.lang.String) r9
            if (r0 == 0) goto L_0x0088
            java.lang.Object r8 = r0.get(r8)
            java.lang.String r8 = (java.lang.String) r8
            goto L_0x0089
        L_0x0088:
            r8 = r4
        L_0x0089:
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
            if (r8 != 0) goto L_0x0091
        L_0x008f:
            r5 = r6
            goto L_0x0093
        L_0x0091:
            r8 = r10
            goto L_0x006c
        L_0x0093:
            if (r5 != 0) goto L_0x009b
            java.lang.String r11 = "requestWidgetsAsync. images not changed."
            com.oplus.aiunit.vision.kg8.J(r1, r2, r3, r11, r4)
            return
        L_0x009b:
            com.oplus.aiunit.vision.pi.l = r11
            java.lang.Long r11 = com.oplus.aiunit.vision.pi.b
            if (r11 != 0) goto L_0x00a9
            com.oplus.aiunit.vision.ni r11 = new com.oplus.aiunit.vision.ni
            r11.<init>()
            com.oplus.aiunit.vision.pi.f = r11
            goto L_0x00ac
        L_0x00a9:
            h()
        L_0x00ac:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pi.g(android.content.Intent):void");
    }

    public static void h() {
        ((Handler) k.getValue()).post(new g97(1));
    }
}
