package com.oplus.gallery.framework.abilities.watermarkmaster;

import android.content.Context;
import android.text.TextUtils;
import android.util.LruCache;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.e81;
import com.oplus.aiunit.vision.f3j;
import com.oplus.aiunit.vision.h2j;
import com.oplus.aiunit.vision.hqa;
import com.oplus.aiunit.vision.iqa;
import com.oplus.aiunit.vision.iw7;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.o58;
import com.oplus.aiunit.vision.szn;
import com.oplus.aiunit.vision.tt7;
import com.oplus.aiunit.vision.y41;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.framework.abilities.watermark.conifg.RestrictWatermarkResourceType;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import com.oplus.gallery.framework.abilities.watermarkmaster.a;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: WatermarkStyleLoaderImpl.kt */
@SourceDebugExtension({"SMAP\nWatermarkStyleLoaderImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatermarkStyleLoaderImpl.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/WatermarkStyleLoaderImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,363:1\n1855#2,2:364\n1855#2,2:366\n1855#2,2:368\n1855#2,2:370\n1855#2,2:372\n1855#2,2:374\n1855#2,2:376\n1855#2,2:378\n1855#2,2:380\n1855#2,2:382\n1855#2:384\n1856#2:386\n1855#2,2:387\n1855#2,2:389\n1#3:385\n*S KotlinDebug\n*F\n+ 1 WatermarkStyleLoaderImpl.kt\ncom/oplus/gallery/framework/abilities/watermarkmaster/WatermarkStyleLoaderImpl\n*L\n47#1:364,2\n52#1:366,2\n62#1:368,2\n67#1:370,2\n83#1:372,2\n88#1:374,2\n98#1:376,2\n103#1:378,2\n113#1:380,2\n118#1:382,2\n269#1:384\n269#1:386\n284#1:387,2\n298#1:389,2\n*E\n"})
/* loaded from: classes9.dex */
public final class d implements hqa {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14247a;
    public final String b;

