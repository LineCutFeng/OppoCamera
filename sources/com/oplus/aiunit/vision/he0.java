package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.ovc;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import com.oplus.gallery.framework.datatmp.R$array;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: AlbumCreateMemoryOperation.kt */
@SourceDebugExtension({"SMAP\nAlbumCreateMemoryOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlbumCreateMemoryOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/AlbumCreateMemoryOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,269:1\n1#2:270\n766#3:271\n857#3,2:272\n*S KotlinDebug\n*F\n+ 1 AlbumCreateMemoryOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/AlbumCreateMemoryOperation\n*L\n240#1:271\n240#1:272,2\n*E\n"})
/* loaded from: classes8.dex */
public final class he0 extends gxc<Unit> {
    public dh0 i;
    public WeakReference<BaseActivity> j;
    public gxc.c l;
    public final ArrayList<fue> k = new ArrayList<>();
    public String m = "";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public he0(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return gxc.d(this.k);
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "album_create_memory";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        dh0 dh0;
        Unit unit;
        WeakReference<BaseActivity> weakReference;
        Unit unit2;
        Map<String, Object> map = this.b;
        Object obj = map.get("album_model");
        if (obj instanceof dh0) {
            dh0 = (dh0) obj;
        } else {
            dh0 = null;
        }
        if (dh0 != null) {
            Intrinsics.checkNotNullParameter(dh0, "<set-?>");
            this.i = dh0;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            gxc.m(this, "result_error_no_data", null, iu.a("AlbumCreateMemoryOperation", "onCheckAndPrepare, mediaItem = null", null, "failed_param_no_data", null), false, 10);
            return false;
        }
        Object obj2 = map.get("activity");
        if (obj2 instanceof WeakReference) {
            weakReference = (WeakReference) obj2;
        } else {
            weakReference = null;
        }
        if (weakReference != null) {
            Intrinsics.checkNotNullParameter(weakReference, "<set-?>");
            this.j = weakReference;
            unit2 = Unit.INSTANCE;
        } else {
            unit2 = null;
        }
        if (unit2 != null) {
            return true;
        }
        gxc.m(this, "result_error_no_context", null, iu.a("AlbumCreateMemoryOperation", "onCheckAndPrepare, activity = null", null, "failed_param_no_context", null), false, 10);
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        WeakReference<BaseActivity> weakReference;
        List list;
        Lifecycle lifecycle;
        fue fue;
        List<qlc> list2;
        boolean z;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            weakReference = null;
            if (i >= n().getCount()) {
                break;
            }
            int coerceAtMost = RangesKt.coerceAtMost(n().getCount() - i, 2500);
            shc mediaSet = n().getMediaSet();
            if (mediaSet != null) {
                list2 = mediaSet.D(i, coerceAtMost);
            } else {
                list2 = null;
            }
            if (list2 == null) {
                list2 = CollectionsKt.emptyList();
            }
            if (list2.isEmpty()) {
                break;
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list2) {
                qlc qlc = (qlc) obj;
                Context context = zt4.f13129a;
                if (context == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context = null;
                }
                if (qlc != null) {
                    String H = qlc.H();
                    String[] stringArray = context.getResources().getStringArray(R$array.model_memories_support_types);
                    for (String str : stringArray) {
                        ax9.a();
                        if ((ax9.e || !t0d.i(str)) && str.equals(H)) {
                            z = true;
                            break;
                        }
                    }
                }
                z = false;
                if (z) {
                    arrayList2.add(obj);
                }
            }
            arrayList.addAll(arrayList2);
            i += coerceAtMost;
        }
        List<qlc> f = e01.i().f(arrayList);
        if (f == null) {
            f = CollectionsKt.emptyList();
        }
        ovc.b c = ovc.c(f);
        Intrinsics.checkNotNullExpressionValue(c, "getDateRangeOfItemList(...)");
        ArrayList<fue> arrayList3 = this.k;
        if (f.isEmpty()) {
            list = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList4 = new ArrayList();
            for (qlc qlc2 : f) {
                qlc B = vlc.B(qlc2);
                if (B != null) {
                    fue = B.b;
                } else {
                    fue = null;
                }
                if (fue != null && !arrayList4.contains(fue)) {
                    arrayList4.add(fue);
                }
            }
            list = arrayList4;
        }
        arrayList3.addAll(list);
        if (arrayList3.isEmpty()) {
            gxc.c a2 = iu.a("AlbumCreateMemoryOperation", "createMemories: paths.isEmpty()", null, "failed_process_data_invalid", null);
            this.l = a2;
            gxc.m(this, "RESULT_ERROR_FAIL", null, a2, false, 10);
        } else {
            WeakReference<BaseActivity> weakReference2 = this.j;
            if (weakReference2 != null) {
                weakReference = weakReference2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("currentActivityRef");
            }
            BaseActivity baseActivity = weakReference.get();
            if (baseActivity != null) {
                yv7 yv7 = new yv7(baseActivity, arrayList3, new ge0(this, c), FileProcessScene.DOWNLOAD_ORIGIN_SCENE_MULTI_SELECT);
                yv7.a();
                mp1 b = yv7.b();
                if (b != null) {
                    wv7.c(b);
                    WeakReference<Lifecycle> weakReference3 = this.h;
                    if (!(weakReference3 == null || (lifecycle = weakReference3.get()) == null)) {
                        Intrinsics.checkNotNull(lifecycle);
                        Intrinsics.checkNotNullParameter(b, "<this>");
                        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                        fw4.d(new BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1(lifecycle, b));
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final dh0 n() {
        dh0 dh0 = this.i;
        if (dh0 != null) {
            return dh0;
        }
        Intrinsics.throwUninitializedPropertyAccessException("albumModel");
        return null;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
