package com.oplus.aiunit.vision;

import android.net.Uri;
import android.util.Size;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.gxc;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.business_lib.videoedit.EditVideoData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* compiled from: EditMultipleVideoOperation.kt */
@SourceDebugExtension({"SMAP\nEditMultipleVideoOperation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditMultipleVideoOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/EditMultipleVideoOperation\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,239:1\n1855#2,2:240\n*S KotlinDebug\n*F\n+ 1 EditMultipleVideoOperation.kt\ncom/oplus/gallery/business_lib/menuoperation/item/EditMultipleVideoOperation\n*L\n115#1:240,2\n*E\n"})
/* loaded from: classes8.dex */
public final class v26 extends gxc<Unit> {
    public WeakReference<Fragment> k;
    public long m;
    public final ArrayList<fue> i = new ArrayList<>();
    public final ArrayList<EditVideoData> j = new ArrayList<>();
    public final ArrayList<fue> l = new ArrayList<>();

    /* compiled from: EditMultipleVideoOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $error;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable th) {
            super(0);
            this.$error = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCheckAndPrepare, error: " + this.$error;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public v26(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Map<String, String> c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return gxc.d(this.l);
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "edit_multiple_video";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final void g(HashMap hashMap) {
        gxc.m(this, null, null, null, false, 15);
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            Map<String, Object> map = this.b;
            Object obj2 = map.get("path_list");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.List<com.oplus.gallery.business_lib.model.data.base.Path>");
            this.l.addAll((List) obj2);
            Object obj3 = map.get("fragment_ref");
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type java.lang.ref.WeakReference<androidx.fragment.app.Fragment>");
            this.k = (WeakReference) obj3;
            obj = Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_no_data", null), false, 10);
            kg8.s("EditMultipleVideoOperation", 3, null, new a(r1), 4);
        }
        return Result.m106isSuccessimpl(obj);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        Fragment fragment;
        qlc qlc;
        Uri e;
        String uri;
        int i;
        this.m = System.currentTimeMillis();
        ArrayList<EditVideoData> arrayList = this.j;
        arrayList.clear();
        ArrayList<fue> arrayList2 = this.i;
        arrayList2.clear();
        Iterator<fue> it = this.l.iterator();
        while (true) {
            String str = null;
            if (!it.hasNext()) {
                break;
            }
            fue next = it.next();
            MediaObject f = next.f();
            if (f instanceof qlc) {
                qlc = (qlc) f;
            } else {
                qlc = null;
            }
            if (!(qlc == null || (e = qlc.e()) == null || (uri = e.toString()) == null)) {
                if (qlc.G() == 3) {
                    i = 0;
                } else {
                    i = 1;
                }
                Size h = qxi.h(qlc.K(), qlc.R(), qlc.y());
                kg8.b("EditMultipleVideoOperation", 3, "loadItemDataMapFromPath rotate:" + qlc.K() + ",width:" + qlc.R() + ",height:" + qlc.y() + ",size:" + h);
                Intrinsics.checkNotNull(uri);
                int s = qlc.s();
                int width = h.getWidth();
                int height = h.getHeight();
                int d = vlc.d(qlc);
                long x = qlc.x();
                lxb A = vlc.A(qlc);
                if (A != null) {
                    str = A.F;
                }
                arrayList.add(new EditVideoData(uri, s, width, height, d, i, x, str, qlc.K(), qlc.H()));
                arrayList2.add(next);
            }
        }
        if (arrayList2.isEmpty()) {
            gxc.m(this, "result_error_no_data", null, new gxc.c("failed_param_no_data", null), false, 10);
            kg8.s("EditMultipleVideoOperation", 3, null, q26.INSTANCE, 4);
        } else {
            WeakReference<Fragment> weakReference = this.k;
            if (!(weakReference == null || (fragment = weakReference.get()) == null)) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(fragment), null, null, new s26(fragment, this, null), 3, null);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
