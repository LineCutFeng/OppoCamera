package com.oplus.aiunit.vision;

import com.coui.appcompat.statement.COUIUserStatementDialog;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class fm2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4200a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fm2(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f4200a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f4200a;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (i) {
            case 0:
                COUIUserStatementDialog.initLayoutChangeListener$lambda$40$lambda$39((COUIUserStatementDialog.ContentViewHolder) obj4, (COUIUserStatementDialog) obj3, (CharSequence) obj2, (CharSequence) obj);
                return;
            default:
                String str = (String) obj4;
                Function0 function0 = (Function0) obj2;
                AVPlayer aVPlayer = (AVPlayer) obj;
                Intrinsics.checkNotNullParameter(str, "$functionTag");
                Intrinsics.checkNotNullParameter(function0, "$runAction");
                Intrinsics.checkNotNullParameter(aVPlayer, "this$0");
                qi8.c(new kj(str), new lj(function0, str, aVPlayer, (Function1) obj3));
                return;
        }
    }
}
