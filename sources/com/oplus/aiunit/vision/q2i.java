package com.oplus.aiunit.vision;

import android.app.Activity;
import android.os.Bundle;
import com.coui.appcompat.panel.COUIPanelDragListener;
import com.oplus.aiunit.vision.a7l;
import com.oplus.aiunit.vision.n2l;
import com.oplus.aiunit.vision.od6;
import com.oplus.aiunit.vision.w5d;
import com.oplus.gallery.basebiz.permission.authrioty.PrivacyStatementContentFragment;
import com.oplus.gallery.framework.abilities.editing.sink.c;
import com.oplus.gallery.photoeditor.editingvvm.mosaic.data.MosaicStatus;
import com.oplus.gallery.sharepage.GalleryShareDialog;
import com.oplus.tbl.exoplayer2.MediaItem;
import com.oplus.tbl.exoplayer2.drm.DrmSessionManager;
import com.oplus.tbl.exoplayer2.drm.DrmSessionManagerProvider;
import com.oplus.tbl.exoplayer2.source.ProgressiveMediaSource;
import com.oplus.tbl.exoplayer2.upstream.cache.CacheWriter;
import com.oplus.tblplayer.cache.impl.CacheTaskImpl;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes8.dex */
public final /* synthetic */ class q2i implements n2l.a, w5d.d, COUIPanelDragListener, od6.a, bkl, DrmSessionManagerProvider, CacheWriter.ProgressListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f8790a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q2i(Object obj, int i) {
        this.f8790a = i;
        this.b = obj;
    }

    public final void a(MosaicStatus.SensitiveDetection sensitiveDetection) {
        MosaicStatus.SensitiveDetection.i iVar;
        boolean z;
        MosaicStatus.PrivacyMosaic privacyMosaic;
        Set<MosaicStatus.b> set;
        k7d k7d = (k7d) this.b;
        c cVar = k7d.P;
        Intrinsics.checkNotNullParameter(k7d, "this$0");
        Intrinsics.checkNotNullParameter(sensitiveDetection, "sensitiveDetection");
        if (sensitiveDetection instanceof MosaicStatus.SensitiveDetection.i) {
            iVar = (MosaicStatus.SensitiveDetection.i) sensitiveDetection;
        } else {
            iVar = null;
        }
        if (iVar == null || (set = iVar.b) == null) {
            z = false;
        } else {
            z = !set.isEmpty();
        }
        if (z) {
            privacyMosaic = MosaicStatus.PrivacyMosaic.Unused;
        } else {
            privacyMosaic = MosaicStatus.PrivacyMosaic.NotSupport;
        }
        k7d.u(sensitiveDetection);
        k7d.u(privacyMosaic);
        if (sensitiveDetection.getNeedDetect()) {
            k7d.x.a(true);
        }
    }

    @Override // com.oplus.aiunit.vision.n2l.a
    public final void b() {
        int i = this.f8790a;
        Object obj = this.b;
        switch (i) {
            case 0:
                PrivacyStatementContentFragment.e.invoke$lambda$1((PrivacyStatementContentFragment) obj);
                return;
            default:
                Activity activity = (Activity) obj;
                Intrinsics.checkNotNullParameter(activity, "$activity");
                new a7l.a((Object) activity, new Bundle(), new pkh("router://setting/privacy_policy"), (Integer) null, (Bundle) null, false, false, (Function1) null, 504).a();
                return;
        }
    }

    @Override // com.oplus.tbl.exoplayer2.drm.DrmSessionManagerProvider
    public final DrmSessionManager get(MediaItem mediaItem) {
        return ProgressiveMediaSource.Factory.a((DrmSessionManager) this.b, mediaItem);
    }

    @Override // com.coui.appcompat.panel.COUIPanelDragListener
    public final boolean onDragWhileEditing() {
        GalleryShareDialog galleryShareDialog = (GalleryShareDialog) this.b;
        int i = GalleryShareDialog.B;
        Intrinsics.checkNotNullParameter(galleryShareDialog, "this$0");
        kg8.e("GalleryResolverDialog", "manual close panel by drag.", null);
        galleryShareDialog.r = true;
        return false;
    }

    @Override // com.oplus.tbl.exoplayer2.upstream.cache.CacheWriter.ProgressListener
    public final void onProgress(long j, long j2, long j3) {
        CacheTaskImpl.a((CacheTaskImpl) this.b, j, j2, j3);
    }

    @Override // com.oplus.aiunit.vision.bkl
    public final Object get() {
        return ((Exception) this.b).toString();
    }
}
