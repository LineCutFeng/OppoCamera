package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.customer.feedback.sdk.model.RequestData;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.oplus.aiunit.vision.gn3;
import com.oplus.gallery.albumsetpage.allalbum.ui.RecycleAlbumFragment;
import com.oplus.gallery.basebiz.sidepane.PageLayoutDisabledAdjust;
import com.oplus.gallery.settingpage.HighlightPreferenceGroupAdapter;
import com.oplus.gallery.standard_lib.ui.toolbar.behavior.HeaderTipScrollBehavior;
import com.oplus.log.Logger;
import com.oplus.tbl.exoplayer2.drm.DrmSessionEventListener;
import java.io.File;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes6.dex */
public final /* synthetic */ class bl3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2415a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bl3(int i, Object obj, Object obj2) {
        this.f2415a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        HeaderTipScrollBehavior headerTipScrollBehavior;
        int preferenceAdapterPosition;
        switch (this.f2415a) {
            case 0:
                Context context = (Context) this.b;
                String str2 = (String) this.c;
                gn3 gn3 = gn3.a.f4663a;
                rnk rnk = new rnk(context, 1);
                if (CloudDeviceInfoUtil.isCN()) {
                    gn3.c = rnk;
                    String packageName = context.getPackageName();
                    File externalCacheDir = context.getExternalCacheDir();
                    if (externalCacheDir != null) {
                        str = externalCacheDir.getAbsolutePath();
                    } else {
                        str = context.getCacheDir().getAbsolutePath();
                    }
                    gn3.d = str;
                    StringBuilder a2 = wdo.a(str);
                    String str3 = File.separator;
                    gn3.g = fu.a(a2, str3, "CloudKit", str3, RequestData.TYPE_LOG);
                    StringBuilder a3 = xdo.a("init processName:", str2, " businessType:cloudkit, bizSubType:, businessPkg:", packageName, ", logPath:");
                    a3.append(gn3.g);
                    Log.i("CloudNearLog", a3.toString());
                    if (gn3.d()) {
                        gn3.b(gn3.g);
                        return;
                    }
                    if (gn3.e()) {
                        Log.e("CloudNearLog", "init XLogFileSizeTooLarger deleteLogFiles ");
                        gn3.b(gn3.g);
                    }
                    gn3.e = System.currentTimeMillis();
                    Logger.Builder tracePkg = Logger.newBuilder().withHttpDelegate(new rzb()).mmapCacheDir(gn3.g).logFilePath(gn3.g).fileLogLevel(3).consoleLogLevel(-1).fileExpireDays(10).setTracePkg(packageName);
                    if (str2 == null) {
                        str2 = "";
                    }
                    Logger create = tracePkg.setProcessName(str2).setOpenIdProvider(new cn3()).create(context.getApplicationContext());
                    gn3.f4662a = create;
                    if (create != null) {
                        gn3.b = create.getSimpleLog();
                        return;
                    } else {
                        Log.e("CloudNearLog", "init logger = null");
                        return;
                    }
                } else {
                    return;
                }
            case 1:
                RecyclerView recyclerView = (RecyclerView) this.b;
                RecycleAlbumFragment recycleAlbumFragment = (RecycleAlbumFragment) this.c;
                PathInterpolator pathInterpolator = RecycleAlbumFragment.h2;
                Intrinsics.checkNotNullParameter(recyclerView, "$rv");
                Intrinsics.checkNotNullParameter(recycleAlbumFragment, "this$0");
                if (recyclerView.computeVerticalScrollOffset() > 0 && (headerTipScrollBehavior = recycleAlbumFragment.g2) != null) {
                    Lazy<LinearInterpolator> lazy = HeaderTipScrollBehavior.t;
                    headerTipScrollBehavior.f(0, false);
                    return;
                }
                return;
            case 2:
                PageLayoutDisabledAdjust pageLayoutDisabledAdjust = (PageLayoutDisabledAdjust) this.b;
                View view = (View) this.c;
                Intrinsics.checkNotNullParameter(pageLayoutDisabledAdjust, "this$0");
                Intrinsics.checkNotNullParameter(view, "$contentView");
                pageLayoutDisabledAdjust.e = view;
                pageLayoutDisabledAdjust.f = view.getVisibility();
                return;
            case 3:
                HighlightPreferenceGroupAdapter highlightPreferenceGroupAdapter = (HighlightPreferenceGroupAdapter) this.b;
                RecyclerView recyclerView2 = (RecyclerView) this.c;
                Intrinsics.checkNotNullParameter(highlightPreferenceGroupAdapter, "this$0");
                if (!highlightPreferenceGroupAdapter.b && recyclerView2 != null) {
                    String str4 = highlightPreferenceGroupAdapter.f15395a;
                    if (!TextUtils.isEmpty(str4) && str4 != null && (preferenceAdapterPosition = highlightPreferenceGroupAdapter.getPreferenceAdapterPosition(str4)) >= 0) {
                        highlightPreferenceGroupAdapter.b = true;
                        RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                        if (!(layoutManager instanceof LinearLayoutManager)) {
                            recyclerView2.smoothScrollToPosition(preferenceAdapterPosition);
                        } else {
                            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                            int findFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                            int findLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                            int coerceAtLeast = RangesKt.coerceAtLeast(preferenceAdapterPosition - 2, 0);
                            int coerceAtMost = RangesKt.coerceAtMost(preferenceAdapterPosition + 2, highlightPreferenceGroupAdapter.getItemCount() - 1);
                            if (findFirstCompletelyVisibleItemPosition == -1 && findLastCompletelyVisibleItemPosition == -1) {
                                Intrinsics.checkNotNullParameter(recyclerView2, "$recyclerView");
                                recyclerView2.smoothScrollToPosition(coerceAtLeast);
                            } else if (findFirstCompletelyVisibleItemPosition > preferenceAdapterPosition) {
                                Intrinsics.checkNotNullParameter(recyclerView2, "$recyclerView");
                                recyclerView2.smoothScrollToPosition(coerceAtLeast);
                            } else {
                                if (findLastCompletelyVisibleItemPosition < preferenceAdapterPosition) {
                                    Intrinsics.checkNotNullParameter(recyclerView2, "$recyclerView");
                                    recyclerView2.smoothScrollToPosition(coerceAtMost);
                                }
                                d3c.a(bl2.a("scrollToPositionWithRange: need not scroll -- position: ", preferenceAdapterPosition, ", first: ", preferenceAdapterPosition, ", last: "), findLastCompletelyVisibleItemPosition, "HighlightPreferenceGroupAdapter", null);
                            }
                        }
                        highlightPreferenceGroupAdapter.e = preferenceAdapterPosition;
                        highlightPreferenceGroupAdapter.notifyItemChanged(preferenceAdapterPosition);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((DrmSessionEventListener.EventDispatcher) this.b).lambda$drmKeysRestored$3((DrmSessionEventListener) this.c);
                return;
        }
    }
}
