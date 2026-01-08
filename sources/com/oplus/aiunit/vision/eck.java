package com.oplus.aiunit.vision;

import android.os.Looper;
import com.oplus.aiunit.vision.qck;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import com.oplus.sharealbum.net.ApiResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedAlbumCreateUserCase.kt */
/* loaded from: classes11.dex */
public final class eck {

    /* renamed from: a  reason: collision with root package name */
    public final Function1<ApiResponse<SharedAlbumResponse>, Unit> f3636a;
    public volatile boolean b;
    public final dck c = new dck(this, Looper.getMainLooper());

    public eck(qck.a.C0412a aVar) {
        Intrinsics.checkNotNullParameter(aVar, Constants.METHOD_CALLBACK);
        this.f3636a = aVar;
    }
}
