package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.oplus.gallery.basebiz.permission.IntegratePermissionManager;
import com.oplus.gallery.mappage.GpsDialogFragment;
import com.oplus.gallery.videoeditorpage.video.business.wallpaper.EditorWallpaperTrimUIController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class g4b implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4413a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g4b(Object obj, int i) {
        this.f4413a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        String str;
        int i2 = this.f4413a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                IntegratePermissionManager integratePermissionManager = (IntegratePermissionManager) obj;
                Intrinsics.checkNotNullParameter(integratePermissionManager, "this$0");
                dialogInterface.dismiss();
                integratePermissionManager.g(false);
                return;
            case 1:
                trd.invoke$lambda$0((zrd) obj, dialogInterface, i);
                return;
            case 2:
                GpsDialogFragment gpsDialogFragment = (GpsDialogFragment) obj;
                int i3 = GpsDialogFragment.f;
                Intrinsics.checkNotNullParameter(gpsDialogFragment, "this$0");
                dialogInterface.dismiss();
                if (gpsDialogFragment.d) {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    StringBuilder sb = new StringBuilder("package:");
                    FragmentActivity activity = gpsDialogFragment.getActivity();
                    if (activity != null) {
                        str = activity.getPackageName();
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    intent.setData(Uri.parse(sb.toString()));
                    gpsDialogFragment.startActivity(intent);
                } else {
                    gpsDialogFragment.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                }
                Function0<Unit> function0 = gpsDialogFragment.e;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            default:
                EditorWallpaperTrimUIController editorWallpaperTrimUIController = (EditorWallpaperTrimUIController) obj;
                int i4 = EditorWallpaperTrimUIController.b0;
                Intrinsics.checkNotNullParameter(editorWallpaperTrimUIController, "this$0");
                e8k.b = System.currentTimeMillis();
                editorWallpaperTrimUIController.t.o();
                return;
        }
    }
}
