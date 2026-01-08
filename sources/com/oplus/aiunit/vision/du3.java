package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.oplus.gallery.videoeditorpage.video.business.music.source.cloud.CloudSongLibFragment;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes9.dex */
public final /* synthetic */ class du3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3415a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ du3(CloudSongLibFragment cloudSongLibFragment, FragmentActivity fragmentActivity, RecyclerView recyclerView) {
        this.b = cloudSongLibFragment;
        this.c = fragmentActivity;
        this.d = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2 = this.f3415a;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                Function0 function0 = (Function0) obj3;
                CloudKitError cloudKitError = (CloudKitError) obj2;
                Function0 function02 = (Function0) obj;
                if (function0 != null) {
                    function0.invoke();
                }
                if (cloudKitError.getBizErrorCode() == 2 && function02 != null) {
                    function02.invoke();
                    return;
                }
                return;
            default:
                CloudSongLibFragment cloudSongLibFragment = (CloudSongLibFragment) obj3;
                FragmentActivity fragmentActivity = (FragmentActivity) obj;
                RecyclerView recyclerView = (RecyclerView) obj2;
                int i3 = CloudSongLibFragment.t;
                Intrinsics.checkNotNullParameter(cloudSongLibFragment, "this$0");
                Intrinsics.checkNotNullParameter(fragmentActivity, "$activity");
                Intrinsics.checkNotNullParameter(recyclerView, "$recyclerView");
                if (cloudSongLibFragment.isAdded() && !cloudSongLibFragment.isDetached() && !fragmentActivity.isDestroyed()) {
                    boolean isInMultiWindowMode = fragmentActivity.isInMultiWindowMode();
                    Lazy lazy = cloudSongLibFragment.l;
                    if (!isInMultiWindowMode) {
                        i = ((Number) lazy.getValue()).intValue();
                    } else if (cloudSongLibFragment.W()) {
                        Context applicationContext = fragmentActivity.getApplicationContext();
                        int identifier = applicationContext.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
                        if (identifier > 0) {
                            i = applicationContext.getResources().getDimensionPixelSize(identifier);
                        } else {
                            i = 0;
                        }
                    } else {
                        i = ((Number) cloudSongLibFragment.k.getValue()).intValue() + ((Number) lazy.getValue()).intValue();
                    }
                    recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), i);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ du3(Function0 function0, CloudKitError cloudKitError, Function0 function02) {
        this.b = function0;
        this.d = cloudKitError;
        this.c = function02;
    }
}
