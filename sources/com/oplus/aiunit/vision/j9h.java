package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.tracing.track.SingleTrack;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: PictureTrackHelper.kt */
/* loaded from: classes8.dex */
public final class j9h extends Lambda implements Function1<SingleTrack, Unit> {
    final /* synthetic */ WeakReference<AVPlayer> $avPlayerRef;
    final /* synthetic */ Map<String, String> $map;
    final /* synthetic */ sia $pictureTrack;
    final /* synthetic */ e9h this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j9h(WeakReference<AVPlayer> weakReference, e9h e9h, sia sia, Map<String, String> map) {
        super(1);
        this.$avPlayerRef = weakReference;
        this.this$0 = e9h;
        this.$pictureTrack = sia;
        this.$map = map;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(SingleTrack singleTrack) {
        invoke(singleTrack);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:163:0x0580
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:86)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    public final void invoke(com.oplus.gallery.foundation.tracing.track.SingleTrack r39) {
        /*
        // Method dump skipped, instructions count: 1570
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.j9h.invoke(com.oplus.gallery.foundation.tracing.track.SingleTrack):void");
    }
}
