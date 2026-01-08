package com.oplus.aiunit.vision;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.IntentSenderRequest;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import com.oplus.gallery.basebiz.viewgallery.viewaction.RecycleBinViewAction$startRecyclerAlbum$resultCallback$1;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: RecycleBinViewAction.kt */
/* loaded from: classes8.dex */
public final class jki extends Lambda implements Function0<Unit> {
    final /* synthetic */ RecycleBinViewAction$startRecyclerAlbum$resultCallback$1 $resultCallback;
    final /* synthetic */ lki this$0;

    /* compiled from: RecycleBinViewAction.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ Intent $makeDecryptIntent;
        final /* synthetic */ RecycleBinViewAction$startRecyclerAlbum$resultCallback$1 $resultCallback;
        final /* synthetic */ lki this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(Intent intent, lki lki, RecycleBinViewAction$startRecyclerAlbum$resultCallback$1 recycleBinViewAction$startRecyclerAlbum$resultCallback$1) {
            super(0);
            this.$makeDecryptIntent = intent;
            this.this$0 = lki;
            this.$resultCallback = recycleBinViewAction$startRecyclerAlbum$resultCallback$1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            Object obj;
            Unit unit;
            if (this.$makeDecryptIntent != null) {
                IntentSenderNotifier intentSenderNotifier = this.this$0.f4198a.n;
                if (intentSenderNotifier != null) {
                    RecycleBinViewAction$startRecyclerAlbum$resultCallback$1 recycleBinViewAction$startRecyclerAlbum$resultCallback$1 = this.$resultCallback;
                    Intrinsics.checkNotNullParameter(recycleBinViewAction$startRecyclerAlbum$resultCallback$1, "listener");
                    synchronized (intentSenderNotifier.a()) {
                        if (!intentSenderNotifier.a().contains(recycleBinViewAction$startRecyclerAlbum$resultCallback$1)) {
                            intentSenderNotifier.a().add(recycleBinViewAction$startRecyclerAlbum$resultCallback$1);
                        }
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
                PendingIntent activity = PendingIntent.getActivity(this.this$0.f4198a.getApplicationContext(), this.this$0.c, this.$makeDecryptIntent, CastModeFlagInfo.MODE_SINGLE_APP_CAST);
                IntentSenderNotifier intentSenderNotifier2 = this.this$0.f4198a.n;
                if (intentSenderNotifier2 != null) {
                    Intrinsics.checkNotNull(activity);
                    Intrinsics.checkNotNullParameter(activity, "pendingIntent");
                    try {
                        Result.Companion companion = Result.Companion;
                        ActivityResultLauncher<IntentSenderRequest> activityResultLauncher = intentSenderNotifier2.b;
                        if (activityResultLauncher != null) {
                            activityResultLauncher.launch(new IntentSenderRequest.Builder(activity).build());
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        obj = Result.m99constructorimpl(unit);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    if (Result.m102exceptionOrNullimpl(obj) != null) {
                        kg8.l("IntentSenderNotifier", 5, "[send] ActivityResultLauncher not registered", null);
                        return;
                    }
                    return;
                }
                return;
            }
            lki.i(this.this$0);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jki(lki lki, RecycleBinViewAction$startRecyclerAlbum$resultCallback$1 recycleBinViewAction$startRecyclerAlbum$resultCallback$1) {
        super(0);
        this.this$0 = lki;
        this.$resultCallback = recycleBinViewAction$startRecyclerAlbum$resultCallback$1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        Context applicationContext = this.this$0.f4198a.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        Uri uri = kh0.f6308a;
        Intrinsics.checkNotNullParameter(applicationContext, "context");
        fw4.b(y41.f12395a, new a(kh0.d(applicationContext) ? kh0.c(applicationContext) : null, this.this$0, this.$resultCallback));
    }
}
