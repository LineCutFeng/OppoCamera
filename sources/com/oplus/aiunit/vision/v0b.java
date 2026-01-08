package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.md7;
import com.oplus.aiunit.vision.yjj;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import kotlin.Lazy;

/* compiled from: IndexRetrieval.java */
/* loaded from: classes7.dex */
public final class v0b implements jka<o0b, q0b> {

    /* renamed from: a  reason: collision with root package name */
    public zcd<o0b> f11055a;
    public final nn5 b;
    public ofb d;
    public final md7 e = md7.a.f7140a;
    public final String c = "media_index";

    public v0b(nn5 nn5) {
        this.b = nn5;
    }

    @Override // com.oplus.aiunit.vision.jka
    public final zcd<o0b> a() {
        return this.f11055a;
    }

    @Override // com.oplus.aiunit.vision.jka
    public final add<q0b> b() {
        d9l d9l;
        q8l q8l;
        p4j p4j;
        AtomicInteger atomicInteger;
        int i;
        Throwable e;
        boolean z;
        boolean z2;
        int i2;
        z8l z8l = z8l.c;
        add<q0b> add = new add<>();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap hashMap = new HashMap();
        long currentTimeMillis = System.currentTimeMillis();
        int i3 = 0;
        AtomicInteger atomicInteger2 = new AtomicInteger(0);
        Iterator it = this.f11055a.f12935a.iterator();
        while (it.hasNext()) {
            o0b o0b = (o0b) it.next();
            Future submit = this.e.f7139a.submit(new Callable(o0b) { // from class: com.oplus.aiunit.vision.s0b
                public final /* synthetic */ o0b b;

                {
                    this.b = r2;
                }

                /* JADX INFO: finally extract failed */
                /* JADX WARNING: Can't wrap try/catch for region: R(18:34|162|35|(10:38|(1:177)(2:40|(2:175|42)(2:43|(6:176|45|47|(1:49)|(2:53|184)(1:183)|181)(2:182|181)))|46|47|(0)|(2:51|180)(1:179)|53|184|181|36)|178|54|55|(6:57|170|58|(1:60)|61|(1:65)(9:66|(2:67|(2:69|(4:186|71|(1:73)(1:74)|75))(2:185|76))|77|79|(4:168|81|(1:85)(2:86|(1:102)(2:90|(1:101)(3:94|(2:95|(2:97|(2:188|99))(1:187))|100)))|103)(1:104)|105|(5:107|(4:109|172|110|(5:114|166|115|118|144))|119|(2:133|(2:134|(2:136|(5:192|138|160|139|(1:143)(0)))(1:191)))(2:123|(3:125|(2:126|(2:128|(2:189|130))(2:190|131))|132)(0))|144)|145|(3:164|149|152)))|78|79|(0)(0)|105|(0)|145|(1:147)|164|149|152) */
                /* JADX WARNING: Code restructure failed: missing block: B:150:0x0398, code lost:
                    r0 = move-exception;
                 */
                /* JADX WARNING: Code restructure failed: missing block: B:151:0x0399, code lost:
                    com.oplus.aiunit.vision.yzb.i("IndexRetrieval", "[buildLabelId] parse labelId failed.", r0);
                 */
                /* JADX WARNING: Removed duplicated region for block: B:104:0x02d8  */
                /* JADX WARNING: Removed duplicated region for block: B:107:0x02e1  */
                /* JADX WARNING: Removed duplicated region for block: B:168:0x024f A[EXC_TOP_SPLITTER, SYNTHETIC] */
                /* JADX WARNING: Removed duplicated region for block: B:49:0x01d4 A[Catch: all -> 0x03a1, TryCatch #1 {all -> 0x03a1, blocks: (B:35:0x0155, B:36:0x017b, B:38:0x0181, B:40:0x018c, B:42:0x0198, B:43:0x01a0, B:47:0x01ae, B:49:0x01d4, B:51:0x01db, B:54:0x01e3), top: B:162:0x0155 }] */
                @Override // java.util.concurrent.Callable
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public final java.lang.Object call() {
                    /*
                    // Method dump skipped, instructions count: 977
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.s0b.call():java.lang.Object");
                }
            });
            arrayList2.add(submit);
            hashMap.put(submit, o0b);
        }
        Iterator it2 = arrayList2.iterator();
        while (true) {
            boolean hasNext = it2.hasNext();
            d9l = d9l.c;
            q8l = q8l.c;
            p4j = p4j.c;
            if (!hasNext) {
                break;
            }
            Future future = (Future) it2.next();
            try {
                try {
                } catch (InterruptedException e2) {
                    String str = "[retrieve] request: " + hashMap.get(future) + ", thread: " + mr4.a() + ", InterruptedException failed.";
                    yzb.i("IndexRetrieval", str, e2);
                    Lazy<yjj> lazy = yjj.b;
                    atomicInteger = atomicInteger2;
                    i = 0;
                    yjj.b.a().b(p4j, z8l, q8l, -1, str);
                    Thread.currentThread().interrupt();
                }
                try {
                    o0b o0b2 = (o0b) hashMap.get(future);
                    z = true;
                    if (o0b2 == null || !((i2 = o0b2.b) == 8192 || i2 == 4096)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                } catch (ExecutionException | TimeoutException e3) {
                    e = e3;
                    atomicInteger = atomicInteger2;
                    i = 0;
                    String str2 = "[retrieve] request: " + hashMap.get(future) + ", thread: " + mr4.a() + ", failed.";
                    yzb.i("IndexRetrieval", str2, e);
                    Lazy<yjj> lazy2 = yjj.b;
                    yjj.b.a().b(p4j, z8l, q8l, -1, str2);
                    i3 = i;
                    atomicInteger2 = atomicInteger;
                }
            } catch (ExecutionException | TimeoutException e4) {
                e = e4;
                atomicInteger = atomicInteger2;
                i = i3;
            }
            if (!z2 || atomicInteger2.get() < 5) {
                long currentTimeMillis2 = System.currentTimeMillis();
                Map<Integer, u8j> map = mt0.f7319a;
                q0b q0b = (q0b) future.get(pq4.f8611a.E, TimeUnit.MILLISECONDS);
                int i4 = q0b.f3857a;
                if ((i4 != 8192 && i4 != 4096) || q0b.d.isEmpty()) {
                    z = false;
                }
                if (z) {
                    atomicInteger2.getAndIncrement();
                }
                arrayList.add(q0b);
                String str3 = "[retrieve] " + st0.h(q0b.f3857a) + ", mName: " + q0b.b + ", mDataList.size: " + q0b.d.size();
                yzb.a("IndexRetrieval", str3 + ", " + yzb.f(currentTimeMillis2));
                Lazy<yjj> lazy3 = yjj.b;
                yjj.b.a().b(p4j, d9l, q8l, System.currentTimeMillis() - currentTimeMillis2, str3);
                atomicInteger = atomicInteger2;
                i = 0;
                i3 = i;
                atomicInteger2 = atomicInteger;
            } else {
                yzb.a("IndexRetrieval", "[retrieve] labelResultCnt.getAndIncrement() >= 5");
                i3 = 0;
            }
        }
        if (!arrayList.isEmpty()) {
            List list = (List) arrayList.stream().filter(new t0b()).map(new qec(2)).flatMap(new rec(2)).collect(Collectors.toList());
            Optional findFirst = arrayList.stream().filter(new Predicate(((o0b) ((q0b) arrayList.get(i3)).c).f3427a) { // from class: com.oplus.aiunit.vision.u0b

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ String f10601a;

                {
                    this.f10601a = r1;
                }

                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return ((o0b) ((q0b) obj).c).d.equals(this.f10601a);
                }
            }).findFirst();
            if (findFirst.isPresent()) {
                ((q0b) findFirst.get()).d.addAll((List) list.stream().distinct().collect(Collectors.toList()));
            }
        }
        add.f1877a.addAll(arrayList);
        yzb.a("IndexRetrieval", "[retrieve] finished, All IndexRetrieval " + yzb.f(currentTimeMillis));
        Lazy<yjj> lazy4 = yjj.b;
        yjj.b.a().b(p4j, d9l, q8l, System.currentTimeMillis() - currentTimeMillis, "[retrieve] finished");
        return add;
    }
}
