package com.oplus.aiunit.vision;

import android.app.Activity;
import com.coui.appcompat.bottomfloatingtoolbar.ItemViewAnimatorImpl;
import com.coui.appcompat.searchview.COUISearchBar;
import com.coui.appcompat.searchview.ImeInsetsAnimationCallback;
import com.oplus.gallery.addon.osense.CpuFrequencyManager;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.SyncStateInfoCreator;
import com.oplus.gallery.videoeditorpage.memories.app.MemoriesActivity;
import com.oplus.tbl.exoplayer2.offline.DownloadHelper;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class ubb implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f10739a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ubb(int i, Object obj, Object obj2) {
        this.f10739a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f10739a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((ItemViewAnimatorImpl) obj2).lambda$setAttachAnimation$3((Runnable) obj);
                return;
            case 1:
                ((COUISearchBar) obj2).lambda$setImeInsetsAnimationCallback$4((ImeInsetsAnimationCallback) obj);
                return;
            case 2:
                Activity activity = (Activity) obj2;
                SyncStateInfoCreator.y yVar = (SyncStateInfoCreator.y) obj;
                Intrinsics.checkNotNullParameter(activity, "$activity");
                Intrinsics.checkNotNullParameter(yVar, "this$0");
                if (yt4.a(activity)) {
                    kg8.H("SyncStateInfoCreator", 3, SyncStateInfoCreator.y.a.b.INSTANCE);
                    return;
                } else {
                    yVar.a(activity);
                    return;
                }
            case 3:
                CpuFrequencyManager.Action action = muc.k;
                ((muc) obj2).k();
                rsc rsc = (rsc) ((e6n) obj);
                rsc.getClass();
                int i2 = MemoriesActivity.s0;
                MemoriesActivity memoriesActivity = rsc.f9601a;
                memoriesActivity.getClass();
                memoriesActivity.runOnUiThread(new tt3(memoriesActivity, 3));
                return;
            default:
                ((DownloadHelper) obj2).lambda$onMediaPreparationFailed$5((IOException) obj);
                return;
        }
    }
}
