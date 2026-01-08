package com.oplus.gallery.photoeditor.editingvvm.aibesttake;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.s1;
import com.oplus.aiunit.vision.t1;
import com.oplus.aiunit.vision.u1;
import com.oplus.gallery.business_lib.api.IScanDM;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: AIBestTakeMenuItemViewUpdater.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/photoeditor/editingvvm/aibesttake/AIBestTakeMenuItemViewUpdater$pendingActionReceiver$1", "Landroid/content/BroadcastReceiver;", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class AIBestTakeMenuItemViewUpdater$pendingActionReceiver$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AIBestTakeMenuItemViewUpdater f14700a;

    /* compiled from: AIBestTakeMenuItemViewUpdater.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $action;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$action = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onReceive action:" + this.$action;
        }
    }

    public AIBestTakeMenuItemViewUpdater$pendingActionReceiver$1(AIBestTakeMenuItemViewUpdater aIBestTakeMenuItemViewUpdater) {
        this.f14700a = aIBestTakeMenuItemViewUpdater;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        AIBestTakeMenuItemViewUpdater aIBestTakeMenuItemViewUpdater = this.f14700a;
        kg8.c(aIBestTakeMenuItemViewUpdater.d, 3, new a(str));
        if (str != null) {
            switch (str.hashCode()) {
                case -1349799808:
                    if (str.equals("com.oplus.gallery.photoeditor.background_scan_success_action")) {
                        aIBestTakeMenuItemViewUpdater.e(t1.INSTANCE);
                        return;
                    }
                    return;
                case 6668585:
                    if (!str.equals("com.oplus.gallery.photoeditor.background_scan_manual_pending_action")) {
                        return;
                    }
                    break;
                case 411711596:
                    if (!str.equals("com.oplus.gallery.photoeditor.background_scan_pending_action")) {
                        return;
                    }
                    break;
                case 2116807975:
                    if (str.equals("com.oplus.gallery.photoeditor.background_scan_loading_action")) {
                        aIBestTakeMenuItemViewUpdater.e(new u1(((IScanDM) aIBestTakeMenuItemViewUpdater.e.getValue()).H()));
                        return;
                    }
                    return;
                default:
                    return;
            }
            aIBestTakeMenuItemViewUpdater.e(s1.INSTANCE);
        }
    }
}
