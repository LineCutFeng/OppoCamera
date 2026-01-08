package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.v8l;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.framework.abilities.videoedit.data.MediaInfo;
import com.platform.usercenter.tools.device.OpenIDHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class d31 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3100a;

    public /* synthetic */ d31(int i) {
        this.f3100a = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = null;
        switch (this.f3100a) {
            case 0:
                Lazy<v8l> lazy = v8l.i;
                v8l a2 = v8l.b.a();
                Context context2 = zt4.f13129a;
                if (context2 != null) {
                    context = context2;
                } else {
                    a2.getClass();
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                }
                a2.f11141a.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                s8l.c(context);
                a2.f11141a.getClass();
                if (s8l.d()) {
                    a2.f11141a.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    String f = mhc.f(2, OpenIDHelper.AUID);
                    String str = "";
                    if (f == null) {
                        f = str;
                    }
                    a2.d = f;
                    a2.f11141a.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    String f2 = mhc.f(4, OpenIDHelper.DUID);
                    if (f2 == null) {
                        f2 = str;
                    }
                    a2.e = f2;
                    a2.f11141a.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    String f3 = mhc.f(16, OpenIDHelper.GUID);
                    if (f3 == null) {
                        f3 = str;
                    }
                    a2.f = f3;
                    a2.f11141a.getClass();
                    Intrinsics.checkNotNullParameter(context, "context");
                    String f4 = mhc.f(8, OpenIDHelper.OUID);
                    if (f4 != null) {
                        str = f4;
                    }
                    a2.g = str;
                }
                a2.f11141a.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                a2.c = true;
                synchronized (a2) {
                    CollectionsKt.removeAll((List) a2.b, (Function1) w8l.INSTANCE);
                }
                return;
            default:
                CpuFrequencyManager.Action action = muc.k;
                try {
                    ArrayList arrayList = new ArrayList(muc.p.m);
                    Collections.sort(arrayList, muc.n);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        MediaInfo mediaInfo = (MediaInfo) it.next();
                        if (mediaInfo.mOptimal) {
                            muc.j(mediaInfo, null);
                        }
                    }
                    return;
                } catch (Exception e) {
                    kg8.o("MemoriesManager", "loadOptimalThumbnail error = ", e);
                    return;
                }
        }
    }
}
