package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.framework.abilities.data.model.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AlbumGroupSortModel.kt */
/* loaded from: classes8.dex */
public final class ig0 extends a<kg0> implements x2a {

    /* renamed from: a  reason: collision with root package name */
    public final MediaObject f5476a;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ig0(fue fue, String str) {
        super(str);
        Intrinsics.checkNotNullParameter(fue, "path");
        Intrinsics.checkNotNullParameter(str, "modelType");
        this.f5476a = j45.g(fue);
    }

    @Override // com.oplus.aiunit.vision.x2a
    public final ArrayList<kg0> a() {
        x2a x2a;
        ArrayList<kg0> a2;
        MediaObject mediaObject = this.f5476a;
        if (mediaObject instanceof x2a) {
            x2a = (x2a) mediaObject;
        } else {
            x2a = null;
        }
        if (x2a == null || (a2 = x2a.a()) == null) {
            return new ArrayList<>();
        }
        return a2;
    }

    @Override // com.oplus.aiunit.vision.x2a
    public final boolean b(ArrayList arrayList) {
        x2a x2a;
        boolean z;
        Intrinsics.checkNotNullParameter(arrayList, "groupInfo");
        MediaObject mediaObject = this.f5476a;
        if (mediaObject instanceof x2a) {
            x2a = (x2a) mediaObject;
        } else {
            x2a = null;
        }
        if (x2a == null || !x2a.b(arrayList)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        kg8.s("AlbumGroupSortModel", 3, null, hg0.INSTANCE, 4);
        return false;
    }

    @Override // com.oplus.aiunit.vision.x2a
    public final List d() {
        x2a x2a;
        List d;
        MediaObject mediaObject = this.f5476a;
        if (mediaObject instanceof x2a) {
            x2a = (x2a) mediaObject;
        } else {
            x2a = null;
        }
        if (x2a == null || (d = x2a.d()) == null) {
            return CollectionsKt.emptyList();
        }
        return d;
    }
}
