package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.View;
import androidx.media3.common.util.Consumer;
import androidx.media3.session.MediaBrowser;
import com.coui.appcompat.scrollview.COUINestedScrollView;
import com.oplus.appability.impl.AppAbilityBrokerImpl;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.ui.AIGraffitiGuidePagerAdapter;
import com.platform.usercenter.basic.core.mvvm.protocol.BaseProtocolTokenHandle;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class aic implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1945a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ aic(int i, Object obj, Object obj2) {
        this.f1945a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        switch (this.f1945a) {
            case 0:
                MediaBrowser.b((Consumer) this.b, (MediaBrowser.Listener) this.c);
                return;
            case 1:
                String str = (String) this.b;
                Context context = (Context) this.c;
                ReentrantReadWriteLock reentrantReadWriteLock = e05.f3492a;
                if (str != null) {
                    File b = ow7.b(context, ow7.a(str));
                    if (b.exists()) {
                        b.delete();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                AppAbilityBrokerImpl.AbilityRecord abilityRecord = (AppAbilityBrokerImpl.AbilityRecord) this.b;
                AppAbilityBrokerImpl appAbilityBrokerImpl = (AppAbilityBrokerImpl) this.c;
                Intrinsics.checkNotNullParameter(abilityRecord, "$abilityRecord");
                Intrinsics.checkNotNullParameter(appAbilityBrokerImpl, "this$0");
                abilityRecord.l = null;
                appAbilityBrokerImpl.getClass();
                synchronized (abilityRecord) {
                    if (abilityRecord.h.get() <= 0) {
                        if (abilityRecord.j.compareAndSet(AppAbilityBrokerImpl.AbilityRecord.AbilityState.LOADED, AppAbilityBrokerImpl.AbilityRecord.AbilityState.UNLOADED)) {
                            m3a m3a = abilityRecord.i;
                            if (m3a != null) {
                                abilityRecord.i = null;
                                new s01(m3a, appAbilityBrokerImpl, abilityRecord).invoke();
                                fk.a(new t01(abilityRecord));
                                Unit unit = Unit.INSTANCE;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
            case 3:
                w9d w9d = (w9d) this.b;
                HashMap hashMap = (HashMap) this.c;
                Intrinsics.checkNotNullParameter(w9d, "this$0");
                Intrinsics.checkNotNullParameter(hashMap, "$resultMap");
                gxc.m(w9d, "result_success", hashMap, null, false, 12);
                return;
            case 4:
                View view = (View) this.b;
                View view2 = (View) this.c;
                int i2 = AIGraffitiGuidePagerAdapter.ViewHolder.c;
                Intrinsics.checkNotNullParameter(view, "$this_apply");
                COUINestedScrollView cOUINestedScrollView = (COUINestedScrollView) view.findViewById(R$id.gp_scroll_container);
                if (cOUINestedScrollView.canScrollVertically(-2) || cOUINestedScrollView.canScrollVertically(2)) {
                    i = 0;
                } else {
                    i = 8;
                }
                view2.setVisibility(i);
                return;
            default:
                BaseProtocolTokenHandle.c((BaseProtocolTokenHandle) this.b, this.c);
                return;
        }
    }
}
