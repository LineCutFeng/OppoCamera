package com.oplusos.vfxsdk.doodleengine.toolkit;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.WindowManager;
import com.oplusos.vfxsdk.doodleengine.toolkit.internal.DeToolkitColorExtractorView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Toolkit.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/oplusos/vfxsdk/doodleengine/toolkit/Toolkit$dialogsReceiver$1", "Landroid/content/BroadcastReceiver;", "paint_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class Toolkit$dialogsReceiver$1 extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Toolkit f16262a;

    public Toolkit$dialogsReceiver$1(Toolkit toolkit) {
        this.f16262a = toolkit;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        Log.d(Toolkit.TAG, "home broadcast: android.intent.action.CLOSE_SYSTEM_DIALOGS");
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (Intrinsics.areEqual("android.intent.action.CLOSE_SYSTEM_DIALOGS", str)) {
            Toolkit toolkit = this.f16262a;
            if (toolkit.isColorExtractorViewShow) {
                WindowManager windowManager = toolkit.windowManager;
                if (windowManager != null) {
                    windowManager.removeView(toolkit.colorExtractorLayout);
                }
                DeToolkitColorExtractorView deToolkitColorExtractorView = toolkit.colorExtractorView;
                if (deToolkitColorExtractorView != null) {
                    deToolkitColorExtractorView.setSimpleBitmap(null);
                }
                toolkit.isColorExtractorViewShow = false;
                Log.d(Toolkit.TAG, "colorExtractorView status: removed because going to task manager");
            }
        }
    }
}
