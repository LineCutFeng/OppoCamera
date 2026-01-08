package com.oplus.gallery.framework.abilities.ocloudsync.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import com.oplus.aiunit.vision.d41;
import com.oplus.aiunit.vision.kg8;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SyncStateInfoCreator.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/framework/abilities/ocloudsync/ui/SyncStateInfoCreator$SyncStateInfoBroadcastPendingAction$pendingActionReceiver$1", "Landroid/content/BroadcastReceiver;", "ocloudsyncability_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class SyncStateInfoCreator$SyncStateInfoBroadcastPendingAction$pendingActionReceiver$1 extends BroadcastReceiver {
    public static final /* synthetic */ int b = 0;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SyncStateInfoCreator.SyncStateInfoBroadcastPendingAction f14219a;

    /* compiled from: SyncStateInfoCreator.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        final /* synthetic */ String $action;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(0);
            this.$action = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "SyncStateInfoBroadcastPendingAction, pendingActionReceiver.onReceive, action: " + this.$action;
        }
    }

    public SyncStateInfoCreator$SyncStateInfoBroadcastPendingAction$pendingActionReceiver$1(SyncStateInfoCreator.SyncStateInfoBroadcastPendingAction syncStateInfoBroadcastPendingAction) {
        this.f14219a = syncStateInfoBroadcastPendingAction;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        kg8.c("SyncStateInfoCreator", 3, new a(str));
        if (Intrinsics.areEqual("com.oplus.gallery.cloudsync.sync_state_info_pending_action", str)) {
            SyncStateInfoCreator.SyncStateInfoBroadcastPendingAction syncStateInfoBroadcastPendingAction = this.f14219a;
            if (Intrinsics.areEqual(syncStateInfoBroadcastPendingAction.d, intent.getStringExtra("action_identifier_key"))) {
                Lazy lazy = syncStateInfoBroadcastPendingAction.e;
                ((Handler) lazy.getValue()).removeCallbacksAndMessages(null);
                ((Handler) lazy.getValue()).post(new d41(syncStateInfoBroadcastPendingAction, 4));
            }
        }
    }
}
