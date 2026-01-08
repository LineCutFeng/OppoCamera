package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.foundation.util.storage.OplusEnvironment;
import com.oplus.gallery.framework.abilities.download.IDownloadAbility;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MateriaDownloadLoader.kt */
@SourceDebugExtension({"SMAP\nMateriaDownloadLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MateriaDownloadLoader.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/net/MateriaDownloadLoader\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,241:1\n1#2:242\n1855#3,2:243\n1855#3:245\n1856#3:253\n1855#3,2:254\n1855#3,2:256\n372#4,7:246\n*S KotlinDebug\n*F\n+ 1 MateriaDownloadLoader.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/net/MateriaDownloadLoader\n*L\n92#1:243,2\n135#1:245\n135#1:253\n196#1:254,2\n229#1:256,2\n169#1:246,7\n*E\n"})
/* loaded from: classes9.dex */
public final class fcc {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4077a;
    public final List<zbc> b = Collections.synchronizedList(new ArrayList());
    public final List<csk> c = Collections.synchronizedList(new ArrayList());
    public final LinkedHashMap d = new LinkedHashMap();

    public fcc(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f4077a = context;
    }

    public static final void a(fcc fcc, String str, c5i c5i) {
        Object obj;
        String str2;
        List<csk> list = fcc.c;
        Intrinsics.checkNotNullExpressionValue(list, "materiaUrlListeners");
        synchronized (list) {
            fcc.c.removeIf(new h6l(new dcc(str), 1));
        }
        List<zbc> list2 = fcc.b;
        Intrinsics.checkNotNullExpressionValue(list2, "downloadListeners");
        synchronized (list2) {
            Iterator<zbc> it = fcc.b.iterator();
            while (it.hasNext()) {
                zbc next = it.next();
                Iterator<T> it2 = next.b.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    if (Intrinsics.areEqual(((f3j) obj).d, str)) {
                        break;
                    }
                }
                f3j f3j = (f3j) obj;
                if (!(f3j == null || (str2 = f3j.d) == null)) {
                    next.c(str2, c5i, new ecc(it));
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final boolean b(String str) {
        Object obj;
        boolean z;
        Intrinsics.checkNotNullParameter(str, "styleId");
        List<zbc> list = this.b;
        Intrinsics.checkNotNullExpressionValue(list, "downloadListeners");
        synchronized (list) {
            List<zbc> list2 = this.b;
            Intrinsics.checkNotNullExpressionValue(list2, "downloadListeners");
            Iterator<T> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((zbc) obj).f12920a, str)) {
                    break;
                }
            }
            if (obj != null) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public final void c(List list, gvn gvn) {
        Object obj;
        Intrinsics.checkNotNullParameter(list, "entityList");
        Intrinsics.checkNotNullParameter(gvn, "listener");
        gvn.f();
        if (!b(gvn.f12920a)) {
            kg8.c("MateriaDownloadLoader", 3, new acc(gvn));
            List<zbc> list2 = this.b;
            Intrinsics.checkNotNullExpressionValue(list2, "downloadListeners");
            synchronized (list2) {
                this.b.add(gvn);
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f3j f3j = (f3j) it.next();
            String str = f3j.d;
            bcc bcc = new bcc(str, f3j, this);
            List<csk> list3 = this.c;
            Intrinsics.checkNotNullExpressionValue(list3, "materiaUrlListeners");
            synchronized (list3) {
                List<csk> list4 = this.c;
                Intrinsics.checkNotNullExpressionValue(list4, "materiaUrlListeners");
                Iterator<T> it2 = list4.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    if (Intrinsics.areEqual(((csk) obj).f2974a, str)) {
                        break;
                    }
                }
                if (obj != null) {
                    synchronized (this.d) {
                        LinkedHashMap linkedHashMap = this.d;
                        Object obj2 = linkedHashMap.get(str);
                        if (obj2 == null) {
                            obj2 = new ArrayList();
                            linkedHashMap.put(str, obj2);
                        }
                        ((ArrayList) obj2).add(f3j);
                    }
                } else {
                    this.c.add(bcc);
                    kg8.b("MateriaDownloadLoader", 3, "[downloadMaterial] add download materialListener");
                    jt5 jt5 = jt5.f6040a;
                    IDownloadAbility.Priority priority = IDownloadAbility.Priority.BACKGROUND;
                    Context context = this.f4077a;
                    tt7 tt7 = new tt7(OplusEnvironment.c(), "watermark_master");
                    if (!tt7.e() && !tt7.x()) {
                        kg8.s("IWatermarkDownloadLoader", 3, null, new bqa(tt7), 4);
                    }
                    tt7 tt72 = new tt7(tt7.b, "materia");
                    if (!tt72.e() && !tt72.x()) {
                        kg8.s("MateriaDownloadLoader", 3, null, new ccc(tt72), 4);
                    }
                    jt5.a(priority, bcc, new icc(context, f3j, tt72), true);
                }
            }
        }
    }
}
