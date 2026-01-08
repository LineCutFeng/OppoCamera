package com.oplus.aiunit.vision;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.ArraySet;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.baidu.mapapi.http.HttpClient;
import com.oplus.gallery.foundation.uikit.broadcast.bus.ActionReceiver;
import com.oplus.gallery.foundation.uikit.broadcast.bus.ProxyReceiver;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt__StringBuilderJVMKt;
import org.apache.commons.io.FilenameUtils;

/* compiled from: BroadcastDispatcher.kt */
@SourceDebugExtension({"SMAP\nBroadcastDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastDispatcher.kt\ncom/oplus/gallery/foundation/uikit/broadcast/bus/BroadcastDispatcher\n+ 2 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,458:1\n32#2:459\n33#2:474\n372#3,7:460\n372#3,7:467\n372#3,7:475\n526#3:482\n511#3,6:483\n526#3:491\n511#3,6:492\n526#3:503\n511#3,6:504\n215#4,2:489\n215#4,2:498\n215#4,2:510\n215#4,2:514\n215#4,2:516\n215#4,2:518\n1855#5,2:500\n1855#5:502\n1856#5:512\n1#6:513\n*S KotlinDebug\n*F\n+ 1 BroadcastDispatcher.kt\ncom/oplus/gallery/foundation/uikit/broadcast/bus/BroadcastDispatcher\n*L\n94#1:459\n94#1:474\n95#1:460,7\n100#1:467,7\n105#1:475,7\n119#1:482\n119#1:483,6\n122#1:491\n122#1:492,6\n138#1:503\n138#1:504,6\n119#1:489,2\n122#1:498,2\n138#1:510,2\n430#1:514,2\n439#1:516,2\n450#1:518,2\n129#1:500,2\n137#1:502\n137#1:512\n*E\n"})
/* loaded from: classes9.dex */
public final class nf2 {
    public static volatile boolean j;

    /* renamed from: a  reason: collision with root package name */
    public static final nf2 f7573a = new nf2();
    public static final tgi b = new tgi();
    public static final LinkedHashMap c = new LinkedHashMap();
    public static final LinkedHashMap d = new LinkedHashMap();
    public static final LinkedHashMap e = new LinkedHashMap();
    public static final HandlerThread f = de3.a("BroadcastCoordinatorThread");
    public static final Handler g = new Handler(Looper.getMainLooper());
    public static final a h = new a();
    public static final Lazy i = LazyKt.lazy(c.INSTANCE);
    public static final b k = new b();

    /* compiled from: BroadcastDispatcher.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Handler {
        public a() {
            super(nf2.f.getLooper());
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            int i = message.what;
            Context context = null;
            if (i == 0) {
                nf2 nf2 = nf2.f7573a;
                synchronized (nf2) {
                    Object obj = message.obj;
                    if (obj instanceof qgi) {
                        nf2.b(nf2, (qgi) obj, message.arg1);
                        if (!nf2.j && nf2.b.b(null)) {
                            WeakReference<Context> weakReference = ((qgi) obj).f8985a.f9967a;
                            if (weakReference != null) {
                                context = weakReference.get();
                            }
                            if (context instanceof Activity) {
                                nf2.j = true;
                                nt ntVar = nt.f7752a;
                                nt.a(nf2.k);
                            }
                        }
                        if (bi8.i() == 1) {
                            nf2.a(nf2, "add receiver");
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
            } else if (i != 1) {
                super.handleMessage(message);
            } else {
                nf2 nf22 = nf2.f7573a;
                synchronized (nf22) {
                    Object obj2 = message.obj;
                    if (obj2 instanceof ske) {
                        tgi tgi = nf2.b;
                        if (tgi.b(((ske) obj2).b)) {
                            nf2.d((ske) obj2);
                            if (nf2.j && !tgi.b(null)) {
                                nf2.j = false;
                                nt ntVar2 = nt.f7752a;
                                nt.d(nf2.k);
                            }
                        }
                        tgi.a((ske) obj2);
                        if (bi8.i() == 1) {
                            nf2.a(nf22, "remove receiver");
                        }
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
            }
        }
    }

    /* compiled from: BroadcastDispatcher.kt */
    /* loaded from: classes9.dex */
    public static final class b extends smb {
        @Override // com.oplus.aiunit.vision.smb, com.oplus.aiunit.vision.nt.a
        public final void e(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(activity, "activity");
            nf2.f7573a.getClass();
            Intrinsics.checkNotNullParameter(activity, "context");
            nf2.j(new ske(new WeakReference(activity), null));
        }
    }

