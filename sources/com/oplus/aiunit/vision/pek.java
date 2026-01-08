package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumMetaDataSync.kt */
/* loaded from: classes11.dex */
public final class pek extends Lambda implements Function2<Integer, String, Unit> {
    public static final pek INSTANCE = new pek();

    public pek() {
        super(2);
    }

    public final void invoke(int i, String str) {
        kg8.o("SharedAlbumMetaDataSync", dl2.a("onMetaDataBackupAdd reqSharedAlbumList fail: code = ", i, ", msg = ", str), null);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
        invoke(num.intValue(), str);
        return Unit.INSTANCE;
    }
}
