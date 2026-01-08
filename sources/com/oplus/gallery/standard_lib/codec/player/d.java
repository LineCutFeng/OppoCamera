package com.oplus.gallery.standard_lib.codec.player;

import android.os.Handler;
import android.util.ArrayMap;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AVPlayer.kt */
@SourceDebugExtension({"SMAP\nAVPlayer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AVPlayer.kt\ncom/oplus/gallery/standard_lib/codec/player/AVPlayer$sendEventToListener$1\n*L\n1#1,1011:1\n*E\n"})
/* loaded from: classes10.dex */
public final class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AVPlayer f15553a;
    public final /* synthetic */ Function1<AVController.c, Unit> b;
    public final /* synthetic */ AVController.c c;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super com.oplus.gallery.standard_lib.codec.player.AVController$c, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    public d(AVPlayer aVPlayer, Function1<? super AVController.c, Unit> function1, AVController.c cVar) {
        this.f15553a = aVPlayer;
        this.b = function1;
        this.c = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean containsKey;
        AVPlayer aVPlayer = this.f15553a;
        ArrayMap<AVController.c, Handler> arrayMap = aVPlayer.h;
        AVController.c cVar = this.c;
        synchronized (arrayMap) {
            containsKey = aVPlayer.h.containsKey(cVar);
            Unit unit = Unit.INSTANCE;
        }
        if (containsKey) {
            this.b.invoke(this.c);
        }
    }
}
