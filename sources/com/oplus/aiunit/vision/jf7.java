package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ExplorePersonAlbumSetModel.kt */
/* loaded from: classes9.dex */
public final class jf7 extends vi0 {

    /* renamed from: a  reason: collision with root package name */
    public final if7 f5872a;

    public jf7(boolean z) {
        super("/Person/ExplorePersonAlbumSet", z);
        MediaObject g = j45.g(v1l.c);
        Intrinsics.checkNotNull(g, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.person.set.ExplorePersonAlbumSet");
        if7 if7 = (if7) g;
        this.f5872a = if7;
        if7.q = z;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final List<fue> getAllPath() {
        List<fue> o = this.f5872a.o();
        Intrinsics.checkNotNullExpressionValue(o, "getAllPath(...)");
        return o;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final int getCount() {
        return this.f5872a.P();
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final List<wmc> getItems(int i, int i2) {
        int count = getCount();
        if (i < 0 || i2 < 1 || i + i2 > count) {
            StringBuilder a2 = bl2.a("getItems exception, start = ", i, ", count = ", i2, ", allCount = ");
            a2.append(count);
            kg8.K("ExplorePersonAlbumSetModel", a2.toString(), null);
            return CollectionsKt.emptyList();
        }
        List<wmc> O = this.f5872a.O(i, i2);
        Intrinsics.checkNotNullExpressionValue(O, "getSubMediaSet(...)");
        return O;
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final String getName() {
        this.f5872a.getClass();
        return "";
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final void registerContentChangedListener(o9e o9e) {
        Intrinsics.checkNotNullParameter(o9e, "listener");
        super.registerContentChangedListener(o9e);
        this.f5872a.Y(this);
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final long reload() {
        return this.f5872a.a0();
    }

    @Override // com.oplus.gallery.framework.abilities.data.model.c, com.oplus.gallery.framework.abilities.data.model.a
    public final void unregisterContentChangedListener(o9e o9e) {
        Intrinsics.checkNotNullParameter(o9e, "listener");
        super.unregisterContentChangedListener(o9e);
        if (isEmptyListeners()) {
            this.f5872a.g0(this);
        }
    }
}
