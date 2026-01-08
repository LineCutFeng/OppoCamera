package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import com.oplus.aiunit.vision.y27;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PasserbyEliminateRequester.kt */
@SourceDebugExtension({"SMAP\nPasserbyEliminateRequester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasserbyEliminateRequester.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/PasserbyEliminateRequester\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,127:1\n1603#2,9:128\n1855#2:137\n1856#2:140\n1612#2:141\n766#2:142\n857#2,2:143\n766#2:145\n857#2,2:146\n1549#2:148\n1620#2,3:149\n1#3:138\n1#3:139\n*S KotlinDebug\n*F\n+ 1 PasserbyEliminateRequester.kt\ncom/oplus/gallery/pictureeditorpage/app/eliminate/engine/ai/PasserbyEliminateRequester\n*L\n67#1:128,9\n67#1:137\n67#1:140\n67#1:141\n93#1:142\n93#1:143,2\n95#1:145\n95#1:146,2\n97#1:148\n97#1:149,3\n67#1:139\n*E\n"})
/* loaded from: classes10.dex */
public final class tte extends eac {
    public final String h = "PasserbyEliminateRequester";

    /* compiled from: PasserbyEliminateRequester.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[recognizeLayer] there are no passerby have been recognized";
        }
    }

    /* compiled from: PasserbyEliminateRequester.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[recognizeLayer] passerbyInfo is null, can't recognize layer";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tte(g9a g9a, o07 o07, d27 d27, y27.c cVar) {
        super(o07, g9a, d27, cVar, d27.e);
        Intrinsics.checkNotNullParameter(g9a, "glScope");
        Intrinsics.checkNotNullParameter(o07, "clientManager");
        Intrinsics.checkNotNullParameter(d27, "requesterParams");
        Intrinsics.checkNotNullParameter(cVar, "eliminateListener");
    }

    @Override // com.oplus.aiunit.vision.f27
    public final String d() {
        return this.h;
    }

    @Override // com.oplus.aiunit.vision.eac
    public final ykb p() {
        List<Number> list;
        Object obj;
        boolean z;
        boolean z2;
        d27 d27 = this.f3933a;
        xte xte = d27.f;
        String str = this.h;
        if (xte == null) {
            kg8.i(str, b.INSTANCE, 2);
            return null;
        }
        boolean z3 = d27.g;
        sqj sqj = xte.f12262a;
        if (z3) {
            list = xte.a();
        } else {
            u17 u17 = d27.c;
            if (u17 != null) {
                Bitmap h = h();
                ArrayList arrayList = u17.d;
                if (arrayList.size() > 1) {
                    k17.a(h, u17, true);
                } else if (arrayList.size() == 1) {
                    Canvas canvas = new Canvas(h);
                    PointF pointF = (PointF) arrayList.get(0);
                    float width = pointF.x * ((float) h.getWidth());
                    float height = pointF.y * ((float) h.getHeight());
                    Paint paint = new Paint();
                    paint.setStyle(Paint.Style.FILL);
                    paint.setColor(-1);
                    paint.setAntiAlias(false);
                    paint.setDither(false);
                    float c = u17.c(h.getWidth(), h.getHeight());
                    canvas.drawColor(0);
                    canvas.drawCircle(width, height, c, paint);
                }
                List a2 = j17.a(h, sqj);
                ArrayList a3 = xte.a();
                double c2 = (double) (u17.c(h.getWidth(), h.getHeight()) / ((float) 2));
                double d = 3.141592653589793d * c2 * c2 * ((double) 0.3f);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : a2) {
                    if (a3.contains(Integer.valueOf(((qne) obj2).f9073a.b))) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                for (Iterator it = arrayList2.iterator(); it.hasNext(); it = it) {
                    Object next = it.next();
                    qne qne = (qne) next;
                    if (((double) qne.b) > d || qne.c > 0.3f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        arrayList3.add(next);
                    }
                }
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(Integer.valueOf(((qne) it2.next()).f9073a.b));
                }
                list = CollectionsKt.toList(arrayList4);
            } else {
                list = CollectionsKt.emptyList();
            }
        }
        if (list.isEmpty()) {
            kg8.i(str, a.INSTANCE, 2);
            return null;
        }
        byte[] bArr = sqj.b;
        Bitmap bitmap = sqj.f10041a;
        Bitmap b2 = j17.b(bArr, bitmap.getWidth(), bitmap.getHeight(), list, true);
        if (b2 == null) {
            kg8.o(str, "[recognizeLayer] completeMask is null", null);
            return null;
        }
        ArrayList arrayList5 = new ArrayList();
        for (Number number : list) {
            int intValue = number.intValue();
            Iterator<T> it3 = xte.b.iterator();
            while (true) {
                if (!it3.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it3.next();
                if (((vkb) obj).f11305a == intValue) {
                    z = true;
                    continue;
                } else {
                    z = false;
                    continue;
                }
                if (z) {
                    break;
                }
            }
            vkb vkb = (vkb) obj;
            if (vkb != null) {
                arrayList5.add(vkb);
            }
        }
        return new ykb(b2, l(), false, true, null, arrayList5, 128);
    }
}
