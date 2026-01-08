package com.oplus.gallery.photoeditor.editingvvm.olive;

import android.content.Context;
import android.view.Surface;
import com.oplus.aiunit.vision.hj;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mpd;
import com.oplus.aiunit.vision.rpd;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import com.oplus.gallery.standard_lib.codec.player.adapter.PlayerAdapter;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OLiveVideoViewPlayer.kt */
@SourceDebugExtension({"SMAP\nOLiveVideoViewPlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveVideoViewPlayer.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OLiveVideoViewPlayer\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,264:1\n29#2:265\n81#3:266\n*S KotlinDebug\n*F\n+ 1 OLiveVideoViewPlayer.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OLiveVideoViewPlayer\n*L\n95#1:265\n95#1:266\n*E\n"})
/* loaded from: classes10.dex */
public final class d implements mpd {

    /* renamed from: a  reason: collision with root package name */
    public final Context f14861a;
    public final AVPlayer b;
    public final LinkedHashSet c = new LinkedHashSet();
    public boolean d;

    /* compiled from: OLiveVideoViewPlayer.kt */
    /* loaded from: classes10.dex */
    public interface a extends rpd {
        void a(AVController aVController, int i, String str);
    }

    public d(BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        this.f14861a = baseActivity;
        PlayerAdapter.PlayerVendor playerVendor = PlayerAdapter.PlayerVendor.TBL;
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        Intrinsics.checkNotNullParameter(playerVendor, "playerVendor");
        AVPlayer aVPlayer = new AVPlayer(baseActivity, playerVendor, null, false);
        this.b = aVPlayer;
        AVController.b.a(aVPlayer, new c(this), 6);
    }

    @Override // com.oplus.aiunit.vision.mpd
    public final boolean a() {
        if (this.b.p().j == AVController.LoadingState.LOADED) {
            return true;
        }
        return false;
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004f A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #0 {all -> 0x005c, blocks: (B:14:0x0037, B:16:0x003d, B:18:0x0043, B:23:0x004f), top: B:35:0x0037 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(android.net.Uri r17, long r18, long r20, java.lang.String r22) {
        /*
            r16 = this;
            r0 = r16
            java.lang.String r1 = "uri"
            r4 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            java.lang.String r1 = "path"
            r5 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            android.content.Context r1 = com.oplus.aiunit.vision.zt4.f13129a
            r2 = 0
            if (r1 == 0) goto L_0x0017
            goto L_0x001d
        L_0x0017:
            java.lang.String r1 = "context"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r1 = r2
        L_0x001d:
            android.content.Context r1 = r1.getApplicationContext()
            boolean r3 = r1 instanceof com.oplus.gallery.framework.app.GalleryApplication
            if (r3 == 0) goto L_0x0028
            com.oplus.gallery.framework.app.GalleryApplication r1 = (com.oplus.gallery.framework.app.GalleryApplication) r1
            goto L_0x0029
        L_0x0028:
            r1 = r2
        L_0x0029:
            if (r1 == 0) goto L_0x0032
            java.lang.Class<com.oplus.aiunit.vision.c7a> r3 = com.oplus.aiunit.vision.c7a.class
            java.lang.AutoCloseable r1 = r1.a(r3)
            goto L_0x0033
        L_0x0032:
            r1 = r2
        L_0x0033:
            com.oplus.aiunit.vision.c7a r1 = (com.oplus.aiunit.vision.c7a) r1
            if (r1 == 0) goto L_0x0065
            boolean r3 = r1.N1()     // Catch: all -> 0x005c
            if (r3 != 0) goto L_0x0056
            java.lang.Boolean r3 = r1.n5()     // Catch: all -> 0x005c
            if (r3 == 0) goto L_0x004c
            boolean r3 = r3.booleanValue()     // Catch: all -> 0x005c
            r6 = 1
            r3 = r3 ^ r6
            if (r3 != r6) goto L_0x004c
            goto L_0x004d
        L_0x004c:
            r6 = 0
        L_0x004d:
            if (r6 == 0) goto L_0x0056
            android.graphics.ColorSpace$Named r3 = android.graphics.ColorSpace.Named.SRGB     // Catch: all -> 0x005c
            android.graphics.ColorSpace r3 = android.graphics.ColorSpace.get(r3)     // Catch: all -> 0x005c
            goto L_0x0057
        L_0x0056:
            r3 = r2
        L_0x0057:
            kotlin.jdk7.AutoCloseableKt.closeFinally(r1, r2)
            r12 = r3
            goto L_0x0066
        L_0x005c:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch: all -> 0x005f
        L_0x005f:
            r0 = move-exception
            r3 = r0
            kotlin.jdk7.AutoCloseableKt.closeFinally(r1, r2)
            throw r3
        L_0x0065:
            r12 = r2
        L_0x0066:
            com.oplus.gallery.standard_lib.codec.player.AVPlayer$e r1 = new com.oplus.gallery.standard_lib.codec.player.AVPlayer$e
            android.content.Context r3 = r0.f14861a
            r14 = 0
            com.oplus.gallery.standard_lib.codec.player.AVPlayer$f$a r15 = new com.oplus.gallery.standard_lib.codec.player.AVPlayer$f$a
            com.oplus.gallery.standard_lib.codec.player.AVPlayer$VideoPlayType r7 = com.oplus.gallery.standard_lib.codec.player.AVPlayer.VideoPlayType.MAIN
            r13 = 0
            r6 = r15
            r8 = r18
            r10 = r20
            r6.<init>(r7, r8, r10, r12, r13)
            r8 = 56
            r2 = r1
            r4 = r17
            r5 = r22
            r6 = r14
            r7 = r15
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.oplus.gallery.standard_lib.codec.player.AVPlayer r0 = r0.b
            r0.x(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.d.b(android.net.Uri, long, long, java.lang.String):void");
    }

    @Override // com.oplus.aiunit.vision.mpd
    public final int getVideoHeight() {
        return this.b.p().b;
    }

    @Override // com.oplus.aiunit.vision.mpd
    public final int getVideoWidth() {
        return this.b.q();
    }

    @Override // com.oplus.aiunit.vision.mpd
    public final void setSurface(Surface surface) {
        AVPlayer aVPlayer = this.b;
        if (surface == null) {
            kg8.A("OLiveVideoViewPlayer", "[setSurface] unbindVideoSink");
            aVPlayer.y(true);
            return;
        }
        kg8.A("OLiveVideoViewPlayer", "[setSurface] bindVideoSink");
        aVPlayer.getClass();
        Intrinsics.checkNotNullParameter(surface, "surface");
        aVPlayer.v("bindVideoSink", new hj(aVPlayer, surface), null);
    }
}
