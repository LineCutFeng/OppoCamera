package com.oplus.aiunit.vision;

import android.app.Application;
import com.oplus.gallery.widgetpage.ui.cardwidget.item.WidgetView;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: WidgetViewGetter.kt */
/* loaded from: classes11.dex */
public final class m3o {

    /* renamed from: a  reason: collision with root package name */
    public static final m3o f7029a = new m3o();
    public static final ConcurrentHashMap<String, WeakReference<WidgetView>> b = new ConcurrentHashMap<>();

    /* compiled from: WidgetViewGetter.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function1<String, WeakReference<WidgetView>> {
        final /* synthetic */ Application $application;
        final /* synthetic */ String $widgetCode;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Application application, String str) {
            super(1);
            this.$application = application;
            this.$widgetCode = str;
        }

        public final WeakReference<WidgetView> invoke(String str) {
            Intrinsics.checkNotNullParameter(str, "it");
            kg8.e("WidgetViewManager", "getWidgetView: no ref, create", null);
            return new WeakReference<>(new WidgetView(this.$application, this.$widgetCode));
        }
    }

    public static WidgetView a(Application application, String str) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(str, "widgetCode");
        kg8.e("WidgetViewManager", "getWidgetView: " + str, null);
        ConcurrentHashMap<String, WeakReference<WidgetView>> concurrentHashMap = b;
        WidgetView widgetView = concurrentHashMap.computeIfAbsent(str, new l3o(new a(application, str), 0)).get();
        if (widgetView != null) {
            return widgetView;
        }
        kg8.e("WidgetViewManager", "getWidgetView: ref recycled, create", null);
        WidgetView widgetView2 = new WidgetView(application, str);
        concurrentHashMap.put(str, new WeakReference<>(widgetView2));
        return widgetView2;
    }
}
