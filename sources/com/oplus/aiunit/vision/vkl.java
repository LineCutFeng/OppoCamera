package com.oplus.aiunit.vision;

import android.content.Context;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudKitSwitch;
import com.heytap.cloudkit.libsync.cloudswitch.bean.SwitchState;
import com.heytap.cloudkit.libsync.cloudswitch.compat.CloudKitSwitchCompatUtil;
import com.heytap.cloudkit.libsync.cloudswitch.config.AlbumSecondSwitchName;
import com.oplus.gallery.framework.abilities.ocloudsync.StatusType;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SwitchStateManager.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.ocloudsync.sync.SwitchStateManager$setOptimizeSpace$1", f = "SwitchStateManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSwitchStateManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SwitchStateManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/SwitchStateManager$setOptimizeSpace$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,363:1\n29#2:364\n81#3:365\n*S KotlinDebug\n*F\n+ 1 SwitchStateManager.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/sync/SwitchStateManager$setOptimizeSpace$1\n*L\n253#1:364\n253#1:365\n*E\n"})
/* loaded from: classes9.dex */
public final class vkl extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $callback;
    final /* synthetic */ boolean $checked;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vkl(boolean z, Function0<Unit> function0, Continuation<? super vkl> continuation) {
        super(2, continuation);
        this.$checked = z;
        this.$callback = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new vkl(this.$checked, this.$callback, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.oplus.gallery.framework.app.GalleryApplication] */
    /* JADX WARN: Type inference failed for: r5v12 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        GalleryApplication galleryApplication;
        Object obj2;
        int i;
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Context applicationContext = qkl.b.getApplicationContext();
            Throwable th = null;
            if (applicationContext instanceof GalleryApplication) {
                galleryApplication = (GalleryApplication) applicationContext;
            } else {
                galleryApplication = th;
            }
            if (galleryApplication != 0) {
                obj2 = galleryApplication.a(yla.class);
            } else {
                obj2 = th;
            }
            yla yla = (yla) obj2;
            if (yla != null) {
                boolean z2 = this.$checked;
                try {
                    if (!au3.d().p() || z2) {
                        z = false;
                    } else {
                        z = true;
                    }
                    yla.E8(z);
                    Unit unit = Unit.INSTANCE;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            String str = AlbumSecondSwitchName.ALBUM_GALLERY_SLIMMING.secondSwitchName;
            if (this.$checked) {
                i = SwitchState.OPEN_ALL.state;
            } else {
                i = SwitchState.CLOSE.state;
            }
            CloudKitSwitch cloudKitSwitch = new CloudKitSwitch(str, i);
            qkl qkl = qkl.f9039a;
            CloudKitError albumSecondSwitches = CloudKitSwitchCompatUtil.setAlbumSecondSwitches(cloudKitSwitch, qkl.a(qkl));
            if (albumSecondSwitches.isSuccess()) {
                qkl.i = this.$checked ? 1 : 0;
                qkl.b(qkl, StatusType.SLIMMING, qkl.i);
                Function0<Unit> function0 = this.$callback;
                if (function0 != null) {
                    function0.invoke();
                }
            }
            StringBuilder sb = new StringBuilder("setOptimizeSpace checked:");
            sb.append(this.$checked);
            sb.append(" result:");
            sb.append(albumSecondSwitches);
            sb.append(" slimmingStatus:");
            d3c.a(sb, qkl.i, "SwitchStateManager", th);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((vkl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
