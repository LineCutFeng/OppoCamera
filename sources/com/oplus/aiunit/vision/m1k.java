package com.oplus.aiunit.vision;

import android.content.ContentValues;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.media.MediaBrowserServiceCompat;
import com.oplus.aiunit.vision.gxc;
import com.oplus.aiunit.vision.h6n;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import com.oplus.gallery.olive_editor.OLiveEditor;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SetOliveStatusOperation.kt */
/* loaded from: classes8.dex */
public final class m1k extends gxc<Unit> {
    public WeakReference<Fragment> i;

    /* compiled from: SetOliveStatusOperation.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCheckAndPrepare, mediaItem is null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m1k(HashMap hashMap, Function2 function2) {
        super(false, hashMap, function2, null);
        Intrinsics.checkNotNullParameter(hashMap, "paramMap");
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final /* bridge */ /* synthetic */ Map c() {
        return null;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final Pair<String, String> e() {
        return this.g;
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final String f() {
        return "set_olive_enable";
    }

    @Override // com.oplus.aiunit.vision.gxc
    public final boolean h() {
        Map<String, Object> map = this.b;
        if (map.get(MediaBrowserServiceCompat.KEY_MEDIA_ITEM) == null) {
            kg8.c("SetOliveStatusOperation", 3, a.INSTANCE);
            gxc.m(this, "result_failed", null, new gxc.c("failed_param_no_data", "mediaitem is null"), false, 10);
            return false;
        } else if (map.get("fragment_ref") != null) {
            return true;
        } else {
            gxc.m(this, "result_error_no_data", null, wv4.a("CopyToOperation", "onCheckAndPrepare, fragment = null", null, "failed_param_no_context", "fragment is null"), false, 10);
            return false;
        }
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gxc
    public final Unit j() {
        Map<String, Object> map = this.b;
        Object obj = map.get(MediaBrowserServiceCompat.KEY_MEDIA_ITEM);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
        qlc qlc = (qlc) obj;
        Object obj2 = map.get("olive_enable");
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue = ((Boolean) obj2).booleanValue();
        Object obj3 = map.get("fragment_ref");
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type java.lang.ref.WeakReference<androidx.fragment.app.Fragment>");
        this.i = (WeakReference) obj3;
        Context context = zt4.f13129a;
        Unit unit = null;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        OLiveEditor create = OLiveEditor.create(context, qlc.w());
        if (create != null) {
            create.setOLiveEnable(booleanValue);
            if (qlc.X()) {
                ContentValues contentValues = new ContentValues();
                tt7 tt7 = new tt7(qlc.w());
                if (tt7.e()) {
                    contentValues.put(GalleryOpenProvider.COLUMN_ITEM_OPEN_SIZE, Long.valueOf(tt7.t()));
                    h6n.a aVar = new h6n.a();
                    aVar.f6623a = 0;
                    aVar.b = 0;
                    aVar.g = "_id = ? ";
                    String valueOf = String.valueOf(qlc.z());
                    Intrinsics.checkNotNullExpressionValue(valueOf, "valueOf(...)");
                    aVar.h = new String[]{valueOf};
                    aVar.f = new ut4(contentValues);
                    kg8.c("SetOliveStatusOperation", 3, new o1k(new h6n(aVar).a()));
                }
            } else {
                WeakReference<Fragment> weakReference = this.i;
                if (weakReference == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fragmentRef");
                    weakReference = null;
                }
                Fragment fragment = weakReference.get();
                if (fragment != null) {
                    MediaStoreScannerHelper.h(fragment.requireContext(), qlc.w(), false, null);
                }
            }
            gxc.m(this, null, null, null, false, 15);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.c("SetOliveStatusOperation", 3, n1k.INSTANCE);
            gxc.m(this, "result_failed", null, new gxc.c("failed_oliveeditor_invalid", "OLiveEditor is null"), false, 10);
        }
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.fy2
    public final void cancel() {
    }
}
