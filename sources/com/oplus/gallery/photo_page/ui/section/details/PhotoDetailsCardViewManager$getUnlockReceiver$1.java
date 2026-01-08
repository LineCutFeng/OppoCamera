package com.oplus.gallery.photo_page.ui.section.details;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.aiunit.vision.dof;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PhotoDetailsCardViewManager.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/photo_page/ui/section/details/PhotoDetailsCardViewManager$getUnlockReceiver$1", "Landroid/content/BroadcastReceiver;", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class PhotoDetailsCardViewManager$getUnlockReceiver$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ dof f14352a;

    public PhotoDetailsCardViewManager$getUnlockReceiver$1(dof dof) {
        this.f14352a = dof;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (Intrinsics.areEqual("android.intent.action.USER_PRESENT", str)) {
            dof dof = this.f14352a;
            String str2 = dof.o;
            if (Intrinsics.areEqual(str2, "JUMP_TO_FILE_MANAGER_RECEIVER_TYPE")) {
                dof.b(dof);
            } else if (Intrinsics.areEqual(str2, "START_ALBUM_SET_RECEIVER_TYPE")) {
                dof.d(dof);
            }
            dof.m();
        }
    }
}
