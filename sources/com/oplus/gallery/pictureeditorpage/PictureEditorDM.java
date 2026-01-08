package com.oplus.gallery.pictureeditorpage;

import android.app.Activity;
import android.app.WallpaperManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.d9h;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mq1;
import com.oplus.aiunit.vision.pkh;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.albumsetpage.selection.pictures.ui.SelectionActivity;
import com.oplus.gallery.business_lib.api.IPictureEditorDM;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PictureEditorDM.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/PictureEditorDM;", "Lcom/oplus/gallery/business_lib/api/IPictureEditorDM;", "<init>", "()V", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class PictureEditorDM implements IPictureEditorDM {
    @Override // com.oplus.gallery.business_lib.api.IPictureEditorDM
    public final void a(Activity activity, Uri uri) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(uri, "pickedItem");
        try {
            WallpaperManager instance = WallpaperManager.getInstance(activity);
            if (instance == null) {
                kg8.o("WallpaperSetUtil", "setWallPaper, mWallpaperManager is null", null);
                return;
            }
            Intent cropAndSetWallpaperIntent = instance.getCropAndSetWallpaperIntent(uri);
            cropAndSetWallpaperIntent.putExtra(TypedValues.TransitionType.S_FROM, zt4.f13129a.getPackageName());
            activity.startActivity(cropAndSetWallpaperIntent);
        } catch (Exception e) {
            while (true) {
                mq1.b("setWallpaperSystem:exception = ", e, "WallpaperSetUtil", null);
                return;
            }
        }
    }

    @Override // com.oplus.gallery.business_lib.api.IPictureEditorDM
    public final void b(SelectionActivity selectionActivity, Uri uri) {
        Intrinsics.checkNotNullParameter(selectionActivity, "activity");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Bundle extras = selectionActivity.getIntent().getExtras();
        if (extras != null) {
            new a7l.a((Object) selectionActivity, extras, new pkh("router://picture3d/gallery_action_transit_activity"), (Integer) null, (Bundle) null, false, false, (Function1) new d9h(uri, extras), 248).a();
            selectionActivity.finish();
        }
    }
}
