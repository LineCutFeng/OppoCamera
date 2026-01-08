package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import com.oplus.aiunit.vision.cjg;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LensChannelImpl.kt */
@SourceDebugExtension({"SMAP\nLensChannelImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LensChannelImpl.kt\ncom/oplus/gallery/framework/abilities/sharingability/channel/LensChannelImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,184:1\n1#2:185\n*E\n"})
/* loaded from: classes9.dex */
public final class emb implements sca, AutoCloseable {

    /* renamed from: a  reason: collision with root package name */
    public final Context f3755a;
    public final LinkedHashMap b = new LinkedHashMap();

    public emb(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3755a = context;
    }

    @Override // com.oplus.aiunit.vision.sca
    public final void L2(Lifecycle lifecycle, cjg.a aVar) {
        Intrinsics.checkNotNullParameter(lifecycle, "invoker");
        Intrinsics.checkNotNullParameter(aVar, "adapter");
        synchronized (this.b) {
            hmb hmb = (hmb) this.b.get(lifecycle);
            if (hmb != null) {
                if (hmb.b) {
                    Activity activity = hmb.c;
                    if (activity != null) {
                        activity.revokeUriPermission("com.google.android.googlequicksearchbox", aVar.a(), 1);
                    }
                    hmb.b = false;
                    hmb.c = null;
                }
                this.b.remove(lifecycle);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.sca
    public final void O(Lifecycle lifecycle, cjg.a aVar) {
        Intrinsics.checkNotNullParameter(lifecycle, "invoker");
        Intrinsics.checkNotNullParameter(aVar, "adapter");
        synchronized (this.b) {
            Intrinsics.checkNotNullParameter(aVar, "adapter");
            this.b.put(lifecycle, new hmb(this.f3755a, aVar));
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // com.oplus.aiunit.vision.sca
    public final boolean Q2(BaseActivity baseActivity, Lifecycle lifecycle) {
        boolean z;
        Intrinsics.checkNotNullParameter(baseActivity, "activity");
        Intrinsics.checkNotNullParameter(lifecycle, "invoker");
        synchronized (this.b) {
            hmb hmb = (hmb) this.b.get(lifecycle);
            if (hmb != null) {
                z = hmb.b(baseActivity);
            } else {
                z = false;
            }
        }
        return z;
    }

    @Override // com.oplus.aiunit.vision.sca
    public final void V5(Lifecycle lifecycle, boolean z) {
        Intrinsics.checkNotNullParameter(lifecycle, "invoker");
        synchronized (this.b) {
            hmb hmb = (hmb) this.b.get(lifecycle);
            if (hmb != null) {
                boolean a2 = hmb.a();
                hmb.d = z;
                if (hmb.a() != a2) {
                    hmb.f5138a.b(hmb.a());
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
