package com.oplus.aiunit.vision;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.y11;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CollageOperation.kt */
@SourceDebugExtension({"SMAP\nCollageOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/CollageOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,276:1\n1#2:277\n*E\n"})
/* loaded from: classes8.dex */
public final class uc4 extends gxc<Unit> {
    public WeakReference<Fragment> i;
    public final ArrayList<fue> j = new ArrayList<>();
    public final ArrayList<String> k = new ArrayList<>();

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uc4(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return gxc.d(this.j);
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "collage";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final void g(HashMap hashMap) {
        Intent intent;
        String stringExtra;
        Object value = MapsKt.getValue(hashMap, Constants.MessagerConstants.INTENT_KEY);
        if (value instanceof Intent) {
            intent = (Intent) value;
        } else {
            intent = null;
        }
        if (intent == null || (stringExtra = intent.getStringExtra("IMAGE_LOAD_FAILURE")) == null) {
            gxc.m(this, null, null, null, false, 15);
        } else {
            kim.h(stringExtra);
        }
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        List list;
        boolean z;
        WeakReference<Fragment> weakReference;
        Unit unit;
        boolean z2;
        boolean z3;
        Map<String, Object> map = this.b;
        Object obj = map.get("path_list");
        if (obj instanceof List) {
            list = (List) obj;
        } else {
            list = null;
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            gxc.m(this, "result_error_no_data", null, iu.a("CollageOperation", "onCheckAndPrepare, path list = null", null, "failed_param_no_data", "onCheckAndPrepare, path list = null"), false, 10);
            return false;
        }
        ArrayList<fue> arrayList = this.j;
        arrayList.addAll(list2);
        Object obj2 = map.get("fragment_ref");
        if (obj2 instanceof WeakReference) {
            weakReference = (WeakReference) obj2;
        } else {
            weakReference = null;
        }
        if (weakReference != null) {
            this.i = weakReference;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            gxc.m(this, "result_error_no_context", null, iu.a("CollageOperation", "onCheckAndPrepare, activity = null", null, "failed_param_no_context", "onCheckAndPrepare, activity = null"), false, 10);
            return false;
        }
        Object obj3 = map.get("current_page");
        if (obj3 instanceof String) {
            String str = (String) obj3;
        }
        rue rue = z1n.f12811a;
        if (!arrayList.isEmpty()) {
            Iterator<fue> it = arrayList.iterator();
            while (it.hasNext()) {
                if (z1n.f12811a.b(it.next()) == 0) {
                    z3 = true;
                    continue;
                } else {
                    z3 = false;
                    continue;
                }
                if (z3) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        if (z2) {
            gxc.m(this, "result_error_has_video", null, new gxc.c("failed_param_invalid", "onCheckAndPrepare, has video"), false, 10);
            return false;
        } else if (arrayList.size() < 2) {
            gxc.m(this, "result_error_count_too_less", null, new gxc.c("failed_param_invalid", null), false, 10);
            return false;
        } else if (arrayList.size() <= 9) {
            return true;
        } else {
            gxc.m(this, "result_error_count_too_much", null, new gxc.c("failed_param_invalid", null), false, 10);
            return false;
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4, types: [com.oplus.aiunit.vision.qlc] */
    /* JADX WARN: Type inference failed for: r8v10 */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        Object obj;
        qlc qlc;
        Object obj2;
        qlc B;
        fue fue;
        ArrayList<String> arrayList = this.k;
        ArrayList<fue> arrayList2 = this.j;
        tc4 tc4 = new tc4(this);
        Intrinsics.checkNotNullParameter(arrayList2, "paths");
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator<fue> it = arrayList2.iterator();
        while (true) {
            if (it.hasNext()) {
                fue next = it.next();
                MediaObject f = next.f();
                if (f instanceof qlc) {
                    qlc = (qlc) f;
                } else {
                    qlc = null;
                }
                if (qlc == 0 || (B = vlc.B(qlc)) == null || (fue = B.b) == null) {
                    obj2 = null;
                } else {
                    obj2 = fue.b;
                }
                if (obj2 == null) {
                    kg8.s("CollageDataHelper", 3, null, new t74(next), 4);
                    break;
                }
                Intrinsics.checkNotNull(obj2);
                arrayList4.add(obj2);
            } else {
                if (arrayList4.isEmpty()) {
                    obj = null;
                } else {
                    ebi.a aVar = new ebi.a();
                    aVar.f6623a = 0;
                    aVar.b = 0;
                    aVar.f = new String[]{"_data", "width", "height"};
                    aVar.g = m65.G(arrayList4.size(), "_id");
                    aVar.h = (String[]) arrayList4.toArray(new String[0]);
                    aVar.m = new e93();
                    obj = (Cursor) qci.a(aVar);
                }
                if (obj != null) {
                    Closeable closeable = (Closeable) obj;
                    try {
                        Cursor cursor = (Cursor) closeable;
                        int columnIndex = cursor.getColumnIndex("_data");
                        int columnIndex2 = cursor.getColumnIndex("width");
                        int columnIndex3 = cursor.getColumnIndex("height");
                        while (true) {
                            if (!cursor.moveToNext()) {
                                break;
                            }
                            String string = cursor.getString(columnIndex);
                            float f2 = (float) cursor.getInt(columnIndex2);
                            float f3 = (float) cursor.getInt(columnIndex3);
                            float min = Math.min(f2, f3);
                            float max = Math.max(f2, f3);
                            float f4 = 0.0f;
                            if (min > 0.0f) {
                                f4 = max / min;
                            }
                            if (f4 > 400.0f) {
                                tc4.invoke((tc4) 0);
                                arrayList3.clear();
                                break;
                            }
                            arrayList3.add(string);
                        }
                        Unit unit = Unit.INSTANCE;
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList3);
        if (!arrayList.isEmpty()) {
            this.e.post(new g31(this, 2));
            e01.c().l0(arrayList, false);
        } else {
            kg8.K("CollageOperation", "onRun, filePaths isNullOrEmpty", null);
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_process_data_invalid", "onRun, filePaths isNullOrEmpty"), false, 10);
        }
        return Unit.INSTANCE;
    }

    public final void n(Fragment fragment) {
        FragmentActivity activity = fragment.getActivity();
        if (activity != null && !yt4.a(activity)) {
            new a7l.a((Object) fragment, (Bundle) null, new pkh("router://collage/collage_activity"), (Integer) 4, (Bundle) null, false, false, (Function1) new a(activity, this), 242).a();
        }
    }

    /* compiled from: CollageOperation.kt */
    @SourceDebugExtension({"SMAP\nCollageOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/CollageOperation$realLaunchCollageForResult$1$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,276:1\n1549#2:277\n1620#2,3:278\n*S KotlinDebug\n*F\n+ 1 CollageOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/CollageOperation$realLaunchCollageForResult$1$1\n*L\n235#1:277\n235#1:278,3\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function1<Intent, Unit> {
        final /* synthetic */ FragmentActivity $it;
        final /* synthetic */ uc4 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(FragmentActivity fragmentActivity, uc4 uc4) {
            super(1);
            this.$it = fragmentActivity;
            this.this$0 = uc4;
        }

        public final void invoke(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
            FragmentActivity fragmentActivity = this.$it;
            uc4 uc4 = this.this$0;
            intent.setPackage(fragmentActivity.getPackageName());
            intent.setAction((String) y11.a.r.getValue());
            intent.putExtra("IMAGE_COUNT", uc4.j.size());
            intent.putExtra("collage_type", e7c.b(uc4.b, "collage_type"));
            ArrayList<fue> arrayList = uc4.j;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator<fue> it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(it.next().toString());
            }
            intent.putStringArrayListExtra("IMAGE_PATH_LIST", new ArrayList<>(arrayList2));
            intent.putExtra("navigate_title_text", fragmentActivity.getString(R$string.base_for_collage_back_title));
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
            invoke(intent);
            return Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
