package com.oplus.gallery.framework.abilities.ocloudsync.ui;

import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.cy2;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.ecb;
import com.oplus.aiunit.vision.fcb;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.pxa;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.rxi;
import com.oplus.aiunit.vision.sxi;
import com.oplus.aiunit.vision.txi;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.framework.abilities.ocloudsync.ui.CloudSyncAlbumActivity;
import com.oplus.gallery.framework.app.GalleryApplication;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CloudSyncAlbumActivity.kt */
@SourceDebugExtension({"SMAP\nCloudSyncAlbumActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudSyncAlbumActivity.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSyncAlbumActivity$LocalAlbumListFragment$AlbumCoverLoader$requestImageJob$1\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,543:1\n29#2:544\n81#3:545\n*S KotlinDebug\n*F\n+ 1 CloudSyncAlbumActivity.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/ui/CloudSyncAlbumActivity$LocalAlbumListFragment$AlbumCoverLoader$requestImageJob$1\n*L\n511#1:544\n511#1:545\n*E\n"})
/* loaded from: classes9.dex */
public final class h implements ecb<Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CloudSyncAlbumActivity.LocalAlbumListFragment f14228a;
    public final /* synthetic */ qlc b;

    public h(CloudSyncAlbumActivity.LocalAlbumListFragment localAlbumListFragment, qlc qlc) {
        this.f14228a = localAlbumListFragment;
        this.b = qlc;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable, android.graphics.Bitmap] */
    @Override // com.oplus.aiunit.vision.ecb
    public final Bitmap e(fcb fcb) {
        GalleryApplication galleryApplication;
        AutoCloseable autoCloseable;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(fcb, "jc");
        Context context = this.f14228a.getContext();
        th = 0;
        if (context == null) {
            return th;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = th;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(dka.class);
        } else {
            autoCloseable = th;
        }
        dka dka = (dka) autoCloseable;
        if (dka == null) {
            return th;
        }
        qlc qlc = this.b;
        try {
            sxi b = txi.b(qlc);
            if (b == null) {
                kg8.P("LocalAlbumListFragment", th, new g(qlc), 2);
                return th;
            }
            pxa a2 = dka.a.a(dka, b, new rxi(m6m.d(0), 0, 0, null, yu2.b.b, null, 46), new cy2(), 8);
            if (a2 != null) {
                bitmap = (Bitmap) a2.f8733a;
            } else {
                bitmap = th;
            }
            return bitmap;
        } catch (Throwable th) {
            try {
                throw th;
            } finally {
                AutoCloseableKt.closeFinally(dka, th);
            }
        }
    }
}
