package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.view.View;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity;

/* compiled from: MemoriesActivity.java */
/* loaded from: classes11.dex */
public final class qsc extends View.AccessibilityDelegate {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MemoriesActivity f9148a;

    public qsc(MemoriesActivity memoriesActivity) {
        this.f9148a = memoriesActivity;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void sendAccessibilityEvent(View view, int i) {
        String str = null;
        sum.a("sendAccessibilityEvent eventType = ", i, "MemoriesActivity", null);
        MemoriesActivity memoriesActivity = this.f9148a;
        mu8 mu8 = memoriesActivity.S;
        if (mu8 != null) {
            long a2 = mu8.f7335a.a() / 1000;
            long Y0 = memoriesActivity.S.Y0() / 1000;
            String string = memoriesActivity.getResources().getString(R$string.videoeditor_talkback_seek_bar_duration, Long.valueOf(a2 / 60), Long.valueOf(a2 % 60), Long.valueOf(Y0 / 60), Long.valueOf(Y0 % 60));
            if3.b("sendAccessibilityEvent durationStr = ", string, "MemoriesActivity", null);
            str = string;
        }
        if (i == 4) {
            if (!TextUtils.isEmpty(str)) {
                memoriesActivity.e0.setContentDescription(str);
            }
        } else if (i == 32768 && !TextUtils.isEmpty(str)) {
            memoriesActivity.e0.setContentDescription(str);
        }
        super.sendAccessibilityEvent(view, i);
    }
}
