package com.oplus.aiunit.vision;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: SetAlbumCoverOperation.kt */
@SourceDebugExtension({"SMAP\nSetAlbumCoverOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetAlbumCoverOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/SetAlbumCoverOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,65:1\n1#2:66\n*E\n"})
/* loaded from: classes8.dex */
public final class z0k extends gxc<Unit> {
    public String i;
    public ee0 j;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public z0k(HashMap hashMap, Function2 function2) {
        super(true, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "set_as_cover";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        String str;
        Map<String, Object> map = this.b;
        Object obj = map.get("cover_path");
        ee0 ee0 = null;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        this.i = str;
        Object obj2 = map.get("album_cover_changeable");
        if (obj2 instanceof ee0) {
            ee0 = (ee0) obj2;
        }
        this.j = ee0;
        Object obj3 = map.get("fragment_ref");
        if (!(obj3 instanceof WeakReference)) {
            return true;
        }
        WeakReference weakReference = (WeakReference) obj3;
        return true;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        ee0 ee0;
        String str = this.i;
        if (!(str == null || (ee0 = this.j) == null)) {
            ee0.u(str);
        }
        gxc.m(this, "result_success", null, null, false, 14);
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
