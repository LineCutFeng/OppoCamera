package com.oplus.aiunit.vision;

import android.net.Uri;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: WatermarkMasterVM.kt */
/* loaded from: classes10.dex */
public final class vvn extends Lambda implements Function0<String> {
    final /* synthetic */ Pair<ArrayList<Uri>, ArrayList<String>> $photoPair;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: kotlin.Pair<? extends java.util.ArrayList<android.net.Uri>, ? extends java.util.ArrayList<java.lang.String>> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public vvn(Pair<? extends ArrayList<Uri>, ? extends ArrayList<String>> pair) {
        super(0);
        this.$photoPair = pair;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        return "MasterStyleDebug:[sendStyleDataToCamera] photoPair:" + this.$photoPair;
    }
}
