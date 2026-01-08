package com.oplus.aiunit.vision;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import androidx.lifecycle.LifecycleOwnerKt;
import com.oplus.aiunit.vision.mtb;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.pictureeditorpage.wallpaper.SetAsWallpaperActivity;
import com.oplus.gallery.videoeditorpage.utlis.NetworkPermissionHelper;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class nje implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7621a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nje(Object obj, int i) {
        this.f7621a = i;
        this.b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.f7621a;
        boolean z = true;
        Object obj = this.b;
        switch (i2) {
            case 0:
                qje qje = (qje) obj;
                Intrinsics.checkNotNullParameter(qje, "this$0");
                if (i != -1) {
                    qje.a();
                    return;
                }
                return;
            case 1:
                dm9 dm9 = (dm9) obj;
                Intrinsics.checkNotNullParameter(dm9, "this$0");
                if (e8k.g()) {
                    kg8.K("HDRVideoTransformOperation", "createTransformDialog.onClick() isFastDoubleClick", null);
                }
                if ((dialogInterface instanceof Dialog) && ((Dialog) dialogInterface).isShowing()) {
                    kg8.e("HDRVideoTransformOperation", "createTransformDialog onClick cancel", null);
                    dm9.n();
                    return;
                }
                return;
            case 2:
                SetAsWallpaperActivity setAsWallpaperActivity = (SetAsWallpaperActivity) obj;
                int i3 = SetAsWallpaperActivity.f0;
                Intrinsics.checkNotNullParameter(setAsWallpaperActivity, "this$0");
                if (i == 0 || i == 1 || i == 2) {
                    mtb mtb = setAsWallpaperActivity.U;
                    if (mtb == null || !mtb.f()) {
                        z = false;
                    }
                    if (!z) {
                        mtb mtb2 = setAsWallpaperActivity.U;
                        if (mtb2 == null) {
                            mtb.a aVar = new mtb.a((Context) setAsWallpaperActivity, false);
                            aVar.k(R$string.picture_wallpaper);
                            aVar.e(false);
                            mtb mtb3 = (mtb) aVar.a();
                            mtb3.k();
                            setAsWallpaperActivity.U = mtb3;
                        } else {
                            mtb2.k();
                        }
                        ew4.d(LifecycleOwnerKt.getLifecycleScope(setAsWallpaperActivity), tfj.b(Dispatchers.INSTANCE), null, new SetAsWallpaperActivity.e(i), new vd8() { // from class: com.oplus.aiunit.vision.f1k
                            @Override // com.oplus.aiunit.vision.vd8
                            public final void c(qd8 qd8) {
                                int i4 = SetAsWallpaperActivity.f0;
                                SetAsWallpaperActivity setAsWallpaperActivity2 = SetAsWallpaperActivity.this;
                                Intrinsics.checkNotNullParameter(setAsWallpaperActivity2, "this$0");
                                setAsWallpaperActivity2.x0().sendEmptyMessage(2);
                            }
                        }, 2);
                        return;
                    }
                    return;
                } else if (i == 3) {
                    String a2 = wnn.a(setAsWallpaperActivity);
                    Intent intent = new Intent("com.nearme.themespace.SET_WALLPAPER");
                    intent.setPackage(a2);
                    intent.putExtra("back_directly", false);
                    intent.addFlags(268435456);
                    try {
                        setAsWallpaperActivity.startActivity(intent);
                        return;
                    } catch (Exception e) {
                        kg8.K("WallpaperSetUtil", "startWallpaperActivity, start failed", e);
                        return;
                    }
                } else {
                    return;
                }
            default:
                Function0 function0 = (Function0) obj;
                Lazy lazy = NetworkPermissionHelper.f15696a;
                vid.h(true);
                dialogInterface.dismiss();
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
        }
    }
}
