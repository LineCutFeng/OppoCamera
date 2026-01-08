package com.oplus.gallery.sharepage.view;

import android.content.BroadcastReceiver;
import com.oplus.aiunit.vision.vdo;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: ShareViewBinding.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/sharepage/view/ShareViewBinding$actionCloseSystemDialogReceiver$1", "Landroid/content/BroadcastReceiver;", "sharepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class ShareViewBinding$actionCloseSystemDialogReceiver$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShareViewBinding f15484a;

    /* compiled from: ShareViewBinding.kt */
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

    /* compiled from: ShareViewBinding.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ String $reason;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(0);
            this.$reason = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return vdo.a(new StringBuilder("onReceive:reason = "), this.$reason, " ,support reasons = recentapps");
        }
    }

    public ShareViewBinding$actionCloseSystemDialogReceiver$1(ShareViewBinding shareViewBinding) {
        this.f15484a = shareViewBinding;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003f, code lost:
        if (com.oplus.aiunit.vision.q72.c() == true) goto L_0x0043;
     */
    @Override // android.content.BroadcastReceiver
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onReceive(android.content.Context r4, android.content.Intent r5) {
        /*
            r3 = this;
            if (r5 == 0) goto L_0x0007
            java.lang.String r4 = r5.getAction()
            goto L_0x0008
        L_0x0007:
            r4 = 0
        L_0x0008:
            com.oplus.gallery.sharepage.view.ShareViewBinding$actionCloseSystemDialogReceiver$1$a r0 = new com.oplus.gallery.sharepage.view.ShareViewBinding$actionCloseSystemDialogReceiver$1$a
            r0.<init>(r4)
            r1 = 3
            java.lang.String r2 = "ShareViewBinding"
            com.oplus.aiunit.vision.kg8.c(r2, r1, r0)
            java.lang.String r0 = "android.intent.action.CLOSE_SYSTEM_DIALOGS"
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r4 == 0) goto L_0x0058
            java.lang.String r4 = "reason"
            java.lang.String r4 = r5.getStringExtra(r4)
            com.oplus.gallery.sharepage.view.ShareViewBinding$actionCloseSystemDialogReceiver$1$b r5 = new com.oplus.gallery.sharepage.view.ShareViewBinding$actionCloseSystemDialogReceiver$1$b
            r5.<init>(r4)
            r0 = 2
            com.oplus.aiunit.vision.kg8.i(r2, r5, r0)
            if (r4 == 0) goto L_0x0058
            java.lang.String r5 = "recentapps"
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L_0x0058
            com.oplus.gallery.sharepage.view.ShareViewBinding r3 = r3.f15484a
            com.oplus.aiunit.vision.q72 r4 = r3.h0
            if (r4 == 0) goto L_0x0042
            boolean r4 = com.oplus.aiunit.vision.q72.c()
            r5 = 1
            if (r4 != r5) goto L_0x0042
            goto L_0x0043
        L_0x0042:
            r5 = 0
        L_0x0043:
            if (r5 == 0) goto L_0x0058
            com.oplus.gallery.sharepage.widget.RoundLinearLayout r4 = r3.f
            if (r4 == 0) goto L_0x0058
            android.view.View r3 = r3.f15482a
            android.content.Context r3 = r3.getContext()
            int r5 = com.support.appcompat.R$color.coui_color_background_elevatedWithCard
            int r3 = androidx.core.content.ContextCompat.getColor(r3, r5)
            r4.setBackgroundColor(r3)
        L_0x0058:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.sharepage.view.ShareViewBinding$actionCloseSystemDialogReceiver$1.onReceive(android.content.Context, android.content.Intent):void");
    }
}
