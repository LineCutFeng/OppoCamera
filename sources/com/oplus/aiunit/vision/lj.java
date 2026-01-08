package com.oplus.aiunit.vision;

import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: AVPlayer.kt */
/* loaded from: classes10.dex */
public final class lj extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<Exception, Unit> $errorAction;
    final /* synthetic */ String $functionTag;
    final /* synthetic */ Function0<Unit> $runAction;
    final /* synthetic */ AVPlayer this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Exception, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lj(Function0<Unit> function0, String str, AVPlayer aVPlayer, Function1<? super Exception, Unit> function1) {
        super(0);
        this.$runAction = function0;
        this.$functionTag = str;
        this.this$0 = aVPlayer;
        this.$errorAction = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public final void invoke() {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            this.$runAction.invoke();
        } catch (Exception e) {
            kg8.o("AVPlayer", "<" + this.$functionTag + "> " + this.this$0.o() + " Player error " + e, null);
            Function1<Exception, Unit> function1 = this.$errorAction;
            if (function1 != null) {
                function1.invoke(e);
            }
        }
        kg8.A("AVPlayer", "<" + this.$functionTag + "> timeSpent " + (System.currentTimeMillis() - currentTimeMillis) + ' ' + this.this$0.o());
    }
}
