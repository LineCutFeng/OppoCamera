package com.oplus.gallery.photoeditor.editingvvm.olive;

import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.rpd;
import com.oplus.gallery.photoeditor.editingvvm.olive.d;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OLiveVideoViewPlayer.kt */
@SourceDebugExtension({"SMAP\nOLiveVideoViewPlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveVideoViewPlayer.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OLiveVideoViewPlayer$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,264:1\n1855#2,2:265\n1855#2,2:267\n1855#2,2:269\n1855#2,2:271\n*S KotlinDebug\n*F\n+ 1 OLiveVideoViewPlayer.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OLiveVideoViewPlayer$1\n*L\n54#1:265,2\n58#1:267,2\n67#1:269,2\n69#1:271,2\n*E\n"})
/* loaded from: classes10.dex */
public final class c implements AVController.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f14859a;

    /* compiled from: OLiveVideoViewPlayer.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14860a;

        static {
            int[] iArr = new int[AVController.PlaybackState.values().length];
            try {
                iArr[AVController.PlaybackState.PREPARED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AVController.PlaybackState.COMPLETED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14860a = iArr;
        }
    }

    public c(d dVar) {
        this.f14859a = dVar;
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
    public final void a(AVController aVController, int i, int i2, String str) {
        Intrinsics.checkNotNullParameter(aVController, "avController");
        Intrinsics.checkNotNullParameter(str, "details");
        kg8.o("OLiveVideoViewPlayer", "[onError] what: " + i + ", extra: " + i2 + ", details: " + str, null);
        for (rpd rpd : this.f14859a.c) {
            rpd.n();
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
    public final void b(AVController aVController, AVController.PlaybackState playbackState) {
        Intrinsics.checkNotNullParameter(aVController, "avController");
        Intrinsics.checkNotNullParameter(playbackState, "state");
        kg8.e("OLiveVideoViewPlayer", "[onPlaybackStateChanged] state: " + playbackState, null);
        int i = a.f14860a[playbackState.ordinal()];
        d dVar = this.f14859a;
        if (i == 1) {
            for (rpd rpd : dVar.c) {
                rpd.onPrepared();
            }
        } else if (i == 2) {
            for (rpd rpd2 : dVar.c) {
                rpd2.onComplete();
            }
        }
    }

    @Override // com.oplus.gallery.standard_lib.codec.player.AVController.c
    public final void c(AVController aVController, int i, int i2, String str) {
        d.a aVar;
        Intrinsics.checkNotNullParameter(aVController, "avController");
        Intrinsics.checkNotNullParameter(str, "details");
        for (rpd rpd : this.f14859a.c) {
            if (rpd instanceof d.a) {
                aVar = (d.a) rpd;
            } else {
                aVar = null;
            }
            if (aVar != null) {
                aVar.a(aVController, i, str);
            }
        }
    }
}
