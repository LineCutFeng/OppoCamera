package com.oplus.gallery.videoeditorpage.common.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.kg8;

/* loaded from: classes11.dex */
public class SDCardBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public ch6 f15633a;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ch6 ch6;
        if (this.f15633a != null) {
            String action = intent.getAction();
            kg8.B("SDCardBroadcastReceiver", "onReceive, action = " + action);
            if (action != null && action.equals("android.intent.action.MEDIA_EJECT") && (ch6 = this.f15633a) != null) {
                ch6.n0();
                this.f15633a.j(7);
            }
        }
    }
}