    public d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f14247a = context;
        StringBuilder sb = new StringBuilder();
        sb.append(context.getFilesDir().getAbsolutePath());
        String str = tt7.c;
        this.b = o58.a(sb, str, "debugStyles", str);
    }

    public static void g(szn szn, boolean z, WatermarkMasterStyle watermarkMasterStyle) {
        boolean z2 = !z;
        if (!h(szn, z2)) {
            WatermarkStyleOperatorImpl watermarkStyleOperatorImpl = new WatermarkStyleOperatorImpl(szn, z2);
            WatermarkMasterStyle deepCopy = watermarkMasterStyle.deepCopy();
            watermarkStyleOperatorImpl.u(deepCopy, z2);
            LruCache<a.C0825a, Pair<WatermarkMasterStyle, iqa>> lruCache = a.f14245a;
            a.b(new a.C0825a(szn, z2), new Pair(deepCopy, watermarkStyleOperatorImpl));
        }
    }

    public static boolean h(szn szn, boolean z) {
        LruCache<a.C0825a, Pair<WatermarkMasterStyle, iqa>> lruCache = a.f14245a;
        if (a.a(new a.C0825a(szn, z)) != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.hqa
    public final Pair<WatermarkMasterStyle, iqa> a(szn szn, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(szn, "styleSource");
        long currentTimeMillis = System.currentTimeMillis();
        szn f = f(szn);
        if (!h(f, z) || z2) {
            WatermarkStyleOperatorImpl watermarkStyleOperatorImpl = new WatermarkStyleOperatorImpl(f, z);
            WatermarkMasterStyle A = watermarkStyleOperatorImpl.A();
            if (A == null) {
                return null;
            }
            LruCache<a.C0825a, Pair<WatermarkMasterStyle, iqa>> lruCache = a.f14245a;
            a.b(new a.C0825a(f, z), new Pair(A, watermarkStyleOperatorImpl));
            g(f, z, A);
            kg8.b("WatermarkStyleLoader", 3, "[loadStyleSync] costTime:" + (System.currentTimeMillis() - currentTimeMillis));
            return new Pair<>(A, watermarkStyleOperatorImpl);
        }
        LruCache<a.C0825a, Pair<WatermarkMasterStyle, iqa>> lruCache2 = a.f14245a;
        return a.a(new a.C0825a(f, z));
    }

    @Override // com.oplus.aiunit.vision.hqa
    public final void b(boolean z, g.b0 b0Var) {
        y41 y41 = y41.f12395a;
        Intrinsics.checkNotNullParameter(y41, "scope");
        Intrinsics.checkNotNullParameter(b0Var, Constants.METHOD_CALLBACK);
        h2j.f4894a.getClass();
        List<f3j> h = h2j.h("res_type = ? ", "res_id", new String[]{String.valueOf(RestrictWatermarkResourceType.JSON.getValue())});
        ArrayList arrayList = new ArrayList();
        for (f3j f3j : h) {
            String str = f3j.f;
            if (TextUtils.isEmpty(str)) {
                str = null;
            }
            if (str != null) {
                arrayList.add(new iw7(str));
            }
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41, Dispatchers.getIO(), null, new c(arrayList, b0Var, this, z, null), 2, null);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:54:0x01cf */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX DEBUG: Type inference failed for r5v5. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r7v5. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r8v20. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX DEBUG: Type inference failed for r8v24. Raw type applied. Possible types: java.util.Iterator<T>, java.util.Iterator */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.util.ArrayList] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @Override // com.oplus.aiunit.vision.hqa
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(boolean r21, boolean r22, boolean r23, boolean r24, boolean r25, boolean r26, boolean r27, kotlin.jvm.functions.Function1 r28) {
        /*
        // Method dump skipped, instructions count: 510
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.framework.abilities.watermarkmaster.d.c(boolean, boolean, boolean, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function1):void");
    }

    @Override // com.oplus.aiunit.vision.hqa
    public final void d(szn szn, boolean z, Function2 function2, boolean z2) {
        y41 y41 = y41.f12395a;
        Intrinsics.checkNotNullParameter(y41, "scope");
        Intrinsics.checkNotNullParameter(szn, "styleSource");
        Intrinsics.checkNotNullParameter(function2, Constants.METHOD_CALLBACK);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41, Dispatchers.getIO(), null, new b(this, szn, z, z2, function2, null), 2, null);
    }

    @Override // com.oplus.aiunit.vision.hqa
    public final LinkedHashMap e(boolean z) {
        WatermarkMasterStyle watermarkMasterStyle;
        iqa iqa;
        h2j.f4894a.getClass();
        List h = h2j.h("res_type = ? ", "res_id", new String[]{String.valueOf(RestrictWatermarkResourceType.JSON.getValue())});
        ArrayList arrayList = new ArrayList();
        Iterator it = h.iterator();
        while (true) {
            String str = null;
            if (!it.hasNext()) {
                break;
            }
            String str2 = ((f3j) it.next()).f;
            if (!TextUtils.isEmpty(str2)) {
                str = str2;
            }
            if (str != null) {
                arrayList.add(new iw7(str));
            }
        }
        long currentTimeMillis = System.currentTimeMillis();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            szn szn = (szn) it2.next();
            if (!h(szn, z)) {
                WatermarkStyleOperatorImpl watermarkStyleOperatorImpl = new WatermarkStyleOperatorImpl(szn, z);
                WatermarkMasterStyle A = watermarkStyleOperatorImpl.A();
                if (A != null) {
                    linkedHashMap.put(A, watermarkStyleOperatorImpl);
                    LruCache<a.C0825a, Pair<WatermarkMasterStyle, iqa>> lruCache = a.f14245a;
                    a.b(new a.C0825a(szn, z), new Pair(A, watermarkStyleOperatorImpl));
                    g(szn, z, A);
                }
            } else {
                kg8.b("WatermarkStyleLoader", 3, "[loadStyleList] this styleSource:" + szn + " already loaded.");
                Intrinsics.checkNotNullParameter(szn, "styleSource");
                LruCache<a.C0825a, Pair<WatermarkMasterStyle, iqa>> lruCache2 = a.f14245a;
                Pair a2 = a.a(new a.C0825a(szn, z));
                if (a2 != null) {
                    watermarkMasterStyle = (WatermarkMasterStyle) a2.getFirst();
                } else {
                    watermarkMasterStyle = null;
                }
                Intrinsics.checkNotNullParameter(szn, "styleSource");
                Pair a3 = a.a(new a.C0825a(szn, z));
                if (a3 != null) {
                    iqa = (iqa) a3.getSecond();
                } else {
                    iqa = null;
                }
                if (!(watermarkMasterStyle == null || iqa == null)) {
                    linkedHashMap.put(watermarkMasterStyle, iqa);
                }
            }
        }
        kg8.b("WatermarkStyleLoader", 3, "[loadStyleList] costTime:" + (System.currentTimeMillis() - currentTimeMillis) + ", size: " + linkedHashMap.size());
        return linkedHashMap;
    }

    public final szn f(szn szn) {
        if (!bi8.f() || !(szn instanceof e81)) {
            return szn;
        }
        return new iw7(this.b + ((String) StringsKt__StringsKt.split$default(((e81) szn).b, new String[]{"/"}, false, 0, 6, (Object) null).get(1)));
    }
}
