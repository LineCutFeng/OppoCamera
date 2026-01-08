package com.oplus.aiunit.vision;

import android.content.Intent;
import android.os.Bundle;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.pictureeditorpage.PhotoEditorActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GalleryEditViewAction.kt */
/* loaded from: classes10.dex */
public final class gj8 extends zo1<Bundle> {
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gj8(PhotoEditorActivity photoEditorActivity, l6b l6b) {
        super(photoEditorActivity, l6b);
        Intrinsics.checkNotNullParameter(photoEditorActivity, "activity");
        Intrinsics.checkNotNullParameter(l6b, "intentFilter");
    }

    @Override // com.oplus.aiunit.vision.fln
    public final String b() {
        return "GalleryEditViewAction";
    }

    @Override // com.oplus.aiunit.vision.fln
    public final boolean d(ka7 ka7, Intent intent) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        Intrinsics.checkNotNullParameter(ka7, "ensuredIntent");
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        String stringExtra = ka7.f6245a.getStringExtra("edit_skill");
        boolean z15 = true;
        if (Intrinsics.areEqual(stringExtra, PhotoEditorType.NORMAL.getTag())) {
            z = true;
        } else {
            z = Intrinsics.areEqual(stringExtra, PhotoEditorType.TRANSFORM.getTag());
        }
        if (z) {
            z2 = true;
        } else {
            z2 = Intrinsics.areEqual(stringExtra, PhotoEditorType.IMAGE_QUALITY_ENHANCE.getTag());
        }
        if (z2) {
            z3 = true;
        } else {
            z3 = Intrinsics.areEqual(stringExtra, PhotoEditorType.PASSERBY_ELIMINATE.getTag());
        }
        if (z3) {
            z4 = true;
        } else {
            z4 = Intrinsics.areEqual(stringExtra, PhotoEditorType.AI_ELIMINATE.getTag());
        }
        if (z4) {
            z5 = true;
        } else {
            z5 = Intrinsics.areEqual(stringExtra, PhotoEditorType.PRIVACY_WATERMARK.getTag());
        }
        if (z5) {
            z6 = true;
        } else {
            z6 = Intrinsics.areEqual(stringExtra, PhotoEditorType.AI_REPAIR_DEBLUR.getTag());
        }
        if (z6) {
            z7 = true;
        } else {
            z7 = Intrinsics.areEqual(stringExtra, PhotoEditorType.AI_SCENERY.getTag());
        }
        if (z7) {
            z8 = true;
        } else {
            z8 = Intrinsics.areEqual(stringExtra, PhotoEditorType.AI_REPAIR_DEREFLECTION.getTag());
        }
        if (z8) {
            z9 = true;
        } else {
            z9 = Intrinsics.areEqual(stringExtra, PhotoEditorType.AI_COMPOSITION.getTag());
        }
        if (z9) {
            z10 = true;
        } else {
            z10 = Intrinsics.areEqual(stringExtra, PhotoEditorType.WATERMARK_CAMERA.getTag());
        }
        if (z10) {
            z11 = true;
        } else {
            z11 = Intrinsics.areEqual(stringExtra, PhotoEditorType.AI_BESTTAKE.getTag());
        }
        if (z11) {
            z12 = true;
        } else {
            z12 = Intrinsics.areEqual(stringExtra, PhotoEditorType.AI_LIGHTING.getTag());
        }
        if (z12) {
            z13 = true;
        } else {
            z13 = Intrinsics.areEqual(stringExtra, PhotoEditorType.PORTRAIT_BLUR.getTag());
        }
        if (z13) {
            z14 = true;
        } else {
            z14 = Intrinsics.areEqual(stringExtra, PhotoEditorType.OLIVE_SLOW_MOTION.getTag());
        }
        if (!z14 && stringExtra != null) {
            z15 = false;
        }
        if (z15) {
            i(intent);
        }
        return z15;
    }

    @Override // com.oplus.aiunit.vision.fln
    public final void e(l6b l6b) {
        Intrinsics.checkNotNullParameter(l6b, "intentFilter");
        l6b.e = true;
    }

    @Override // com.oplus.aiunit.vision.zo1
    public final Bundle j(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, Constants.MessagerConstants.INTENT_KEY);
        String g = p7b.g(intent, "media-from");
        boolean b = p7b.b("support_photo_restore", false, intent);
        Bundle bundle = new Bundle();
        bundle.putString("media-from", g);
        bundle.putBoolean("support_photo_restore", b);
        Bundle extras = intent.getExtras();
        if (extras != null) {
            bundle.putAll(extras);
        }
        return bundle;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.oplus.aiunit.vision.zo1
    public final void k(Bundle bundle) {
        f(bundle, "router://photoedit/editing_fragment");
    }
}
