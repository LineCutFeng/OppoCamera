package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.a3a;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: RealAlertChain.kt */
@SourceDebugExtension({"SMAP\nRealAlertChain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealAlertChain.kt\ncom/oplus/gallery/business_lib/ui/dialog/chain/RealAlertChain\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,62:1\n1855#2,2:63\n*S KotlinDebug\n*F\n+ 1 RealAlertChain.kt\ncom/oplus/gallery/business_lib/ui/dialog/chain/RealAlertChain\n*L\n50#1:63,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ofi<D> implements a3a.a<D> {

    /* renamed from: a  reason: collision with root package name */
    public final List<a3a<D>> f8028a;
    public final int b;

    /* compiled from: RealAlertChain.kt */
    /* loaded from: classes8.dex */
    public static final class a<D> extends a3a.a.AbstractC0081a<D, ofi<D>> {
        @Override // com.oplus.aiunit.vision.a3a.a.AbstractC0081a
        public final ofi a() {
            return new ofi(this.b, 0);
        }
    }

    public ofi(List<a3a<D>> list, int i) {
        this.f8028a = list;
        this.b = i;
    }

    @Override // com.oplus.aiunit.vision.a3a.a
    public final void a(z2a z2a, vn0<D> vn0) {
        Integer num;
        List<a3a<D>> list = this.f8028a;
        int size = list.size();
        int i = this.b;
        if (i < size) {
            ofi ofi = new ofi(list, i + 1);
            a3a<D> a3a = list.get(i);
            StringBuilder sb = new StringBuilder("[proceed],before shouldIntercept alertChainDataDeliverer?.currentAlertType->");
            if (vn0 != null) {
                num = Integer.valueOf(vn0.b);
            } else {
                num = null;
            }
            sb.append(num);
            kg8.e("RealAlertChain", sb.toString(), null);
            if (a3a.b(vn0)) {
                kg8.e("RealAlertChain", "[proceed],intercept-alertInterceptor->" + a3a.getClass().getSimpleName() + ",index->" + i, null);
                y2a c = a3a.c();
                if (vn0 != null) {
                    kg8.e("RealAlertChain", "[proceed], changed currentAlertType = " + c.type(), null);
                    vn0.b = c.type();
                    vn0.c = c;
                }
                a3a.a(ofi, c, z2a, vn0);
                return;
            }
            kg8.e("RealAlertChain", "[proceed],skip-alertInterceptor->" + a3a.getClass().getSimpleName() + ",index->" + i, null);
            ofi.a(z2a, vn0);
        } else if (z2a != null) {
            z2a.a(200);
        }
    }

    @Override // com.oplus.aiunit.vision.a3a.a
    public final void destroy() {
        Iterator<T> it = this.f8028a.iterator();
        while (it.hasNext()) {
            ((a3a) it.next()).destroy();
        }
    }
}
