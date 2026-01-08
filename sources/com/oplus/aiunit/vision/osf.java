package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.Handler;
import com.oplus.aiunit.vision.da3;
import com.oplus.aiunit.vision.n5o;
import com.oplus.gallery.photo_page.viewmodel.funcRecommend.c;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class osf implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8207a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ osf(int i, Object obj, Object obj2, Object obj3) {
        this.f8207a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        switch (this.f8207a) {
            case 0:
                c.a aVar = (c.a) this.b;
                c cVar = (c) this.c;
                List list = (List) this.d;
                Intrinsics.checkNotNullParameter(aVar, "this$0");
                Intrinsics.checkNotNullParameter(cVar, "this$1");
                if (!aVar.b) {
                    cVar.A.addAll(list);
                    List emptyList = CollectionsKt.emptyList();
                    kg8.c("PhotoFuncViewModel", 3, new ctf(cVar, emptyList));
                    fw4.d(new dtf(cVar, emptyList));
                    cVar.j();
                    return;
                }
                return;
            default:
                da3 da3 = (da3) this.b;
                Context context = (Context) this.c;
                zl4 zl4 = (zl4) this.d;
                da3.getClass();
                String str = zl4.c;
                String str2 = zl4.e;
                String str3 = zl4.f;
                String a2 = fq.a(str, str2, str3);
                da3.a aVar2 = (da3.a) da3.f3169a.get(a2);
                if (aVar2 == null) {
                    da3.a aVar3 = new da3.a(str, str2, str3);
                    aVar3.d++;
                    da3.f3169a.put(a2, aVar3);
                } else {
                    aVar2.d++;
                }
                int i = da3.b + 1;
                da3.b = i;
                if (((long) i) >= 100) {
                    da3.a(context);
                    return;
                } else if (i == 1) {
                    int i2 = n5o.d;
                    n5o n5o = n5o.b.f7446a;
                    synchronized (n5o) {
                        Handler handler = n5o.c;
                        if (handler != null) {
                            z = handler.hasMessages(1);
                        } else if (n5o.b.get(1) != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (!z) {
                        uyb uyb = new uyb(3, da3, context);
                        synchronized (n5o) {
                            Handler handler2 = n5o.c;
                            if (handler2 != null) {
                                handler2.postDelayed(uyb, 300000);
                                return;
                            } else {
                                n5o.b.put(1, new n5o.a(uyb));
                                return;
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
