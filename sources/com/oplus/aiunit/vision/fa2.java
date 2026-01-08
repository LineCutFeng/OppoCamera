package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.widget.Toast;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.basebiz.uikit.fragment.BaseFragment;
import com.oplus.gallery.business_lib.helper.BottomMenuHelper;
import com.oplus.gallery.business_lib.menuoperation.track.TrackCallerEntry;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BottomMenuHelper.kt */
/* loaded from: classes8.dex */
public final class fa2 extends Lambda implements Function1<Set<? extends fue>, Unit> {
    final /* synthetic */ BaseFragment $fragment;
    final /* synthetic */ TrackCallerEntry $trackCallerEntry;
    final /* synthetic */ BottomMenuHelper this$0;

    /* compiled from: BottomMenuHelper.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Set<fue> $set;
        final /* synthetic */ TrackCallerEntry $trackCallerEntry;
        final /* synthetic */ BottomMenuHelper this$0;

        /* compiled from: BottomMenuHelper.kt */
        /* renamed from: com.oplus.aiunit.vision.fa2$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0180a extends Lambda implements Function2<String, Map<String, ? extends Object>, Unit> {
            final /* synthetic */ BottomMenuHelper this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0180a(BottomMenuHelper bottomMenuHelper) {
                super(2);
                this.this$0 = bottomMenuHelper;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Map<String, ? extends Object> map) {
                invoke(str, map);
                return Unit.INSTANCE;
            }

            public final void invoke(String str, Map<String, ? extends Object> map) {
                WeakReference<nrj> weakReference;
                nrj nrj;
                Intrinsics.checkNotNullParameter(str, AIAskManager.TRACE_EVENT_KEY_RESULT_CODE);
                kg8.b("BottomMenuHelper", 3, "onPhotoToPdfClick on complete: resultCode:" + str + "resultMap:" + map);
                if (Intrinsics.areEqual(str, "result_success") && (weakReference = this.this$0.b) != null && (nrj = weakReference.get()) != null) {
                    nrj.exitSelectionMode();
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BottomMenuHelper bottomMenuHelper, Set<fue> set, TrackCallerEntry trackCallerEntry) {
            super(0);
            this.this$0 = bottomMenuHelper;
            this.$set = set;
            this.$trackCallerEntry = trackCallerEntry;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            BaseActivity baseActivity;
            BaseActivity baseActivity2;
            BaseActivity baseActivity3;
            Unit unit;
            BaseActivity baseActivity4;
            Resources resources;
            BottomMenuHelper bottomMenuHelper = this.this$0;
            Set<fue> set = this.$set;
            TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
            C0180a aVar = new C0180a(bottomMenuHelper);
            Lazy<Integer> lazy = BottomMenuHelper.o;
            bottomMenuHelper.getClass();
            int size = set.size();
            WeakReference<BaseActivity> weakReference = bottomMenuHelper.f13559a;
            HashMap<String, Object> hashMap = null;
            if (size > 99) {
                Toast.makeText(weakReference != null ? weakReference.get() : null, (weakReference == null || (baseActivity4 = weakReference.get()) == null || (resources = baseActivity4.getResources()) == null) ? null : resources.getQuantityString(R$plurals.base_convert_photo_to_pdf_exceed_limit, 99, 99), 0).show();
                kg8.l("BottomMenuHelper", 3, "onPhotoToPdfClick, outof limit count", null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (fue fue : set) {
                MediaObject f = fue.f();
                qlc qlc = f instanceof qlc ? (qlc) f : null;
                if (qlc != null) {
                    String w = qlc.w();
                    if (w != null) {
                        Intrinsics.checkNotNull(w);
                        arrayList.add(w);
                        z = z || vlc.x(qlc);
                        if (z) {
                            break;
                        }
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        kg8.H("BottomMenuHelper", 5, new ma2(qlc));
                    }
                }
            }
            if (z) {
                Toast.makeText(weakReference != null ? weakReference.get() : null, (weakReference == null || (baseActivity3 = weakReference.get()) == null) ? null : baseActivity3.getString(R$string.enter_error_has_video_tip), 0).show();
                kg8.l("BottomMenuHelper", 3, "onPhotoToPdfClick, Video cannot to pdf", null);
                return;
            }
            boolean e = bq4.e("get_super_text_v3_jump_ocr_scanner_supported", false, 6);
            kg8.c("BottomMenuHelper", 3, new na2(e));
            if (e) {
                if (!(weakReference == null || (baseActivity2 = weakReference.get()) == null)) {
                    x0h x0h = new x0h();
                    Intrinsics.checkNotNullParameter(baseActivity2, "activity");
                    x0h.d = baseActivity2;
                    x0h.e = Boolean.TRUE;
                    List<fue> list = CollectionsKt.toList(set);
                    Intrinsics.checkNotNullParameter(list, "mediaIds");
                    x0h.g = list;
                    x0h.f8198a = trackCallerEntry;
                    hashMap = x0h.a();
                }
                bottomMenuHelper.e = jxc.f(53, hashMap, new oa2(aVar), 8);
                return;
            }
            if (!(weakReference == null || (baseActivity = weakReference.get()) == null)) {
                f1h f1h = new f1h();
                Intrinsics.checkNotNullParameter(baseActivity, "context");
                f1h.d = baseActivity;
                Intrinsics.checkNotNullParameter(arrayList, "currentFileList");
                f1h.e = arrayList;
                List<fue> list2 = CollectionsKt.toList(set);
                Intrinsics.checkNotNullParameter(list2, "pathList");
                f1h.f = list2;
                f1h.f8198a = trackCallerEntry;
                hashMap = f1h.a();
            }
            bottomMenuHelper.e = jxc.f(49, hashMap, new pa2(aVar), 8);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fa2(BottomMenuHelper bottomMenuHelper, BaseFragment baseFragment, TrackCallerEntry trackCallerEntry) {
        super(1);
        this.this$0 = bottomMenuHelper;
        this.$fragment = baseFragment;
        this.$trackCallerEntry = trackCallerEntry;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Set<? extends fue> set) {
        invoke((Set<fue>) set);
        return Unit.INSTANCE;
    }

    public final void invoke(Set<fue> set) {
        nrj nrj;
        Set<fue> selectedItems;
        Intrinsics.checkNotNullParameter(set, "set");
        WeakReference<nrj> weakReference = this.this$0.b;
        if (weakReference != null && (nrj = weakReference.get()) != null && (selectedItems = nrj.getSelectedItems()) != null) {
            BottomMenuHelper bottomMenuHelper = this.this$0;
            BaseFragment baseFragment = this.$fragment;
            TrackCallerEntry trackCallerEntry = this.$trackCallerEntry;
            mdi mdi = bottomMenuHelper.m;
            Context context = baseFragment.getContext();
            a aVar = new a(bottomMenuHelper, set, trackCallerEntry);
            mdi.getClass();
            mdi.b(context, selectedItems, aVar);
        }
    }
}
