package com.oplus.gallery.videoeditorpage.video.business.caption;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import kotlin.Metadata;

/* compiled from: CaptionInputDialogFragment.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/videoeditorpage/video/business/caption/CaptionInputDialogFragment$registerScreenReceiver$1", "Landroid/content/BroadcastReceiver;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class CaptionInputDialogFragment$registerScreenReceiver$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CaptionInputDialogFragment f15717a;

    public CaptionInputDialogFragment$registerScreenReceiver$1(CaptionInputDialogFragment captionInputDialogFragment) {
        this.f15717a = captionInputDialogFragment;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (str != null) {
            int hashCode = str.hashCode();
            CaptionInputDialogFragment captionInputDialogFragment = this.f15717a;
            if (hashCode != -2128145023) {
                if (hashCode == -1454123155 && str.equals("android.intent.action.SCREEN_ON")) {
                    captionInputDialogFragment.y = true;
                    if (captionInputDialogFragment.A) {
                        captionInputDialogFragment.Q1(false);
                    }
                }
            } else if (str.equals("android.intent.action.SCREEN_OFF")) {
                captionInputDialogFragment.y = false;
                captionInputDialogFragment.A = captionInputDialogFragment.u;
            }
        }
    }
}
