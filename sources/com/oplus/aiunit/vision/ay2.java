package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import com.oplus.aiunit.vision.y11;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.gallery.basebiz.viewgallery.ViewGalleryActivity;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* compiled from: CameraViewAction.kt */
/* loaded from: classes8.dex */
public final class ay2 extends fln {
    public final String b = "router://picture3d/picture_fragment";
    public final String c = "CameraViewAction";

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ay2(ViewGalleryActivity viewGalleryActivity, l6b l6b) {
        super(viewGalleryActivity, l6b);
        Intrinsics.checkNotNullParameter(viewGalleryActivity, "activity");
        Intrinsics.checkNotNullParameter(l6b, "intentFilter");
    }

    @Override // com.oplus.aiunit.vision.fln
    public final String b() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.fln
    public final boolean d(ka7 ka7, Intent intent) {
        fue fue;
        String str;
        Intrinsics.checkNotNullParameter(ka7, "ensuredIntent");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        boolean z = false;
        if (!(StringsKt__StringsJVMKt.equals((String) y11.a.s.getValue(), intent.getAction(), true))) {
            String g = p7b.g(intent, "media-from");
            boolean z2 = StringsKt__StringsJVMKt.equals("from_camera", g, true);
            boolean z3 = StringsKt__StringsJVMKt.equals("from_ai_id_photo", g, true);
            if (!z2 && !z3) {
                return false;
            }
        }
        qi8.c(yx2.INSTANCE, new zx2(this, intent));
        fue a2 = a(intent);
        if (a2 == null) {
            return false;
        }
        boolean c = fy6.c();
        Bundle bundle = new Bundle();
        boolean areEqual = Intrinsics.areEqual(a2.g(), lxb.n0);
        if (!c && !hh2.c && !areEqual) {
            z = true;
        }
        if (c) {
            fue = t1l.v0;
        } else {
            fue = t1l.u0;
        }
        if (z) {
            str = "/Share/Model";
        } else {
            str = "/Ext/Model";
        }
        bundle.putString("media_model_type", str);
        bundle.putString("media-set-path", fue.toString());
        bundle.putString("media-item-path", a2.toString());
        bundle.putBoolean("from-external", true);
        bundle.putString("current_page", "from_camera");
        bundle.putInt("init_screen_orientation", ft.a(p7b.d(2, intent, "init_screen_orientation")));
        bundle.putBoolean("enable_thumbLine_preview", p7b.b("enable_thumbLine_preview", true, intent));
        bundle.putBoolean("key_force_finish_activity", true);
        Unit unit = Unit.INSTANCE;
        f(bundle, this.b);
        WeakReference weakReference = new WeakReference(this.f4198a);
        rkb.f9520a.getClass();
        rkb.c("photo_page", weakReference);
        rkb.d("3");
        kg8.e("CameraViewAction", "onHandleIntent, handle by CameraViewAction.isLocked=" + c, null);
        return true;
    }

    @Override // com.oplus.aiunit.vision.fln
    public final void e(l6b l6b) {
        Intrinsics.checkNotNullParameter(l6b, "intentFilter");
        l6b.a("android.intent.action.VIEW");
        l6b.a("com.android.camera.action.REVIEW");
        l6b.a((String) y11.a.s.getValue());
        l6b.b("android.intent.category.DEFAULT");
        l6b.b("android.intent.category.VOICE");
        l6b.d(BusinessConstants.AI_RECALL_RESOURCE_FILE);
        l6b.d("content");
        l6b.c(VideoUtils.IMAGE_UNSPECIFIED);
        l6b.c(VideoUtils.VIDEO_UNSPECIFIED);
    }
}
