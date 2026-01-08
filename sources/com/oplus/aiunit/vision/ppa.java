package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.gallery.photo_page.viewmodel.playbackcontrol.PhotoPlaybackViewModel;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;

/* compiled from: VideoPlayProductTracker.kt */
/* loaded from: classes8.dex */
public final class ppa {
    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: com.oplus.aiunit.vision.h2h */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(h2h h2h, int i, Uri uri, String str, String str2, WeakReference weakReference, PhotoPlaybackViewModel.a.b bVar, int i2) {
        Uri uri2;
        if ((i2 & 1) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i2 & 2) != 0) {
            uri2 = null;
        } else {
            uri2 = uri;
        }
        if ((i2 & 8) != 0) {
            str2 = "";
        }
        if ((i2 & 16) != 0) {
            weakReference = new WeakReference(null);
        }
        Function1 function1 = bVar;
        if ((i2 & 32) != 0) {
            function1 = qpa.INSTANCE;
        }
        h2h.p(i, uri2, str, str2, weakReference, function1);
    }
}
