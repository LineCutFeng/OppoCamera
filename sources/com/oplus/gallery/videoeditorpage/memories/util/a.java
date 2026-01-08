package com.oplus.gallery.videoeditorpage.memories.util;

import android.content.Context;
import com.oplus.aiunit.vision.o7h;
import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: VideoEditorTrackerHelper.kt */
/* loaded from: classes11.dex */
public final class a extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ long $costTime;
    final /* synthetic */ o7h $info;
    final /* synthetic */ String $oliveUri;
    final /* synthetic */ int $resultType;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(o7h o7h, String str, long j, int i, Context context) {
        super(1);
        this.$info = o7h;
        this.$oliveUri = str;
        this.$costTime = j;
        this.$resultType = i;
        this.$context = context;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v12, resolved type: android.os.ParcelFileDescriptor */
    /* JADX DEBUG: Multi-variable search result rejected for r3v21, resolved type: android.os.ParcelFileDescriptor */
    /* JADX DEBUG: Multi-variable search result rejected for r3v22, resolved type: android.os.ParcelFileDescriptor */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x01b3  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x01f6  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x0210  */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x01c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0197  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void invoke(com.oplus.gallery.foundation.tracing.track.SingleTrack r19) {
        /*
        // Method dump skipped, instructions count: 535
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.memories.util.a.invoke(com.oplus.gallery.foundation.tracing.track.SingleTrack):void");
    }
}
