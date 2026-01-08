package com.oplus.aiunit.vision;

import android.net.Uri;
import com.oplus.aiunit.vision.et4;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: ContentObserverManager.kt */
/* loaded from: classes9.dex */
public final class gt4 extends Lambda implements Function1<Uri, et4.a> {
    final /* synthetic */ boolean $notifyForDescendants;
    final /* synthetic */ Uri $uri;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gt4(Uri uri, boolean z) {
        super(1);
        this.$uri = uri;
        this.$notifyForDescendants = z;
    }

    public final et4.a invoke(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "it");
        et4.a aVar = new et4.a(this.$uri, this.$notifyForDescendants);
        kg8.b("ContentObserverManager", 3, "[registerContentObserver] create distributor=" + aVar);
        return aVar;
    }
}
