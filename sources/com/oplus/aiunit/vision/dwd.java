package com.oplus.aiunit.vision;

import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OldLogger.kt */
@SourceDebugExtension({"SMAP\nOldLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OldLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/OldLogger$e$6\n+ 2 OldLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/OldLogger\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,326:1\n319#2:327\n1#3:328\n*S KotlinDebug\n*F\n+ 1 OldLogger.kt\ncom/oplus/gallery/foundation/util/debug/logger/OldLogger$e$6\n*L\n278#1:327\n278#1:328\n*E\n"})
/* loaded from: classes9.dex */
public final class dwd extends Lambda implements Function0<String> {
    final /* synthetic */ String $moduleName;
    final /* synthetic */ Function0<String> $msgBlock;
    final /* synthetic */ awd this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public dwd(awd awd, String str, Function0<String> function0) {
        super(0);
        this.this$0 = awd;
        this.$moduleName = str;
        this.$msgBlock = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        String a2;
        String str = this.$moduleName;
        String invoke = this.$msgBlock.invoke();
        return (str == null || (a2 = if3.a(str, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, invoke)) == null) ? invoke : a2;
    }
}