    /* compiled from: BroadcastDispatcher.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<ActivityManager> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final ActivityManager invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            Object systemService = context.getSystemService("activity");
            if (systemService instanceof ActivityManager) {
                return (ActivityManager) systemService;
            }
            return null;
        }
    }

    public static final void a(nf2 nf2, String str) {
        nf2.getClass();
        kg8.e("BroadcastBus", "====================<<dump from " + str + ">>======================", null);
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder("actionReceivers(");
        LinkedHashMap linkedHashMap = d;
        sb2.append(linkedHashMap.size());
        sb2.append("):");
        sb.append(sb2.toString());
        sb.append(HttpClient.NEWLINE);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            xs xsVar = (xs) entry.getKey();
            sb.append("actionReceiver=(" + xsVar.f12243a + ' ' + xsVar.b + ' ' + xsVar.c + ") isRegistered=" + ((ActionReceiver) entry.getValue()).d);
            sb.append(HttpClient.NEWLINE);
        }
        kg8.e("BroadcastBus", sb.toString(), null);
        StringsKt__StringBuilderJVMKt.clear(sb);
        StringBuilder sb3 = new StringBuilder("originalReceiverActions(");
        LinkedHashMap linkedHashMap2 = c;
        sb3.append(linkedHashMap2.size());
        sb3.append("):");
        sb.append(sb3.toString());
        sb.append(HttpClient.NEWLINE);
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            ske ske = (ske) entry2.getKey();
            Set set = (Set) entry2.getValue();
            sb.append("originalReceiver=(" + ske.b + " : " + ske.c + ") actions(" + set.size() + ") [");
            Appendable unused = CollectionsKt___CollectionsKt.joinTo$default(set, sb, null, null, null, 0, null, null, 126, null);
            sb.append("]");
            sb.append(HttpClient.NEWLINE);
        }
        kg8.e("BroadcastBus", sb.toString(), null);
        StringsKt__StringBuilderJVMKt.clear(sb);
        StringBuilder sb4 = new StringBuilder("proxyReceivers(");
        LinkedHashMap linkedHashMap3 = e;
        sb4.append(linkedHashMap3.size());
        sb4.append("):");
        sb.append(sb4.toString());
        sb.append(HttpClient.NEWLINE);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            ske ske2 = (ske) entry3.getKey();
            sb.append("proxyReceiver=(" + ske2.b + " : " + ske2.c + ") isRegistered=" + ((ProxyReceiver) entry3.getValue()).d);
            sb.append(HttpClient.NEWLINE);
        }
        kg8.e("BroadcastBus", sb.toString(), null);
        tgi tgi = b;
        StringBuilder sb5 = new StringBuilder();
        synchronized (tgi.f10345a) {
            sb5.append("receivers(" + tgi.f10345a.size() + "):");
            sb5.append(HttpClient.NEWLINE);
            for (Map.Entry entry4 : tgi.f10345a.entrySet()) {
                ArraySet arraySet = (ArraySet) entry4.getValue();
                sb5.append("act=" + ((String) entry4.getKey()) + " broadcastReceivers(" + arraySet.size() + ") [");
                Appendable unused2 = CollectionsKt___CollectionsKt.joinTo$default(arraySet, sb5, null, null, null, 0, null, null, 126, null);
                sb5.append("]");
                sb5.append(HttpClient.NEWLINE);
            }
            Unit unit = Unit.INSTANCE;
        }
        kg8.e("BroadcastBus", sb5.toString(), null);
        StringsKt__StringBuilderJVMKt.clear(sb5);
        synchronized (tgi.b) {
            sb5.append("pendingRemovals(" + tgi.b.size() + "):");
            sb5.append(HttpClient.NEWLINE);
            for (ske ske3 : tgi.b) {
                sb5.append("pendingRemovalOriginalReceiver=(" + ske3.b + " : " + ske3.c + ')');
                sb5.append(HttpClient.NEWLINE);
            }
            Unit unit2 = Unit.INSTANCE;
        }
        kg8.e("BroadcastBus", sb5.toString(), null);
    }

    public static final void b(nf2 nf2, qgi qgi, int i2) {
        boolean z;
        Context context;
        Sequence<String> sequence;
        Object obj;
        Context context2;
        nf2.getClass();
        Context context3 = null;
        if (TextUtils.isEmpty(qgi.f8985a.b)) {
            kg8.K("BroadcastDispatcher", "[handleRegisterReceiver] Host is null.", null);
            return;
        }
        ske ske = qgi.f8985a;
        if (ske.c == null) {
            kg8.K("BroadcastDispatcher", "[handleRegisterReceiver] Receiver is null.", null);
        } else if (!c(ske)) {
            kg8.K("BroadcastDispatcher", "[handleRegisterReceiver] Original receiver inactive.", null);
        } else {
            IntentFilter intentFilter = qgi.b;
            if (intentFilter.getPriority() == 0 && intentFilter.countActions() != 0 && intentFilter.countDataPaths() == 0 && intentFilter.countDataTypes() == 0 && intentFilter.countDataAuthorities() == 0 && intentFilter.countDataSchemes() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Iterator<String> actionsIterator = qgi.b.actionsIterator();
                if (actionsIterator != null) {
                    while (actionsIterator.hasNext()) {
                        String next = actionsIterator.next();
                        LinkedHashMap linkedHashMap = c;
                        ske ske2 = qgi.f8985a;
                        Object obj2 = linkedHashMap.get(ske2);
                        if (obj2 == null) {
                            obj2 = new LinkedHashSet();
                            linkedHashMap.put(ske2, obj2);
                        }
                        Intrinsics.checkNotNull(next);
                        ((Set) obj2).add(next);
                        xs xsVar = new xs(next, qgi.c, i2);
                        LinkedHashMap linkedHashMap2 = d;
                        Object obj3 = linkedHashMap2.get(xsVar);
                        if (obj3 == null) {
                            nf2 nf22 = f7573a;
                            nf22.getClass();
                            ActionReceiver actionReceiver = new ActionReceiver(xsVar, h, new of2(nf22));
                            linkedHashMap2.put(xsVar, actionReceiver);
                            obj3 = actionReceiver;
                        }
                        ActionReceiver actionReceiver2 = (ActionReceiver) obj3;
                        Intrinsics.checkNotNullParameter(qgi, "receiverData");
                        if (qgi.b.hasAction(actionReceiver2.f14049a.f12243a)) {
                            Iterator<String> categoriesIterator = qgi.b.categoriesIterator();
                            if (categoriesIterator == null || (sequence = SequencesKt.asSequence(categoriesIterator)) == null) {
                                sequence = SequencesKt.emptySequence();
                            }
                            synchronized (actionReceiver2) {
                                boolean addAll = CollectionsKt.addAll(actionReceiver2.f, sequence);
                                Iterator it = actionReceiver2.e.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        obj = null;
                                        break;
                                    }
                                    obj = it.next();
                                    if (Intrinsics.areEqual((qgi) obj, qgi)) {
                                        break;
                                    }
                                }
                                qgi qgi2 = (qgi) obj;
                                if (qgi2 != null) {
                                    WeakReference<Context> weakReference = qgi2.f8985a.f9967a;
                                    if (weakReference != null) {
                                        context2 = weakReference.get();
                                    } else {
                                        context2 = null;
                                    }
                                    if (context2 == null) {
                                        qgi2.f8985a.f9967a = qgi.f8985a.f9967a;
                                    }
                                    for (String str : sequence) {
                                        qgi2.b.addCategory(str);
                                    }
                                } else {
                                    actionReceiver2.e.add(qgi);
                                }
                                if (!actionReceiver2.d) {
                                    qi8.b("registerReceiver act=" + actionReceiver2.f14049a.f12243a, new vs(actionReceiver2));
                                    actionReceiver2.d = true;
                                } else if (addAll) {
                                    actionReceiver2.a();
                                    qi8.b("registerReceiver act=" + actionReceiver2.f14049a.f12243a, new vs(actionReceiver2));
                                }
                                Unit unit = Unit.INSTANCE;
                            }
                        } else {
                            kg8.K("ActionReceiver", "[addReceiver] Attach " + qgi.f8985a.c + " to " + actionReceiver2.f14049a.f12243a + " without correct action", null);
                        }
                    }
                }
            } else {
                LinkedHashMap linkedHashMap3 = e;
                ske ske3 = qgi.f8985a;
                Object obj4 = linkedHashMap3.get(ske3);
                if (obj4 == null) {
                    nf2 nf23 = f7573a;
                    ske ske4 = qgi.f8985a;
                    nf23.getClass();
                    ProxyReceiver proxyReceiver = new ProxyReceiver(ske4, h, new pf2(nf23));
                    linkedHashMap3.put(ske3, proxyReceiver);
                    obj4 = proxyReceiver;
                }
                ProxyReceiver proxyReceiver2 = (ProxyReceiver) obj4;
                Intrinsics.checkNotNullParameter(qgi, "receiverData");
                if (!Intrinsics.areEqual(qgi.f8985a.b, proxyReceiver2.f14051a.b)) {
                    kg8.K("ProxyReceiver", "[register] " + qgi.f8985a.b + " is not match " + proxyReceiver2.f14051a.b, null);
                } else if (!Intrinsics.areEqual(qgi.f8985a.c, proxyReceiver2.f14051a.c)) {
                    kg8.K("ProxyReceiver", "[register] " + qgi.f8985a.c + " is not match " + proxyReceiver2.f14051a.c, null);
                } else {
                    synchronized (proxyReceiver2) {
                        WeakReference<Context> weakReference2 = proxyReceiver2.f14051a.f9967a;
                        if (weakReference2 != null) {
                            context3 = weakReference2.get();
                        }
                        if (context3 == null) {
                            proxyReceiver2.f14051a.f9967a = qgi.f8985a.f9967a;
                        }
                        WeakReference<Context> weakReference3 = proxyReceiver2.f14051a.f9967a;
                        if (!(weakReference3 == null || (context = weakReference3.get()) == null)) {
                            context.registerReceiver(proxyReceiver2, qgi.b, qgi.c, proxyReceiver2.b, i2);
                            proxyReceiver2.d = true;
                            proxyReceiver2.e = qgi.d;
                            Unit unit2 = Unit.INSTANCE;
                        }
                    }
                }
            }
            tgi tgi = b;
            String str2 = qgi.f8985a.b;
            Intrinsics.checkNotNull(str2);
            BroadcastReceiver broadcastReceiver = qgi.f8985a.c;
            tgi.getClass();
            Intrinsics.checkNotNullParameter(str2, "hostId");
            Intrinsics.checkNotNullParameter(broadcastReceiver, "receiver");
            synchronized (tgi.f10345a) {
                LinkedHashMap linkedHashMap4 = tgi.f10345a;
                Object obj5 = linkedHashMap4.get(str2);
                if (obj5 == null) {
                    obj5 = new ArraySet();
                    linkedHashMap4.put(str2, obj5);
                }
                ((ArraySet) obj5).add(broadcastReceiver);
            }
        }
    }

    public static boolean c(ske ske) {
        WeakReference<Context> weakReference;
        Context context;
        Object obj;
        List<ActivityManager.RunningServiceInfo> list;
        ActivityManager.RunningServiceInfo runningServiceInfo;
        Object obj2;
        boolean z = false;
        if ((ske.c == null && TextUtils.isEmpty(ske.b)) || b.c(ske) || (weakReference = ske.f9967a) == null || (context = weakReference.get()) == null) {
            return false;
        }
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return false;
            }
        } else if (context instanceof Service) {
            try {
                Result.Companion companion = Result.Companion;
                String name = context.getClass().getName();
                ActivityManager activityManager = (ActivityManager) i.getValue();
                if (activityManager != null) {
                    list = activityManager.getRunningServices(Integer.MAX_VALUE);
                } else {
                    list = null;
                }
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        if (Intrinsics.areEqual(((ActivityManager.RunningServiceInfo) obj2).service.getClassName(), name)) {
                            break;
                        }
                    }
                    runningServiceInfo = (ActivityManager.RunningServiceInfo) obj2;
                } else {
                    runningServiceInfo = null;
                }
                if (runningServiceInfo != null) {
                    z = true;
                }
                obj = Result.m99constructorimpl(Boolean.valueOf(z));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                kg8.o("BroadcastDispatcher", Log.getStackTraceString(r1), null);
            }
            Boolean bool = Boolean.FALSE;
            boolean r12 = Result.m105isFailureimpl(obj);
            Boolean bool2 = obj;
            if (r12) {
                bool2 = bool;
            }
            return ((Boolean) bool2).booleanValue();
        }
        return true;
    }

    public static void d(ske ske) {
        ArraySet arraySet;
        if (ske.c == null) {
            String str = ske.b;
            if (!TextUtils.isEmpty(str)) {
                tgi tgi = b;
                Intrinsics.checkNotNull(str);
                tgi.getClass();
                Intrinsics.checkNotNullParameter(str, "hostId");
                synchronized (tgi.f10345a) {
                    ArraySet arraySet2 = (ArraySet) tgi.f10345a.get(str);
                    if (arraySet2 != null) {
                        arraySet = new ArraySet();
                        arraySet.addAll(arraySet2);
                    } else {
                        arraySet = null;
                    }
                }
                if (arraySet != null) {
                    Iterator it = arraySet.iterator();
                    while (it.hasNext()) {
                        nf2 nf2 = f7573a;
                        ske ske2 = new ske(ske.f9967a, str, (BroadcastReceiver) it.next());
                        nf2.getClass();
                        d(ske2);
                    }
                }
            }
        } else if (!TextUtils.isEmpty(ske.b)) {
            k(ske);
            l(ske);
        } else {
            LinkedHashMap linkedHashMap = c;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (Intrinsics.areEqual(((ske) entry.getKey()).c, ske.c)) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                f7573a.getClass();
                k((ske) entry2.getKey());
            }
            LinkedHashMap linkedHashMap3 = e;
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
                if (Intrinsics.areEqual(((ske) entry3.getKey()).c, ske.c)) {
                    linkedHashMap4.put(entry3.getKey(), entry3.getValue());
                }
            }
            for (Map.Entry entry4 : linkedHashMap4.entrySet()) {
                f7573a.getClass();
                l((ske) entry4.getKey());
            }
        }
    }

    public static Intent e(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intentFilter, "filter");
        return f(context, broadcastReceiver, intentFilter, null);
    }

    public static Intent f(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intentFilter, "filter");
        return g(context, broadcastReceiver, intentFilter, str, 2);
    }

    public static Intent g(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intentFilter, "filter");
        if (bi8.i() == -1) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str, null, i2);
        }
        if (broadcastReceiver == null) {
            return context.registerReceiver(null, intentFilter, str, null, i2);
        }
        h.obtainMessage(0, i2, 0, new qgi(new ske(new WeakReference(context), broadcastReceiver), new IntentFilter(intentFilter), str, g)).sendToTarget();
        return null;
    }

    public static void h(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intentFilter, "filter");
        g(context, broadcastReceiver, intentFilter, null, 0);
    }

    public static void i(Context context, BroadcastReceiver broadcastReceiver) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(broadcastReceiver, "receiver");
        j(new ske(new WeakReference(context), broadcastReceiver));
    }

    public static void j(ske ske) {
        boolean z;
        Message obtainMessage;
        WeakReference<Context> weakReference;
        Context context;
        Intrinsics.checkNotNullParameter(ske, "originalReceiver");
        if (ske.c == null && ske.f9967a == null && TextUtils.isEmpty(ske.b)) {
            kg8.K("BroadcastDispatcher", "[unregisterReceiverInternal] Parameter exception, meaningless unregistered receiver.", null);
        } else if (bi8.i() == -1) {
            BroadcastReceiver broadcastReceiver = ske.c;
            if (broadcastReceiver != null && (weakReference = ske.f9967a) != null && (context = weakReference.get()) != null) {
                context.unregisterReceiver(broadcastReceiver);
            }
        } else {
            tgi tgi = b;
            tgi.getClass();
            Intrinsics.checkNotNullParameter(ske, "originalReceiver");
            if (tgi.c(ske)) {
                z = false;
            } else {
                synchronized (tgi.b) {
                    z = tgi.b.add(ske);
                }
            }
            if (z && (obtainMessage = h.obtainMessage(1, ske)) != null) {
                obtainMessage.sendToTarget();
            }
        }
    }

    public static void k(ske ske) {
        Set<String> set = (Set) c.remove(ske);
        if (set != null) {
            for (String str : set) {
                LinkedHashMap linkedHashMap = d;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (Intrinsics.areEqual(((xs) entry.getKey()).f12243a, str)) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                    ActionReceiver actionReceiver = (ActionReceiver) entry2.getValue();
                    actionReceiver.getClass();
                    Intrinsics.checkNotNullParameter(ske, "originalReceiver");
                    synchronized (actionReceiver) {
                        if (ske.c == null || TextUtils.isEmpty(ske.b)) {
                            kg8.K("ActionReceiver", "HostId and receiver are empty!", null);
                        } else {
                            CollectionsKt.removeAll(actionReceiver.e, new ws(ske));
                        }
                        if (actionReceiver.e.isEmpty() && actionReceiver.d) {
                            actionReceiver.a();
                            actionReceiver.f.clear();
                            actionReceiver.d = false;
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                    if (!((ActionReceiver) entry2.getValue()).d) {
                        d.remove(entry2.getKey());
                    }
                    tgi tgi = b;
                    String str2 = ske.b;
                    Intrinsics.checkNotNull(str2);
                    BroadcastReceiver broadcastReceiver = ske.c;
                    Intrinsics.checkNotNull(broadcastReceiver);
                    tgi.d(str2, broadcastReceiver);
                }
            }
        }
    }

    public static void l(ske ske) {
        boolean z;
        Context context;
        ProxyReceiver proxyReceiver = (ProxyReceiver) e.get(ske);
        if (proxyReceiver != null) {
            Intrinsics.checkNotNullParameter(ske, "originalReceiver");
            if (ske.c == null || TextUtils.isEmpty(ske.b)) {
                throw new IllegalArgumentException("HostId and receiver are empty!");
            }
            if (!TextUtils.equals(ske.b, proxyReceiver.f14051a.b) || !Intrinsics.areEqual(ske.c, proxyReceiver.f14051a.c)) {
                z = false;
            } else {
                z = true;
            }
            synchronized (proxyReceiver) {
                if (z) {
                    if (proxyReceiver.d) {
                        WeakReference<Context> weakReference = ske.f9967a;
                        if (weakReference == null || (context = weakReference.get()) == null) {
                            WeakReference<Context> weakReference2 = proxyReceiver.f14051a.f9967a;
                            if (weakReference2 != null) {
                                context = weakReference2.get();
                            } else {
                                context = null;
                            }
                        }
                        if (context == null) {
                            kg8.K("ProxyReceiver", "[unregister] context is null for " + proxyReceiver.f14051a.c + FilenameUtils.EXTENSION_SEPARATOR, null);
                        } else {
                            Result.Companion companion = Result.Companion;
                            context.unregisterReceiver(proxyReceiver);
                            proxyReceiver.d = false;
                            proxyReceiver.e = null;
                            Throwable r1 = Result.m102exceptionOrNullimpl(Result.m99constructorimpl(Unit.INSTANCE));
                            if (r1 != null) {
                                kg8.o("ProxyReceiver", "[unregister] fail.", r1);
                            }
                        }
                    }
                }
                Unit unit = Unit.INSTANCE;
            }
            if (!proxyReceiver.d) {
                e.remove(ske);
                tgi tgi = b;
                String str = ske.b;
                Intrinsics.checkNotNull(str);
                BroadcastReceiver broadcastReceiver = ske.c;
                Intrinsics.checkNotNull(broadcastReceiver);
                tgi.d(str, broadcastReceiver);
            }
        }
    }
}
