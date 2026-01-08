package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.model.RequestData;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.database.album.entry.CoverItem;
import com.oplus.gallery.framework.abilities.data.model.a;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DefaultOperator.kt */
/* loaded from: classes9.dex */
public final class pb5<DATA> implements j8a<DATA> {

    /* renamed from: a  reason: collision with root package name */
    public final a<DATA> f8413a;

    public pb5(a<DATA> aVar) {
        Intrinsics.checkNotNullParameter(aVar, RequestData.TYPE_MODEL);
        this.f8413a = aVar;
    }

    @Override // com.oplus.aiunit.vision.j8a
    public final Boolean a(fue fue) {
        qlc qlc;
        MediaObject g = j45.g(fue);
        if (g instanceof qlc) {
            qlc = (qlc) g;
        } else {
            qlc = null;
        }
        if (qlc == null) {
            kg8.u("DefaultOperator", null, new ob5(fue, g), 2);
            return Boxing.boxBoolean(false);
        }
        return Boxing.boxBoolean(this.f8413a.setCoverItems(CollectionsKt.listOf(new CoverItem(qlc.z(), qlc.w(), qlc.p(), qlc.q(), true))));
    }

    @Override // com.oplus.aiunit.vision.j8a
    public final void b() {
        this.f8413a.refreshCover(true);
    }

    @Override // com.oplus.aiunit.vision.j8a
    public final List<DATA> c() {
        return this.f8413a.getCoverItems();
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.aiunit.vision.j8a
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d() {
        /*
            r6 = this;
            boolean r0 = com.oplus.aiunit.vision.fk0.t()
            r1 = 0
            if (r0 == 0) goto L_0x002e
            com.oplus.gallery.framework.abilities.data.model.a<DATA> r6 = r6.f8413a
            boolean r0 = r6 instanceof com.oplus.aiunit.vision.yv8
            if (r0 == 0) goto L_0x0010
            com.oplus.aiunit.vision.yv8 r6 = (com.oplus.aiunit.vision.yv8) r6
            goto L_0x0011
        L_0x0010:
            r6 = 0
        L_0x0011:
            r0 = 1
            if (r6 == 0) goto L_0x002a
            com.oplus.aiunit.vision.wmc r6 = r6.getMediaSet()
            com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils$NameComparator r2 = com.oplus.gallery.business_lib.model.data.base.utils.MediaSetUtils.f13575a
            if (r6 != 0) goto L_0x001d
            goto L_0x002a
        L_0x001d:
            long r2 = r6.h()
            r4 = 18014398509481984(0x40000000000000, double:1.7800590868057611E-307)
            long r2 = r2 & r4
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 != 0) goto L_0x002a
            r6 = r0
            goto L_0x002b
        L_0x002a:
            r6 = r1
        L_0x002b:
            if (r6 == 0) goto L_0x002e
            r1 = r0
        L_0x002e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.pb5.d():boolean");
    }
}
