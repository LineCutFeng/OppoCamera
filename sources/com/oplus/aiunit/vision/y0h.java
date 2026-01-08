package com.oplus.aiunit.vision;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.gxc;
import com.oplus.gallery.business_lib.fileprocessor.BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1;
import com.oplus.gallery.business_lib.fileprocessor.FileProcessScene;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoToOcrScannerOperation.kt */
@SourceDebugExtension({"SMAP\nPhotoToOcrScannerOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoToOcrScannerOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/PhotoToOcrScannerOperation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,186:1\n1#2:187\n1#2:198\n1603#3,9:188\n1855#3:197\n1856#3:199\n1612#3:200\n*S KotlinDebug\n*F\n+ 1 PhotoToOcrScannerOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/PhotoToOcrScannerOperation\n*L\n141#1:198\n141#1:188,9\n141#1:197\n141#1:199\n141#1:200\n*E\n"})
/* loaded from: classes8.dex */
public final class y0h extends gxc<Unit> {
    public WeakReference<Activity> i;
    public boolean j;
    public boolean k;
    public List<fue> l = CollectionsKt.emptyList();

    /* compiled from: PhotoToOcrScannerOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCheckAndPrepare, context is null";
        }
    }

    /* compiled from: PhotoToOcrScannerOperation.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCheckAndPrepare, type is null";
        }
    }

    /* compiled from: PhotoToOcrScannerOperation.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCheckAndPrepare, path is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y0h(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return new Pair<>(String.valueOf(this.l.size()), "0");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "rename_file";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        Activity activity;
        Unit unit;
        Boolean bool;
        Boolean bool2;
        boolean z;
        boolean z2;
        Map<String, Object> map = this.b;
        Object obj = map.get("activity");
        List list = null;
        if (obj instanceof Activity) {
            activity = (Activity) obj;
        } else {
            activity = null;
        }
        if (activity != null) {
            this.i = new WeakReference<>(activity);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.H("PhotoToOcrScannerOperation", 3, a.INSTANCE);
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_no_data", null), false, 10);
            return false;
        }
        Object obj2 = map.get("type_pdf");
        if (obj2 instanceof Boolean) {
            bool = (Boolean) obj2;
        } else {
            bool = null;
        }
        if (bool != null) {
            this.j = bool.booleanValue();
            Object obj3 = map.get("type_super_text");
            if (obj3 instanceof Boolean) {
                bool2 = (Boolean) obj3;
            } else {
                bool2 = null;
            }
            if (bool2 != null) {
                z = bool2.booleanValue();
            } else {
                z = false;
            }
            this.k = z;
            Object obj4 = map.get("path_list");
            if (obj4 instanceof List) {
                list = (List) obj4;
            }
            List list2 = list;
            if (list2 == null || list2.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                kg8.H("PhotoToOcrScannerOperation", 3, c.INSTANCE);
                gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_no_data", "onCheckAndPrepare, path is null"), false, 10);
                return false;
            }
            this.l = CollectionsKt.toList(list);
            return true;
        }
        kg8.H("PhotoToOcrScannerOperation", 3, b.INSTANCE);
        gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_no_data", null), false, 10);
        return false;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        Activity activity;
        Lifecycle lifecycle;
        WeakReference<Activity> weakReference = this.i;
        if (weakReference != null) {
            activity = weakReference.get();
        } else {
            activity = null;
        }
        if (activity == null) {
            kg8.s("PhotoToOcrScannerOperation", 3, null, z0h.INSTANCE, 4);
            gxc.m(this, "result_error_no_context", null, new gxc.c("failed_param_no_context", "onRun, no activity"), false, 10);
        } else {
            yv7 yv7 = new yv7(activity, this.l, new b1h(this, activity), FileProcessScene.DOWNLOAD_ORIGIN_SCENE_TO_OCR_SCANNER);
            yv7.f = true;
            yv7.a();
            yv7.g = new dok(this);
            mp1 b2 = yv7.b();
            if (b2 != null) {
                wv7.c(b2);
                WeakReference<Lifecycle> weakReference2 = this.h;
                if (!(weakReference2 == null || (lifecycle = weakReference2.get()) == null)) {
                    Intrinsics.checkNotNull(lifecycle);
                    Intrinsics.checkNotNullParameter(b2, "<this>");
                    Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                    fw4.d(new BaseFileProcessTask$Companion$autoCancelWhenOnDestroy$1(lifecycle, b2));
                }
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
