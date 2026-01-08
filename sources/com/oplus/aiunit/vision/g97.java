package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.RemoteException;
import android.util.Log;
import com.oplus.aiwidgets.sdk.IAIWidgetProvider;
import com.oplus.aiwidgets.sdk.data.AIWidgetDataBase;
import com.oplus.aiwidgets.sdk.data.AIWidgetRequest;
import com.oplus.gallery.photoeditor.R$string;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes10.dex */
public final /* synthetic */ class g97 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4476a;

    public /* synthetic */ g97(int i) {
        this.f4476a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        boolean z;
        long j;
        long j2;
        d7n d7n;
        String str;
        ContentResolver contentResolver;
        switch (this.f4476a) {
            case 0:
                kim.g(R$string.picture3d_enhance_text_correct_fail);
                return;
            default:
                bj bjVar = pi.f8514a;
                kg8.h("SHARE", "AIWidgetsHelper", "requestWidgetsAsyncInternal");
                lsj<fue> lsj = pi.i;
                boolean z2 = false;
                Long l = null;
                if (lsj != null) {
                    AtomicInteger atomicInteger = lsj.h;
                    Set<fue> h = lsj.h(false);
                    arrayList = new ArrayList();
                    for (fue fue : h) {
                        Uri d = j45.d(fue);
                        if (d == null) {
                            d7n = null;
                        } else {
                            Context context = pi.g;
                            if (context == null || (contentResolver = context.getContentResolver()) == null) {
                                str = null;
                            } else {
                                str = contentResolver.getType(d);
                            }
                            d7n = new d7n(d, str);
                        }
                        if (d7n != null) {
                            arrayList.add(d7n);
                        }
                    }
                } else {
                    arrayList = null;
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    Long l2 = pi.b;
                    if (l2 != null) {
                        long longValue = l2.longValue();
                        bj bjVar2 = pi.f8514a;
                        if (bjVar2 != null) {
                            String language = Locale.getDefault().getLanguage();
                            Intrinsics.checkNotNullExpressionValue(language, "getLanguage(...)");
                            Intrinsics.checkNotNullParameter(language, "languageType");
                            Log.d("AIWidgets.AIWidgetsResolver", "queryWidgets. sdk version: 1.0.1-SNAPSHOT - 202504120941 - release - 244be33");
                            if (arrayList == null || arrayList.isEmpty()) {
                                z2 = true;
                            }
                            if (z2) {
                                Log.e("AIWidgets.AIWidgetsResolver", "query widgets uriList is empty!");
                                j = -5;
                            } else if (bjVar2.c == null) {
                                Log.e("AIWidgets.AIWidgetsResolver", "queryWidgets: aiWidgetProvider is null");
                                j = -6;
                            } else {
                                ConcurrentHashMap<Long, AtomicLong> concurrentHashMap = bjVar2.e;
                                if (!concurrentHashMap.containsKey(Long.valueOf(longValue))) {
                                    Log.e("AIWidgets.AIWidgetsResolver", "invalid client id");
                                    j = -1;
                                } else {
                                    Context context2 = bjVar2.f2383a;
                                    String packageName = context2.getApplicationContext().getPackageName();
                                    AtomicLong atomicLong = concurrentHashMap.get(Long.valueOf(longValue));
                                    if (atomicLong != null) {
                                        j2 = atomicLong.incrementAndGet();
                                    } else {
                                        j2 = 0;
                                    }
                                    Log.d("AIWidgets.AIWidgetsResolver", "queryWidgets sid " + j2 + ", pkg " + packageName + ", data " + arrayList);
                                    if (j2 > 0) {
                                        ArrayList arrayList2 = new ArrayList(arrayList);
                                        Long valueOf = Long.valueOf(j2);
                                        ConcurrentHashMap<Long, List<d7n>> concurrentHashMap2 = bjVar2.d;
                                        concurrentHashMap2.put(valueOf, arrayList2);
                                        ExecutorService executorService = (ExecutorService) bjVar2.f.getValue();
                                        ArrayList arrayList3 = new ArrayList();
                                        Iterator it = arrayList2.iterator();
                                        while (it.hasNext()) {
                                            d7n d7n2 = (d7n) it.next();
                                            Intrinsics.checkNotNull(d7n2);
                                            arrayList3.add(new AIWidgetDataBase(context2, d7n2));
                                        }
                                        Intrinsics.checkNotNull(packageName);
                                        AIWidgetRequest aIWidgetRequest = new AIWidgetRequest(packageName, language, arrayList3, null);
                                        try {
                                            IAIWidgetProvider iAIWidgetProvider = bjVar2.c;
                                            if (iAIWidgetProvider != null) {
                                                iAIWidgetProvider.queryWidgets(j2, aIWidgetRequest);
                                                Unit unit = Unit.INSTANCE;
                                            }
                                        } catch (RemoteException e) {
                                            Log.e("AIWidgets.AIWidgetsResolver", "queryWidgets: error " + e.getMessage());
                                            concurrentHashMap2.remove(Long.valueOf(j2));
                                        }
                                    }
                                    j = j2;
                                }
                            }
                            l = Long.valueOf(j);
                        }
                        pi.c = l;
                        return;
                    }
                    return;
                }
                kg8.h("SHARE", "AIWidgetsHelper", "requestWidgetsAsyncInternal, no share image.");
                return;
        }
    }
}
