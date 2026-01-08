package com.oplus.gallery.foundation.gstartup;

import android.app.Activity;
import android.content.ContentProvider;
import com.oplus.aiunit.vision.mtl;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.wsl;
import com.oplus.gallery.foundation.gstartup.BaseContentProvider;
import com.oplus.gallery.foundation.gstartup.a;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseContentProvider.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0004\u001a\u00020\u0002H&J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&J\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&¨\u0006\u000e"}, d2 = {"Lcom/oplus/gallery/foundation/gstartup/BaseContentProvider;", "Landroid/content/ContentProvider;", "", "onCreate", "doOnCreate", "Lcom/oplus/aiunit/vision/wsl;", "taskCollector", "", "entrance", "", "doOnLaunchActivityCreated", "doOnCPUIdle", "<init>", "()V", "libgstartup_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class BaseContentProvider extends ContentProvider {

    /* compiled from: BaseContentProvider.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        final /* synthetic */ BaseContentProvider this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(BaseContentProvider baseContentProvider) {
            super(0);
            this.this$0 = baseContentProvider;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(this.this$0.doOnCreate());
        }
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$0(BaseContentProvider baseContentProvider, Activity activity, wsl wsl, int i) {
        Intrinsics.checkNotNullParameter(baseContentProvider, "this$0");
        Intrinsics.checkNotNullParameter(activity, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(wsl, "taskCollector");
        baseContentProvider.doOnLaunchActivityCreated(wsl, i);
    }

    /* access modifiers changed from: private */
    public static final void onCreate$lambda$1(BaseContentProvider baseContentProvider, wsl wsl, int i) {
        Intrinsics.checkNotNullParameter(baseContentProvider, "this$0");
        Intrinsics.checkNotNullParameter(wsl, "taskCollector");
        baseContentProvider.doOnCPUIdle(wsl, i);
    }

    public abstract void doOnCPUIdle(wsl wsl, int i);

    public abstract boolean doOnCreate();

    public abstract void doOnLaunchActivityCreated(wsl wsl, int i);

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        a.c(new a.b() { // from class: com.oplus.aiunit.vision.ko1
            @Override // com.oplus.gallery.foundation.gstartup.a.b
            public final void a(Activity activity, mtl.b bVar, int i) {
                BaseContentProvider.a(BaseContentProvider.this, activity, bVar, i);
            }
        });
        a.b(new a.c() { // from class: com.oplus.aiunit.vision.lo1
            @Override // com.oplus.gallery.foundation.gstartup.a.c
            public final void a(mtl.b bVar, int i) {
                BaseContentProvider.b(BaseContentProvider.this, bVar, i);
            }
        });
        return ((Boolean) qi8.b(getClass().getSimpleName(), new a(this))).booleanValue();
    }
}
