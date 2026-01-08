package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: PersonAlbumSetModel.kt */
/* loaded from: classes9.dex */
public final class oxe extends vi0 {

    /* renamed from: a  reason: collision with root package name */
    public final hxe f8265a;
    public final fle b;

    public oxe(boolean z) {
        super("/Person/PersonAlbumSet", z);
        MediaObject g = j45.g(v1l.f11070a);
        Intrinsics.checkNotNull(g, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.person.set.PersonAlbumSet");
        hxe hxe = (hxe) g;
        this.f8265a = hxe;
        MediaObject g2 = j45.g(v1l.b);
        Intrinsics.checkNotNull(g2, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.person.set.OtherPersonAlbumSet");
        fle fle = (fle) g2;
        this.b = fle;
        hxe.q = z;
        fle.q = z;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final List<fue> getAllPath() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f8265a.o());
        fle fle = this.b;
        if (fle.P() > 0) {
            arrayList.add(fle.b);
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final int getCount() {
        int P = this.b.P();
        hxe hxe = this.f8265a;
        if (P <= 0) {
            return hxe.P();
        }
        return hxe.P() + 1;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final List<wmc> getItems(int i, int i2) {
        int count = getCount();
        if (i < 0 || i2 < 1 || i + i2 > count) {
            StringBuilder a2 = bl2.a("getItems exception, start = ", i, ", count = ", i2, ", allCount = ");
            a2.append(count);
            kg8.K("PersonAlbumSetModel", a2.toString(), null);
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        hxe hxe = this.f8265a;
        int coerceAtMost = RangesKt.coerceAtMost(i2, hxe.P() - i);
        fle fle = this.b;
        if (coerceAtMost > 0) {
            arrayList.addAll(hxe.O(i, coerceAtMost));
            if (i2 - coerceAtMost > 0) {
                arrayList.add(fle);
            }
        } else {
            arrayList.add(fle);
        }
        return arrayList;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final String getName() {
        String E = this.f8265a.E();
        if (E == null) {
            return "";
        }
        return E;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.a
    public final void prepareCoverItems(int i, int i2) {
        int i3 = i + i2;
        hxe hxe = this.f8265a;
        if (i3 <= hxe.P()) {
            hxe.k0(i, i2);
            return;
        }
        hxe.k0(i, hxe.P() - i);
        fle fle = this.b;
        fle.k0(0, RangesKt.coerceAtMost(4, fle.P()));
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final void registerContentChangedListener(o9e o9e) {
        Intrinsics.checkNotNullParameter(o9e, "listener");
        super.registerContentChangedListener(o9e);
        this.f8265a.Y(this);
        this.b.Y(this);
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final long reload() {
        return this.b.a0() + this.f8265a.a0();
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final void unregisterContentChangedListener(o9e o9e) {
        Intrinsics.checkNotNullParameter(o9e, "listener");
        super.unregisterContentChangedListener(o9e);
        if (isEmptyListeners()) {
            this.f8265a.g0(this);
            this.b.g0(this);
        }
    }
}
