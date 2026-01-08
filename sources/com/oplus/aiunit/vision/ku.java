package com.oplus.aiunit.vision;

import androidx.media.MediaBrowserServiceCompat;
import com.oplus.aiunit.vision.as7;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: AddFavoritesOperation.kt */
@SourceDebugExtension({"SMAP\nAddFavoritesOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddFavoritesOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/AddFavoritesOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,99:1\n1#2:100\n*E\n"})
/* loaded from: classes8.dex */
public final class ku extends gxc<Unit> {
    public qlc i;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ku(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map c() {
        qlc qlc;
        HashMap hashMap = new HashMap();
        Object obj = this.b.get(MediaBrowserServiceCompat.KEY_MEDIA_ITEM);
        Long l = null;
        if (obj instanceof qlc) {
            qlc = (qlc) obj;
        } else {
            qlc = null;
        }
        if (qlc != null) {
            l = Long.valueOf(qlc.q());
        }
        hashMap.put("date_taken", String.valueOf(l));
        return hashMap;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        qlc qlc;
        Object obj = this.b.get(MediaBrowserServiceCompat.KEY_MEDIA_ITEM);
        ArrayList arrayList = null;
        if (obj instanceof qlc) {
            qlc = (qlc) obj;
        } else {
            qlc = null;
        }
        if (qlc != null) {
            arrayList = CollectionsKt.arrayListOf(qlc.b);
        }
        return gxc.d(arrayList);
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "add_favorites";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        qlc qlc;
        Unit unit;
        Object obj = this.b.get(MediaBrowserServiceCompat.KEY_MEDIA_ITEM);
        if (obj instanceof qlc) {
            qlc = (qlc) obj;
        } else {
            qlc = null;
        }
        if (qlc != null) {
            this.i = qlc;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit != null) {
            return true;
        }
        gxc.m(this, "result_error_no_data", null, iu.a("AddFavoritesOperation", "onCheckAndPrepare, mediaItem = null", null, "failed_param_no_data", null), false, 10);
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        as7.a aVar = new as7.a();
        qlc qlc = this.i;
        if (qlc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaItem");
            qlc = null;
        }
        aVar.f2057a = qlc.w();
        qlc qlc2 = this.i;
        if (qlc2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaItem");
            qlc2 = null;
        }
        qlc2.q();
        qlc qlc3 = this.i;
        if (qlc3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mediaItem");
            qlc3 = null;
        }
        aVar.b = qlc3.F();
        or7.a().getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(aVar);
        long g = as7.g(arrayList);
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new ju(this, null), 2, null);
        gxc.m(this, "result_success", null, null, false, 14);
        db1.a("onRun, addFavorite id = ", g, "AddFavoritesOperation", null);
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
