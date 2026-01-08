package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.aiunit.vision.bj;
import com.oplus.aiunit.vision.cka;
import com.oplus.aiwidgets.sdk.IAIWidgetProvider;
import com.oplus.aiwidgets.sdk.data.AIWidgetInfo;
import com.oplus.aiwidgets.sdk.data.AIWidgetMessage;
import com.oplus.aiwidgets.sdk.data.AIWidgetResponse;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.sharepage.sendbyapp.AIWidgetsHelper$getAIWidgetsToResolver$resolveInfo$1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AIWidgetsHelper.kt */
/* loaded from: classes10.dex */
public final class vi implements wla {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f11271a;

    /* compiled from: AIWidgetsHelper.kt */
    @SourceDebugExtension({"SMAP\nAIWidgetsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIWidgetsHelper.kt\ncom/oplus/gallery/sharepage/sendbyapp/AIWidgetsHelper$initAIWidgets$1$1$onServiceConnected$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,361:1\n1549#2:362\n1620#2,3:363\n*S KotlinDebug\n*F\n+ 1 AIWidgetsHelper.kt\ncom/oplus/gallery/sharepage/sendbyapp/AIWidgetsHelper$initAIWidgets$1$1$onServiceConnected$1\n*L\n169#1:362\n169#1:363,3\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class a implements cka {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Context f11272a;

        public a(Context context) {
            this.f11272a = context;
        }

        @Override // com.oplus.aiunit.vision.cka
        public final void onAbort(long j, AIWidgetMessage aIWidgetMessage) {
            kg8.h("SHARE", "AIWidgetsHelper", "onAbort. sessionId: " + j + ", message: " + aIWidgetMessage);
            Long l = pi.c;
            if (l != null && l.longValue() == j) {
                pi.a();
                return;
            }
            kg8.h("SHARE", "AIWidgetsHelper", "newSession: " + pi.c + ", curQuerySession: " + j);
        }

        @Override // com.oplus.aiunit.vision.cka
        public final void onComplete(long j, AIWidgetMessage aIWidgetMessage) {
            kg8.h("SHARE", "AIWidgetsHelper", "onComplete. sessionId: " + j + ", message: " + aIWidgetMessage);
            Long l = pi.c;
            if (l != null && l.longValue() == j) {
                pi.a();
                return;
            }
            kg8.h("SHARE", "AIWidgetsHelper", "newSession: " + pi.c + ", curQuerySession: " + j);
        }

        @Override // com.oplus.aiunit.vision.cka
        public final void onError(int i) {
            kg8.h("SHARE", "AIWidgetsHelper", "onError, errorCode: " + i);
            pi.a();
        }

        @Override // com.oplus.aiunit.vision.cka
        public final void onRefresh() {
            kg8.h("SHARE", "AIWidgetsHelper", "onRefresh");
            pi.h();
        }

        @Override // com.oplus.aiunit.vision.cka
        public final void onResponse(long j, List<AIWidgetInfo> list, List<AIWidgetResponse> list2) {
            String str;
            String str2;
            String str3;
            kg8.h("SHARE", "AIWidgetsHelper", "onResponse, AIWidgetInfoList: " + list + ", AIWidgetResponses: " + list2);
            Long l = pi.c;
            if (l != null && l.longValue() == j) {
                ArrayList arrayList = null;
                if (list != null) {
                    List<AIWidgetInfo> list3 = list;
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                    for (AIWidgetInfo aIWidgetInfo : list3) {
                        AIWidgetsHelper$getAIWidgetsToResolver$resolveInfo$1 aIWidgetsHelper$getAIWidgetsToResolver$resolveInfo$1 = new AIWidgetsHelper$getAIWidgetsToResolver$resolveInfo$1(aIWidgetInfo, this.f11272a);
                        ActivityInfo activityInfo = new ActivityInfo();
                        Bundle extra = aIWidgetInfo.getExtra();
                        if (extra != null) {
                            str = extra.getString("show_activity_name");
                        } else {
                            str = null;
                        }
                        activityInfo.name = str;
                        Bundle extra2 = aIWidgetInfo.getExtra();
                        if (extra2 != null) {
                            str2 = extra2.getString("show_pkg");
                        } else {
                            str2 = null;
                        }
                        activityInfo.packageName = str2;
                        activityInfo.enabled = true;
                        activityInfo.exported = true;
                        activityInfo.permission = null;
                        ApplicationInfo applicationInfo = new ApplicationInfo();
                        activityInfo.applicationInfo = applicationInfo;
                        applicationInfo.packageName = aIWidgetInfo.getAiServicePkgName();
                        ApplicationInfo applicationInfo2 = activityInfo.applicationInfo;
                        Bundle extra3 = aIWidgetInfo.getWidgetIcon().getExtra();
                        if (extra3 != null) {
                            str3 = extra3.getString("app_name");
                        } else {
                            str3 = null;
                        }
                        applicationInfo2.name = str3;
                        activityInfo.applicationInfo.enabled = true;
                        ((ResolveInfo) aIWidgetsHelper$getAIWidgetsToResolver$resolveInfo$1).activityInfo = activityInfo;
                        arrayList2.add(aIWidgetsHelper$getAIWidgetsToResolver$resolveInfo$1);
                    }
                    arrayList = arrayList2;
                }
                pi.d = arrayList;
                pi.e = list;
                ((Handler) pi.j.getValue()).post(new ui());
                return;
            }
            kg8.h("SHARE", "AIWidgetsHelper", "newSession: " + pi.c + ", curQuerySession: " + j);
        }
    }

    public vi(Context context) {
        this.f11271a = context;
    }

    @Override // com.oplus.aiunit.vision.wla
    public final void onServiceConnected() {
        Long l;
        boolean z;
        long upVar;
        kg8.h("SHARE", "AIWidgetsHelper", "onServiceConnected");
        bj bjVar = pi.f8514a;
        if (bjVar != null) {
            a aVar = new a(this.f11271a);
            synchronized (bjVar) {
                Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
                IAIWidgetProvider iAIWidgetProvider = bjVar.c;
                if (iAIWidgetProvider == null) {
                    Log.e("AIWidgets.AIWidgetsResolver", "setup: aiWidgetProvider is null");
                } else {
                    try {
                        upVar = iAIWidgetProvider.setup(new cka(aVar) { // from class: com.oplus.aiwidgets.sdk.AIWidgetsResolver$registerCallback$clientId$1
                            final /* synthetic */ cka $callback;

                            {
                                this.$callback = r2;
                            }

                            @Override // com.oplus.aiwidgets.sdk.IAIWidgetResolverCallback, com.oplus.aiunit.vision.cka
                            public void onAbort(long j, AIWidgetMessage aIWidgetMessage) {
                                bj.this.d.remove(Long.valueOf(j));
                                this.$callback.onAbort(j, aIWidgetMessage);
                            }

                            @Override // com.oplus.aiwidgets.sdk.IAIWidgetResolverCallback, com.oplus.aiunit.vision.cka
                            public void onComplete(long j, AIWidgetMessage aIWidgetMessage) {
                                if (bj.this.d.remove(Long.valueOf(j)) != null) {
                                    this.$callback.onComplete(j, aIWidgetMessage);
                                }
                            }

                            @Override // com.oplus.aiwidgets.sdk.IAIWidgetResolverCallback, com.oplus.aiunit.vision.cka
                            public void onError(int i) {
                                bj.this.d.clear();
                                this.$callback.onError(i);
                            }

                            @Override // com.oplus.aiwidgets.sdk.IAIWidgetResolverCallback, com.oplus.aiunit.vision.cka
                            public void onRefresh() {
                                bj.this.d.clear();
                                this.$callback.onRefresh();
                            }

                            @Override // com.oplus.aiwidgets.sdk.IAIWidgetResolverCallback, com.oplus.aiunit.vision.cka
                            public void onResponse(long j, List<AIWidgetInfo> list, List<AIWidgetResponse> list2) {
                                if (bj.this.d.containsKey(Long.valueOf(j))) {
                                    this.$callback.onResponse(j, list, list2);
                                    return;
                                }
                                Enumeration<Long> keys = bj.this.d.keys();
                                Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
                                ArrayList list3 = Collections.list(keys);
                                Intrinsics.checkNotNullExpressionValue(list3, "list(...)");
                                String str = CollectionsKt___CollectionsKt.joinToString$default(list3, ",", "[", "]", 0, null, null, 56, null);
                                Log.w("AIWidgets.AIWidgetsResolver", "response ignored " + j + ", " + str);
                            }
                        });
                        if (upVar > 0) {
                            bjVar.e.put(Long.valueOf(upVar), new AtomicLong(upVar));
                        }
                        Log.d("AIWidgets.AIWidgetsResolver", "setup with " + upVar);
                    } catch (RemoteException e) {
                        String message = e.getMessage();
                        Log.e("AIWidgets.AIWidgetsResolver", "setup: error " + message);
                    }
                }
                upVar = -1;
            }
            l = Long.valueOf(upVar);
        } else {
            l = null;
        }
        pi.b = l;
        StringBuilder sb = new StringBuilder("has pendingJob: ");
        if (pi.f != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        kg8.h("SHARE", "AIWidgetsHelper", sb.toString());
        if (pi.f != null) {
            pi.h();
        }
    }

    @Override // com.oplus.aiunit.vision.wla
    public final void onServiceDisconnected() {
        kg8.h("SHARE", "AIWidgetsHelper", "onServiceDisconnected");
        pi.f();
    }
}
