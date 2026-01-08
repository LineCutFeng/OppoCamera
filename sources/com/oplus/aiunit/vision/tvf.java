package com.oplus.aiunit.vision;

import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PhotoInputArgumentsViewModel.kt */
/* loaded from: classes8.dex */
public final class tvf extends Lambda implements Function1<Set<Long>, Unit> {
    final /* synthetic */ Bundle $bundle;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tvf(Bundle bundle) {
        super(1);
        this.$bundle = bundle;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Set<Long> set) {
        invoke(set);
        return Unit.INSTANCE;
    }

    public final void invoke(Set<Long> set) {
        Intrinsics.checkNotNullParameter(set, "supports");
        long j = (long) this.$bundle.getInt("media-menu-flag");
        if ((j & 4) != 0) {
            set.add(4L);
        }
        if ((j & PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) != 0) {
            set.add(Long.valueOf((long) PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED));
        }
    }
}
