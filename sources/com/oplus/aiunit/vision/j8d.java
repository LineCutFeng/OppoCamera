package com.oplus.aiunit.vision;

import android.content.DialogInterface;
import android.view.View;
import com.oplus.gallery.settingpage.HighlightPreferenceGroupAdapter;
import com.oplus.tbl.exoplayer2.drm.DrmSessionEventListener;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class j8d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5801a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ j8d(int i, Object obj, Object obj2) {
        this.f5801a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f5801a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                n8d n8d = (n8d) obj2;
                HashMap hashMap = (HashMap) obj;
                Intrinsics.checkNotNullParameter(n8d, "this$0");
                Intrinsics.checkNotNullParameter(hashMap, "$resultMap");
                gxc.m(n8d, "result_success", hashMap, null, false, 12);
                return;
            case 1:
                HighlightPreferenceGroupAdapter highlightPreferenceGroupAdapter = (HighlightPreferenceGroupAdapter) obj2;
                View view = (View) obj;
                Intrinsics.checkNotNullParameter(highlightPreferenceGroupAdapter, "this$0");
                Intrinsics.checkNotNullParameter(view, "$v");
                highlightPreferenceGroupAdapter.e = -1;
                highlightPreferenceGroupAdapter.z(view);
                return;
            case 2:
                bcn bcn = (bcn) obj2;
                DialogInterface dialogInterface = (DialogInterface) obj;
                if (dialogInterface != null) {
                    bcn.getClass();
                    dialogInterface.dismiss();
                }
                bcn.f2312a.finish();
                return;
            default:
                ((DrmSessionEventListener.EventDispatcher) obj2).lambda$drmKeysRemoved$4((DrmSessionEventListener) obj);
                return;
        }
    }
}
